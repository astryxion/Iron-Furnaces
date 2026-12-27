package ironfurnaces;

import ironfurnaces.init.AtmRecipeSupport;
import ironfurnaces.init.ModSetup;
import ironfurnaces.init.Registration;
import ironfurnaces.network.Messages;
import ironfurnaces.network.PacketFurnaceSettings;
import ironfurnaces.network.PacketShowConfig;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.fabricmc.fabric.api.transfer.v1.item.ContainerStorage;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.level.block.entity.BlockEntityType;
import ironfurnaces.tileentity.furnaces.BlockIronFurnaceTileBase;

public class IronFurnacesFabric implements ModInitializer {

    @Override
    public void onInitialize() {
        Config.load();
        Registration.register();
        ModSetup.init();
        registerPackets();
        registerTransferApis();
        ServerLifecycleEvents.SERVER_STARTED.register(AtmRecipeSupport::onServerStarted);
        ServerLifecycleEvents.SERVER_STOPPING.register(server -> AtmRecipeSupport.onServerStopping());
    }

    private static void registerPackets() {
        PayloadTypeRegistry.serverboundPlay().register(PacketFurnaceSettings.TYPE, PacketFurnaceSettings.CODEC);
        PayloadTypeRegistry.serverboundPlay().register(PacketShowConfig.TYPE, PacketShowConfig.CODEC);
        ServerPlayNetworking.registerGlobalReceiver(PacketFurnaceSettings.TYPE, (payload, context) -> payload.handle(context.player()));
        ServerPlayNetworking.registerGlobalReceiver(PacketShowConfig.TYPE, (payload, context) -> payload.handle(context.player()));
        Messages.SENDER = new Messages.PacketSender() {
            @Override
            public void sendToServer(net.minecraft.network.protocol.common.custom.CustomPacketPayload message) {
                net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking.send(message);
            }

            @Override
            public void sendToPlayer(net.minecraft.network.protocol.common.custom.CustomPacketPayload message, ServerPlayer player) {
                ServerPlayNetworking.send(player, message);
            }
        };
    }

    private static void registerTransferApis() {
        ItemStorage.SIDED.registerForBlockEntity(
                (be, side) -> ContainerStorage.of((Container) be, side),
                Registration.HEATER_TILE);
        registerFurnaceItems(Registration.IRON_FURNACE_TILE);
        registerFurnaceItems(Registration.GOLD_FURNACE_TILE);
        registerFurnaceItems(Registration.DIAMOND_FURNACE_TILE);
        registerFurnaceItems(Registration.EMERALD_FURNACE_TILE);
        registerFurnaceItems(Registration.OBSIDIAN_FURNACE_TILE);
        registerFurnaceItems(Registration.CRYSTAL_FURNACE_TILE);
        registerFurnaceItems(Registration.NETHERITE_FURNACE_TILE);
        registerFurnaceItems(Registration.COPPER_FURNACE_TILE);
        registerFurnaceItems(Registration.SILVER_FURNACE_TILE);
        registerFurnaceItems(Registration.ALLTHEMODIUM_FURNACE_TILE);
        registerFurnaceItems(Registration.VIBRANIUM_FURNACE_TILE);
        registerFurnaceItems(Registration.UNOBTAINIUM_FURNACE_TILE);
        registerFurnaceItems(Registration.MILLION_FURNACE_TILE);
    }

    private static void registerFurnaceItems(BlockEntityType<? extends BlockIronFurnaceTileBase> type) {
        ItemStorage.SIDED.registerForBlockEntity(
                (be, side) -> ContainerStorage.of((Container) be, side),
                type);
    }
}
