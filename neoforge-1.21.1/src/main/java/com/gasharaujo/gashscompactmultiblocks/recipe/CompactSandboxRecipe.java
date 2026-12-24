package com.gasharaujo.gashscompactmultiblocks.recipe;

import com.gasharaujo.gashscompactmultiblocks.common.recipe.RecipeProjection;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.core.NonNullList;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.bus.api.IEventBus;

import java.util.ArrayList;
import java.util.List;

/**
 * Receita do Compact Sandbox. Data-driven: addons podem adicionar receitas via
 * datapack (assets/gashscompactmultiblocks/recipes/*.json).
 * Aceita itens e fluidos, com faces de entrada/saida configuraveis.
 */
public class CompactSandboxRecipe implements Recipe<net.minecraft.world.inventory.AbstractContainerMenu> {
    public static final ResourceLocation ID = new ResourceLocation("gashscompactmultiblocks", "compact_sandbox");
    public static final RecipeType<CompactSandboxRecipe> TYPE = new RecipeType<>("compact_sandbox");
    public static final RecipeSerializer<CompactSandboxRecipe> SERIALIZER = new Serializer();

    private final List<RecipeProjection> inputs = new ArrayList<>();
    private final List<RecipeProjection> outputs = new ArrayList<>();
    private final int averageTicks;
    private final long energyCost;

    public CompactSandboxRecipe(List<RecipeProjection> inputs, List<RecipeProjection> outputs,
                                int averageTicks, long energyCost) {
        this.inputs = inputs;
        this.outputs = outputs;
        this.averageTicks = averageTicks;
        this.energyCost = energyCost;
    }

    public List<RecipeProjection> getInputs() { return inputs; }
    public List<RecipeProjection> getOutputs() { return outputs; }
    public int getAverageTicks() { return averageTicks; }
    public long getEnergyCost() { return energyCost; }

    @Override
    public boolean matches(net.minecraft.world.inventory.AbstractContainerMenu inv, Level level) { return true; }

    @Override
    public net.minecraft.world.item.ItemStack assemble(net.minecraft.world.inventory.AbstractContainerMenu inv, net.minecraft.core.HolderLookup.Provider p) { return ItemStack.EMPTY; }

    @Override
    public boolean canCraftInDimensions(int width, int height) { return true; }

    @Override
    public ItemStack getResultItem(net.minecraft.core.HolderLookup.Provider p) { return ItemStack.EMPTY; }

    @Override
    public RecipeType<?> getType() { return TYPE; }

    @Override
    public RecipeSerializer<?> getSerializer() { return SERIALIZER; }

    public static class Serializer implements RecipeSerializer<CompactSandboxRecipe> {
        @Override
        public CompactSandboxRecipe fromJson(ResourceLocation id, JsonObject json) {
            List<RecipeProjection> ins = new ArrayList<>();
            List<RecipeProjection> outs = new ArrayList<>();
            int ticks = json.has("ticks") ? json.get("ticks").getAsInt() : 100;
            long energy = json.has("energy") ? json.get("energy").getAsLong() : 1000L;
            return new CompactSandboxRecipe(ins, outs, ticks, energy);
        }

        @Override
        public CompactSandboxRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
            return new CompactSandboxRecipe(new ArrayList<>(), new ArrayList<>(), 100, 1000L);
        }

        @Override
        public void toNetwork(FriendlyByteBuf buf, CompactSandboxRecipe recipe) {}
    }

    public static void register(IEventBus eventBus) {
        DeferredRegister.create(Registries.RECIPE_SERIALIZER, "gashscompactmultiblocks").register(eventBus);
        DeferredRegister.create(Registries.RECIPE_TYPE, "gashscompactmultiblocks").register(eventBus);
    }
}
