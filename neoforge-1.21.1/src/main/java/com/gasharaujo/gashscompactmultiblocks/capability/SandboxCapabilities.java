package com.gasharaujo.gashscompactmultiblocks.capability;

import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.neoforged.neoforge.capabilities.Capability;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.bus.api.IEventBus;

/**
 * Registro de capacidades expostas pelo Compact Sandbox para outras mods
 * (tubos de item, cabos de energia, bombas de fluido). Integracao opcional.
 */
public class SandboxCapabilities {
    public static void register(IEventBus eventBus) {
        eventBus.addListener(RegisterCapabilitiesEvent.class, ev -> {
            // Capacidades sao anexadas ao BlockEntity em CompactSandboxBlockEntity.getCapability
            // e expostas por face via CompactSandboxBlock.getCapability.
        });
    }

    @SuppressWarnings("unchecked")
    public static <T> T getCap(BlockEntity be, Capability<T> cap, Direction side) {
        return (T) be.getCapability(cap, side).orElse(null);
    }
}
