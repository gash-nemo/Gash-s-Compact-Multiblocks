package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.recipe.CompactSandboxRecipe;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.datagen.DataGenEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ItemBlock;

import java.util.function.Consumer;

/**
 * Gerador de dados (datagen) do mod.
 * Produz receitas, loot tables, tags, modelos e lang data-driven.
 * Addons podem estender esses geradores.
 */
public class ModDataGenerators {
    public static void register(IEventBus eventBus) {
        eventBus.addListener(DataGenEvent.class, ev -> {
            // Registrar provedores de dados aqui (RecipeProvider, LootTableProvider, etc.)
            // Exemplo:
            // ev.addProvider(new RecipeProvider(ev.getOutput(), ev.getLookupProvider()) {...});
        });
    }

    /** Receita de criacao do Compact Sandbox (conforme especificacao):
     IRI
     GAG
     IEI
     I = iron ingot, G = any glass pane, R = redstone dust, A = air, E = ender pearl
     */
    public static void registerCompactSandboxRecipe(Consumer<CompactSandboxRecipe> out) {
        // Implementacao via RecipeProvider no datagen.
    }
}
