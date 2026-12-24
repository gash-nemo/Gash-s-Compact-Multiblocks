package com.gasharaujo.gashscompactmultiblocks.capability;

import com.gasharaujo.gashscompactmultiblocks.GashsCompactMultiblocks;
import com.gasharaujo.gashscompactmultiblocks.common.config.ModConfig;
import net.minecraft.core.Direction;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.energy.EnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidHandler;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidType;

/**
 * Dados de uma face do Compact Sandbox.
 * Cada face tem: inventario de itens (9 slots), tanque de fluidos (16 baldes),
 * e bateria de energia (100k FE). Tudo configuravel via ModConfig (data-driven).
 */
public class FaceData {
    public final Direction direction;
    private final ItemStackHandler items;
    private final FluidHandler fluids;
    private final IEnergyStorage energy;

    public FaceData(Direction direction) {
        this.direction = direction;
        this.items = new ItemStackHandler(ModConfig.INSTANCE.faceItemSlots) {
            @Override
            protected void onContentsChanged(int slot) {
                // notificacao de mudanca tratada pelo BlockEntity
            }
        };
        int bucketCapacity = FluidType.BUCKET_VOLUME * ModConfig.INSTANCE.faceFluidBuckets;
        this.fluids = new FluidHandler(bucketCapacity) {
            @Override
            protected void onContentsChanged() {
                // notificacao de mudanca tratada pelo BlockEntity
            }
        };
        this.energy = new EnergyStorage(ModConfig.INSTANCE.faceEnergyCapacity);
    }

    public IItemHandler items() { return items; }
    public IFluidHandler fluids() { return fluids; }
    public IEnergyStorage energy() { return energy; }
}
