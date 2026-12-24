package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.recipe.CompactSandboxRecipe;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;

/**
 * Registro de receitas do mod.
 */
public class ModRecipes {
    public static final DeferredRegister<net.minecraft.world.item.crafting.RecipeSerializer<?>> RECIPE_SERIALIZERS =
        DeferredRegister.create(Registries.RECIPE_SERIALIZER, GashsCompactMultiblocks.MOD_ID);
    public static final DeferredRegister<net.minecraft.world.item.crafting.RecipeType<?>> RECIPE_TYPES =
        DeferredRegister.create(Registries.RECIPE_TYPE, GashsCompactMultiblocks.MOD_ID);

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register("compact_sandbox", () -> CompactSandboxRecipe.SERIALIZER);
        RECIPE_TYPES.register("compact_sandbox", () -> CompactSandboxRecipe.TYPE);
        RECIPE_SERIALIZERS.register(eventBus);
        RECIPE_TYPES.register(eventBus);
    }
}
