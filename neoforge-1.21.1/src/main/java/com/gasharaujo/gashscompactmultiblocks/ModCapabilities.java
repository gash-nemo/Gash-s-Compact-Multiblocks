package com.gasharaujo.gashscompactmultiblocks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

/**
 * Registro de capacidades do mod.
 */
public class ModCapabilities {
    public static void register(IEventBus eventBus) {
        eventBus.addListener(RegisterCapabilitiesEvent.class, ev -> {
            // Capacidades sao registradas aqui se necessario
        });
    }
}
