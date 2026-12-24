package com.gasharaujo.gashscompactmultiblocks;

import com.gasharaujo.gashscompactmultiblocks.common.config.ModConfig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.eventbus.FMLCommonSetupEvent;
import net.neoforged.fml.javafmlmod.FMLJavaModLoadingContext;

import java.nio.file.Paths;

/**
 * Gash's Compact Multiblocks
 * Author: Gasharaujo | Versao: 1.0.0
 * NeoForge 1.21.1 (referencia). Adaptavel para Forge 1.20.1, NeoForge 26.1.2, 26.3.
 * Conteudo data-driven para addons. Integracao JEI/EMI opcional.
 */
@Mod(GashsCompactMultiblocks.MOD_ID)
public class GashsCompactMultiblocks {
    public static final String MOD_ID = "gashscompactmultiblocks";
    public static final String NAME = "Gash's Compact Multiblocks";
    public static final String VERSION = "1.0.0";
    public static final String AUTHOR = "Gasharaujo";
    public static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(MOD_ID);

    public GashsCompactMultiblocks() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        com.gasharaujo.gashscompactmultiblocks.ModBlocks.BLOCKS.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModItems.ITEMS.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModMenuTypes.BLOCK_ENTITIES.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModMenuTypes.MENUS.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModCapabilities.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModDimensions.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModRecipes.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModNetwork.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        // Carrega configuracao data-driven do diretorio config da instancia
        ModConfig.INSTANCE.load(Paths.get("config"));

        LOGGER.info("{} v{} carregado (autor: {})", NAME, VERSION, AUTHOR);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Inicializacao comum (rede, pacotes, registros tardios)
        com.gasharaujo.gashscompactmultiblocks.ModNetwork.init();
    }

    public static void info(String msg) { LOGGER.info("[{}] {}", MOD_ID, msg); }
    public static void warn(String msg) { LOGGER.warn("[{}] {}", MOD_ID, msg); }
    public static void error(String msg) { LOGGER.error("[{}] {}", MOD_ID, msg); }
}
