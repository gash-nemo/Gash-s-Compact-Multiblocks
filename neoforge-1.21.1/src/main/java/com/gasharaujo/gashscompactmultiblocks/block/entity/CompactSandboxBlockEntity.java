package com.gasharaujo.gashscompactmultiblocks.block.entity;

import com.gasharaujo.gashscompactmultiblocks.GashsCompactMultiblocks;
import com.gasharaujo.gashscompactmultiblocks.ModMenuTypes;
import com.gasharaujo.gashscompactmultiblocks.block.CompactSandboxBlock;
import com.gasharaujo.gashscompactmultiblocks.capability.FaceData;
import com.gasharaujo.gashscompactmultiblocks.common.config.ModConfig;
import com.gasharaujo.gashscompactmultiblocks.common.recipe.RecipeProjection;
import com.gasharaujo.gashscompactmultiblocks.common.simulation.SimulationLogic;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.Container;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidHandler;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.neoforged.neoforge.common.capabilities.ForgeCapabilities;
import net.neoforged.neoforge.common.util.LazyOptional;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * BlockEntity do Compact Sandbox.
 * Gerencia:
 *  - Inventario principal (54 slots) compartilhado bloco <-> Sandbox.
 *  - Dados por face (6 faces): itens (9 slots), fluidos (16 baldes),
 *    e bateria de energia (100k FE).
 *  - Grade de projecoes de receitas (3x3 scrollavel, ate 15 slots).
 *  - Simulacao na dimencao Simulation.
 */
public class CompactSandboxBlockEntity extends BlockEntity implements MenuProvider, Container {
    private final NonNullList<ItemStack> mainInventory = NonNullList.withSize(ModConfig.INSTANCE.mainInventorySize, ItemStack.EMPTY);
    private final Map<Direction, FaceData> faceData = new ConcurrentHashMap<>();
    private final List<RecipeProjection> projections = new ArrayList<>();
    private final ContainerData data = new ContainerData() {
        @Override public int get(int index) { return 0; }
        @Override public void set(int index, int value) {}
        @Override public int getCount() { return 0; }
    };

    // Capacidades lazy por face (expostas para tubos/cabos de outras mods)
    private final LazyOptional<IItemHandler>[] itemCaps = new LazyOptional[6];
    private final LazyOptional<IFluidHandler>[] fluidCaps = new LazyOptional[6];
    private final LazyOptional<IEnergyStorage>[] energyCaps = new LazyOptional[6];

    // Estado de simulacao
    private boolean simulating = false;
    private int simulationTicks = 0;
    private long simulationFeConsumed = 0;
    private SimulationLogic.SimulationSession session;

    public CompactSandboxBlockEntity(BlockPos pos, BlockState state) {
        super(ModMenuTypes.COMPACT_SANDBOX_BE.get());
        for (Direction dir : Direction.values()) {
            faceData.put(dir, new FaceData(dir));
        }
        for (int i = 0; i < 6; i++) {
            final int idx = i;
            final Direction dir = Direction.values()[i];
            itemCaps[i] = LazyOptional.of(() -> faceData.get(dir).items());
            fluidCaps[i] = LazyOptional.of(() -> faceData.get(dir).fluids());
            energyCaps[i] = LazyOptional.of(() -> faceData.get(dir).energy());
        }
    }

    /* ---------- MenuProvider ---------- */
    @Override
    public Component getDisplayName() {
        return Component.literal("Compact Sandbox");
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory playerInventory, Player player) {
        return new com.gasharaujo.gashscompactmultiblocks.menu.CompactSandboxMenu(id, playerInventory, this);
    }

    /* ---------- Container (inventario principal 54 slots) ---------- */
    @Override
    public int getContainerSize() { return mainInventory.size(); }

    @Override
    public boolean isEmpty() {
        for (ItemStack s : mainInventory) if (!s.isEmpty()) return false;
        return true;
    }

