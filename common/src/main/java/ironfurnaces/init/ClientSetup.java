package ironfurnaces.init;

import ironfurnaces.gui.BlockWirelessEnergyHeaterScreen;
import ironfurnaces.gui.furnaces.*;
import ironfurnaces.gui.furnaces.other.BlockAllthemodiumFurnaceScreen;
import ironfurnaces.gui.furnaces.other.BlockUnobtainiumFurnaceScreen;
import ironfurnaces.gui.furnaces.other.BlockVibraniumFurnaceScreen;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public class ClientSetup {

    public static void init() {
        register(Registration.IRON_FURNACE_CONTAINER, BlockIronFurnaceScreen::new);
        register(Registration.GOLD_FURNACE_CONTAINER, BlockGoldFurnaceScreen::new);
        register(Registration.DIAMOND_FURNACE_CONTAINER, BlockDiamondFurnaceScreen::new);
        register(Registration.EMERALD_FURNACE_CONTAINER, BlockEmeraldFurnaceScreen::new);
        register(Registration.OBSIDIAN_FURNACE_CONTAINER, BlockObsidianFurnaceScreen::new);
        register(Registration.CRYSTAL_FURNACE_CONTAINER, BlockCrystalFurnaceScreen::new);
        register(Registration.NETHERITE_FURNACE_CONTAINER, BlockNetheriteFurnaceScreen::new);
        register(Registration.COPPER_FURNACE_CONTAINER, BlockCopperFurnaceScreen::new);
        register(Registration.SILVER_FURNACE_CONTAINER, BlockSilverFurnaceScreen::new);
        register(Registration.MILLION_FURNACE_CONTAINER, BlockMillionFurnaceScreen::new);
        register(Registration.HEATER_CONTAINER, BlockWirelessEnergyHeaterScreen::new);
        register(Registration.ALLTHEMODIUM_FURNACE_CONTAINER, BlockAllthemodiumFurnaceScreen::new);
        register(Registration.VIBRANIUM_FURNACE_CONTAINER, BlockVibraniumFurnaceScreen::new);
        register(Registration.UNOBTAINIUM_FURNACE_CONTAINER, BlockUnobtainiumFurnaceScreen::new);
    }

    private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void register(
            MenuType<M> type, MenuScreens.ScreenConstructor<M, U> factory) {
        ResourceKey<MenuScreens.ScreenConstructor<?, ?>> key = ResourceKey.create(
                ClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(type));
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, key, factory);
    }
}
