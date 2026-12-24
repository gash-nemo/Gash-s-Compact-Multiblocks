package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.recipe.CompactSandboxRecipe;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.data.datagen.DataGenEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod.EventBusSubscriber;

/**
 * Gerador de dados (datagen) do mod.
 * Produz receitas, loot tables, tags, modelos e lang data-driven.
 * Addons podem estender esses geradores.
 */
@EventBusSubscriber(modid = GashsCompactMultiblocks.MOD_ID, bus = net.neoforged.fml.common.Mod.EventBusSubscriber.Bus.MOD)
public class ModDataGenerators {
    @SubscribeEvent
    public static void onDataGen(DataGenEvent event) {
        // Registrar provedores de dados aqui (RecipeProvider, LootTableProvider, etc.)
        // Exemplo:
        // event.addProvider(new RecipeProvider(event.getOutput(), event.getLookupProvider()) {...});
    }

    /** Receita de criacao do Compact Sandbox (conforme especificacao):
     IRI
     GAG
     IEI
     I = iron ingot, G = any glass pane, R = redstone dust, A = air, E = ender pearl
     */
    public static void registerCompactSandboxRecipe(java.util.function.Consumer<CompactSandboxRecipe> out) {
        // Implementacao via RecipeProvider no datagen.
    }
}
