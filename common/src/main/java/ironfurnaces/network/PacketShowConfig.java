package ironfurnaces.network;

import ironfurnaces.IronFurnaces;
import ironfurnaces.capability.PlayerAttachments;
import ironfurnaces.capability.PlayerShowConfigProvider;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

public record PacketShowConfig(int set) implements CustomPacketPayload {

    public static final Identifier ID = Identifier.fromNamespaceAndPath(IronFurnaces.MOD_ID, "show_config_packet");
    public static final CustomPacketPayload.Type<PacketShowConfig> TYPE = new Type<>(ID);

    public static final StreamCodec<RegistryFriendlyByteBuf, PacketShowConfig> CODEC = StreamCodec.composite(
            ByteBufCodecs.INT, PacketShowConfig::set,
            PacketShowConfig::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static PacketShowConfig create(int set) {
        return new PacketShowConfig(set);
    }

    public void handle(Player player) {
        PlayerShowConfigProvider data = PlayerAttachments.showConfig(player);
        data.config = set;
    }
}
