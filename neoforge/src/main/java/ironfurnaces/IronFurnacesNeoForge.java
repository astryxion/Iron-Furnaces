package ironfurnaces;

import ironfurnaces.init.AtmRecipeSupport;
import ironfurnaces.init.ModSetup;
import ironfurnaces.init.Registration;
import ironfurnaces.network.Messages;
import ironfurnaces.network.PacketFurnaceSettings;
import ironfurnaces.network.PacketShowConfig;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartedEvent;
import net.neoforged.neoforge.event.server.ServerStoppingEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod(IronFurnaces.MOD_ID)
public class IronFurnacesNeoForge {

    public IronFurnacesNeoForge(IEventBus modEventBus) {
        Config.load();
        modEventBus.addListener(this::onRegister);
        modEventBus.addListener(this::registerPayloads);
        if (FMLEnvironment.getDist() == Dist.CLIENT) {
            IronFurnacesNeoForgeClient.register(modEventBus);
        }
        NeoForge.EVENT_BUS.addListener((ServerStartedEvent event) -> AtmRecipeSupport.onServerStarted(event.getServer()));
        NeoForge.EVENT_BUS.addListener((ServerStoppingEvent event) -> AtmRecipeSupport.onServerStopping());
        Messages.SENDER = new Messages.PacketSender() {
            @Override
            public void sendToServer(net.minecraft.network.protocol.common.custom.CustomPacketPayload message) {
                ClientPacketDistributor.sendToServer(message);
            }

            @Override
            public void sendToPlayer(net.minecraft.network.protocol.common.custom.CustomPacketPayload message, ServerPlayer player) {
                PacketDistributor.sendToPlayer(player, message);
            }
        };
    }

    private void onRegister(RegisterEvent event) {
        Registration.register();
        ModSetup.init();
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(IronFurnaces.MOD_ID)
                .versioned("1.0")
                .optional();
        registrar.playToServer(PacketFurnaceSettings.TYPE, PacketFurnaceSettings.CODEC, (payload, context) -> context.enqueueWork(() -> payload.handle(context.player())));
        registrar.playToServer(PacketShowConfig.TYPE, PacketShowConfig.CODEC, (payload, context) -> context.enqueueWork(() -> payload.handle(context.player())));
    }
}
