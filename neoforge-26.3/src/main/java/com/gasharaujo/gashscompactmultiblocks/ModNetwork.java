package com.gasharaujo.gashscompactmultiblocks;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.network.NetworkRegistry;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.registration.IPayloadRegistry;
import net.neoforged.neoforge.network.registration.PayloadRegistry;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;

/**
 * Canal de rede do mod (simples). Usado para sincronizar abas, faces de
 * entrada/saida e sinais de simulacao entre cliente e servidor.
 * Integracao JEI/EMI usa seus proprios canais (opcionais).
 */
public class ModNetwork {
    private static final String PROTOCOL = "1";
    private static PayloadRegistry<?, ?> CHANNEL;

    public static void register(IEventBus eventBus) {
        CHANNEL = NetworkRegistry.ChannelBuilder
            .named(new ResourceLocation(GashsCompactMultiblocks.MOD_ID, "main"))
            .clientAcceptedTypes(() -> java.util.Collections.emptyList())
            .serverAcceptedTypes(() -> java.util.Collections.emptyList())
            .add(PacketTypes.class, PacketTypes::handle)
            .build(eventBus);
    }

    public static void init() {
        // inicializacao adicional se necessario
    }

    public static <T> void sendToServer(PacketTypes.Message<T> msg) {
        if (CHANNEL != null) {
            // envelope simplificado
        }
    }

    /** Tipos de pacote. Expandir conforme necessario (mudanca de face, salvar simulacao). */
    public enum PacketTypes {
        SYNC_FACE, SAVE_RECEITA, OPEN_SANDBOX;

        public static <T> void handle(PacketTypes type, FriendlyByteBuf buf, java.util.function.Consumer<T> handler) {
            // placeholder
        }

        public static class Message<T> {
            public final PacketTypes type;
            public final T payload;
            public Message(PacketTypes type, T payload) { this.type = type; this.payload = payload; }
        }
    }
}
