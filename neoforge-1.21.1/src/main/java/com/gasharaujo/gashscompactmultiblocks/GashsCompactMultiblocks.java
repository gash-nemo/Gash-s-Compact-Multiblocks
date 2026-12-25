package com.gasharaujo.gashscompactmultiblocks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(GashsCompactMultiblocks.MOD_ID)
public class GashsCompactMultiblocks {
    public static final String MOD_ID = "gashscompactmultiblocks";
    public static final String NAME = "Gash's Compact Multiblocks";
    public static final String VERSION = "1.0.0";
    public static final String AUTHOR = "Gasharaujo";
    public static final org.slf4j.Logger LOGGER = org.slf4j.LoggerFactory.getLogger(MOD_ID);

    public GashsCompactMultiblocks() {
        IEventBus modEventBus = NeoForge.EVENT_BUS;

        com.gasharaujo.gashscompactmultiblocks.ModBlocks.BLOCKS.register(modEventBus);
        com.gasharaujo.gashscompactmultiblocks.ModItems.ITEMS.register(modEventBus);

        LOGGER.info("{} v{} carregado (autor: {})", NAME, VERSION, AUTHOR);
    }

    public static void info(String msg) { LOGGER.info("[{}] {}", MOD_ID, msg); }
    public static void warn(String msg) { LOGGER.warn("[{}] {}", MOD_ID, msg); }
    public static void error(String msg) { LOGGER.error("[{}] {}", MOD_ID, msg); }
}
