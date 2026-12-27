package ironfurnaces.network;

import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;

public class Messages {

    public static PacketSender SENDER = new PacketSender() {
        @Override
        public void sendToServer(CustomPacketPayload message) {
            throw new IllegalStateException("Packet sender not initialized");
        }

        @Override
        public void sendToPlayer(CustomPacketPayload message, ServerPlayer player) {
            throw new IllegalStateException("Packet sender not initialized");
        }
    };

    public static <MSG extends CustomPacketPayload> void sendToServer(MSG message) {
        SENDER.sendToServer(message);
    }

    public static <MSG extends CustomPacketPayload> void sendToPlayer(MSG message, ServerPlayer player) {
        SENDER.sendToPlayer(message, player);
    }

    public interface PacketSender {
        void sendToServer(CustomPacketPayload message);

        void sendToPlayer(CustomPacketPayload message, ServerPlayer player);
    }
}