    @Override
    public ItemStack getItem(int slot) {
        if (slot >= 0 && slot < mainInventory.size()) return mainInventory.get(slot);
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack removeItem(int slot, int amount) {
        if (slot < 0 || slot >= mainInventory.size()) return ItemStack.EMPTY;
        ItemStack stack = mainInventory.get(slot);
        if (stack.isEmpty()) return ItemStack.EMPTY;
        ItemStack removed = ItemHandlerHelper.splitItem(stack, amount);
        setChanged();
        return removed;
    }

    @Override
    public ItemStack removeItemNoUpdate(int slot) {
        if (slot < 0 || slot >= mainInventory.size()) return ItemStack.EMPTY;
        ItemStack stack = mainInventory.get(slot);
        mainInventory.set(slot, ItemStack.EMPTY);
        return stack;
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (slot >= 0 && slot < mainInventory.size()) {
            mainInventory.set(slot, stack);
            setChanged();
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return this.level != null && this.level.getBlockEntity(this.getBlockPos()) == this &&
               player.distanceToSqr(this.getBlockPos().getX() + 0.5, this.getBlockPos().getY() + 0.5, this.getBlockPos().getZ() + 0.5) < 64;
    }

    @Override
    public void clearContent() {
        for (int i = 0; i < mainInventory.size(); i++) mainInventory.set(i, ItemStack.EMPTY);
    }

    /* ---------- Faces ---------- */
    public FaceData getFaceData(Direction dir) { return faceData.computeIfAbsent(dir, FaceData::new); }
    public Map<Direction, FaceData> getAllFaces() { return Collections.unmodifiableMap(faceData); }

    public IEnergyStorage getEnergy(Direction dir) { return getFaceData(dir).energy(); }
    public IItemHandler getItems(Direction dir) { return getFaceData(dir).items(); }
    public IFluidHandler getFluids(Direction dir) { return getFaceData(dir).fluids(); }

    /* ---------- Projecoes de receita ---------- */
    public List<RecipeProjection> getProjections() { return Collections.unmodifiableList(projections); }
    public void setProjections(List<RecipeProjection> list) {
        this.projections.clear();
        this.projections.addAll(list);
        setChanged();
    }
    public void addProjection(RecipeProjection p) { this.projections.add(p); setChanged(); }

    /* ---------- Simulacao ---------- */
    public boolean isSimulating() { return simulating; }
    public void startSimulation() {
        this.simulating = true;
        this.session = new SimulationLogic().newSession();
        this.simulationTicks = 0;
        this.simulationFeConsumed = 0;
    }
    public void tickSimulation() {
        if (!simulating || session == null) return;
        session.tick();
        simulationTicks = session.getTicksElapsed();
        simulationFeConsumed = session.getFeConsumed();
        if (session.isFinished()) {
            simulating = false;
            SimulationLogic.SimulationReport report = session.buildReport();
            GashsCompactMultiblocks.info("Simulacao concluida: taxa de sucesso " + report.successRate() + "%");
            session = null;
        }
    }
    public int getSimulationTicks() { return simulationTicks; }
    public long getSimulationFeConsumed() { return simulationFeConsumed; }

    /* ---------- Capacidades (neoforge attach) ---------- */
    @Override
    public <T> LazyOptional<T> getCapability(net.neoforged.neoforge.capabilities.Capability<T> cap, net.minecraft.core.Direction side) {
        if (cap == ForgeCapabilities.ITEM_HANDLER) {
            int idx = side == null ? 0 : side.get3DDataValue();
            if (idx >= 0 && idx < 6) return (LazyOptional<T>) itemCaps[idx];
        } else if (cap == ForgeCapabilities.FLUID_HANDLER) {
            int idx = side == null ? 0 : side.get3DDataValue();
            if (idx >= 0 && idx < 6) return (LazyOptional<T>) fluidCaps[idx];
        } else if (cap == ForgeCapabilities.ENERGY) {
            int idx = side == null ? 0 : side.get3DDataValue();
            if (idx >= 0 && idx < 6) return (LazyOptional<T>) energyCaps[idx];
        }
        return super.getCapability(cap, side);
    }

    /* ---------- NBT ---------- */
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.saveAdditional(tag, lookup);
        tag.put("MainInventory", net.minecraft.world.inventory.ContainerHelper.saveAllItems(lookup, tag, mainInventory));
        CompoundTag faces = new CompoundTag();
        for (Map.Entry<Direction, FaceData> e : faceData.entrySet()) {
            CompoundTag ft = new CompoundTag();
            ft.put("Items", net.minecraft.world.inventory.ContainerHelper.saveAllItems(lookup, ft, e.getValue().items().getStacks()));
            ft.putInt("Energy", (int) e.getValue().energy().getEnergyStored());
            faces.put(e.getKey().getName(), ft);
        }
        tag.put("Faces", faces);
        tag.putBoolean("Simulating", simulating);
        tag.putInt("SimTicks", simulationTicks);
        tag.putLong("SimFe", simulationFeConsumed);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider lookup) {
        super.loadAdditional(tag, lookup);
        if (tag.contains("MainInventory")) {
            net.minecraft.world.inventory.ContainerHelper.loadAllItems(lookup, tag.getList("MainInventory", 10), mainInventory);
        }
        if (tag.contains("Faces")) {
            CompoundTag faces = tag.getCompound("Faces");
            for (String dirName : faces.getAllKeys()) {
                Direction dir = Direction.byName(dirName);
                if (dir == null) continue;
                CompoundTag ft = faces.getCompound(dirName);
                FaceData fd = faceData.get(dir);
                if (ft.contains("Items")) {
                    List<ItemStack> stacks = net.minecraft.world.inventory.ContainerHelper.loadAllItems(lookup, ft.getList("Items", 10));
                    for (int i = 0; i < stacks.size() && i < fd.items().getSlots(); i++) fd.items().setStackInSlot(i, stacks.get(i));
                }
                if (ft.contains("Energy")) fd.energy().setEnergy(ft.getInt("Energy"));
            }
        }
        simulating = tag.getBoolean("Simulating");
        simulationTicks = tag.getInt("SimTicks");
        simulationFeConsumed = tag.getLong("SimFe");
    }
}
