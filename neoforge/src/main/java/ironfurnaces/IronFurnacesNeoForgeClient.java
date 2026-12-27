package ironfurnaces;

import ironfurnaces.blocks.BlockWirelessEnergyHeater;
import ironfurnaces.blocks.furnaces.BlockCopperFurnace;
import ironfurnaces.blocks.furnaces.BlockCrystalFurnace;
import ironfurnaces.blocks.furnaces.BlockDiamondFurnace;
import ironfurnaces.blocks.furnaces.BlockEmeraldFurnace;
import ironfurnaces.blocks.furnaces.BlockGoldFurnace;
import ironfurnaces.blocks.furnaces.BlockIronFurnace;
import ironfurnaces.blocks.furnaces.BlockMillionFurnace;
import ironfurnaces.blocks.furnaces.BlockNetheriteFurnace;
import ironfurnaces.blocks.furnaces.BlockObsidianFurnace;
import ironfurnaces.blocks.furnaces.BlockSilverFurnace;
import ironfurnaces.blocks.furnaces.other.BlockAllthemodiumFurnace;
import ironfurnaces.blocks.furnaces.other.BlockUnobtainiumFurnace;
import ironfurnaces.blocks.furnaces.other.BlockVibraniumFurnace;
import ironfurnaces.container.BlockWirelessEnergyHeaterContainer;
import ironfurnaces.container.furnaces.BlockCopperFurnaceContainer;
import ironfurnaces.container.furnaces.BlockCrystalFurnaceContainer;
import ironfurnaces.container.furnaces.BlockDiamondFurnaceContainer;
import ironfurnaces.container.furnaces.BlockEmeraldFurnaceContainer;
import ironfurnaces.container.furnaces.BlockGoldFurnaceContainer;
import ironfurnaces.container.furnaces.BlockIronFurnaceContainer;
import ironfurnaces.container.furnaces.BlockMillionFurnaceContainer;
import ironfurnaces.container.furnaces.BlockNetheriteFurnaceContainer;
import ironfurnaces.container.furnaces.BlockObsidianFurnaceContainer;
import ironfurnaces.container.furnaces.BlockSilverFurnaceContainer;
import ironfurnaces.container.furnaces.other.BlockAllthemodiumFurnaceContainer;
import ironfurnaces.container.furnaces.other.BlockUnobtainiumFurnaceContainer;
import ironfurnaces.container.furnaces.other.BlockVibraniumFurnaceContainer;
import ironfurnaces.gui.BlockWirelessEnergyHeaterScreen;
import ironfurnaces.gui.furnaces.BlockCopperFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockCrystalFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockDiamondFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockEmeraldFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockGoldFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockIronFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockMillionFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockNetheriteFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockObsidianFurnaceScreen;
import ironfurnaces.gui.furnaces.BlockSilverFurnaceScreen;
import ironfurnaces.gui.furnaces.other.BlockAllthemodiumFurnaceScreen;
import ironfurnaces.gui.furnaces.other.BlockUnobtainiumFurnaceScreen;
import ironfurnaces.gui.furnaces.other.BlockVibraniumFurnaceScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

public final class IronFurnacesNeoForgeClient {

    public static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(IronFurnaces.MOD_ID);

    static {
        MenuScreens.ScreenConstructor<BlockIronFurnaceContainer, BlockIronFurnaceScreen> iron = BlockIronFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockGoldFurnaceContainer, BlockGoldFurnaceScreen> gold = BlockGoldFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockDiamondFurnaceContainer, BlockDiamondFurnaceScreen> diamond = BlockDiamondFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockEmeraldFurnaceContainer, BlockEmeraldFurnaceScreen> emerald = BlockEmeraldFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockObsidianFurnaceContainer, BlockObsidianFurnaceScreen> obsidian = BlockObsidianFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockCrystalFurnaceContainer, BlockCrystalFurnaceScreen> crystal = BlockCrystalFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockNetheriteFurnaceContainer, BlockNetheriteFurnaceScreen> netherite = BlockNetheriteFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockCopperFurnaceContainer, BlockCopperFurnaceScreen> copper = BlockCopperFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockSilverFurnaceContainer, BlockSilverFurnaceScreen> silver = BlockSilverFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockMillionFurnaceContainer, BlockMillionFurnaceScreen> million = BlockMillionFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockWirelessEnergyHeaterContainer, BlockWirelessEnergyHeaterScreen> heater = BlockWirelessEnergyHeaterScreen::new;
        MenuScreens.ScreenConstructor<BlockAllthemodiumFurnaceContainer, BlockAllthemodiumFurnaceScreen> allthemodium = BlockAllthemodiumFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockVibraniumFurnaceContainer, BlockVibraniumFurnaceScreen> vibranium = BlockVibraniumFurnaceScreen::new;
        MenuScreens.ScreenConstructor<BlockUnobtainiumFurnaceContainer, BlockUnobtainiumFurnaceScreen> unobtainium = BlockUnobtainiumFurnaceScreen::new;

        MENU_SCREENS.register(BlockIronFurnace.IRON_FURNACE, () -> iron);
        MENU_SCREENS.register(BlockGoldFurnace.GOLD_FURNACE, () -> gold);
        MENU_SCREENS.register(BlockDiamondFurnace.DIAMOND_FURNACE, () -> diamond);
        MENU_SCREENS.register(BlockEmeraldFurnace.EMERALD_FURNACE, () -> emerald);
        MENU_SCREENS.register(BlockObsidianFurnace.OBSIDIAN_FURNACE, () -> obsidian);
        MENU_SCREENS.register(BlockCrystalFurnace.CRYSTAL_FURNACE, () -> crystal);
        MENU_SCREENS.register(BlockNetheriteFurnace.NETHERITE_FURNACE, () -> netherite);
        MENU_SCREENS.register(BlockCopperFurnace.COPPER_FURNACE, () -> copper);
        MENU_SCREENS.register(BlockSilverFurnace.SILVER_FURNACE, () -> silver);
        MENU_SCREENS.register(BlockMillionFurnace.MILLION_FURNACE, () -> million);
        MENU_SCREENS.register(BlockWirelessEnergyHeater.HEATER, () -> heater);
        MENU_SCREENS.register(BlockAllthemodiumFurnace.ALLTHEMODIUM_FURNACE, () -> allthemodium);
        MENU_SCREENS.register(BlockVibraniumFurnace.VIBRANIUM_FURNACE, () -> vibranium);
        MENU_SCREENS.register(BlockUnobtainiumFurnace.UNOBTAINIUM_FURNACE, () -> unobtainium);
    }

    private IronFurnacesNeoForgeClient() {
    }

    public static void register(IEventBus modEventBus) {
        MENU_SCREENS.register(modEventBus);
    }
}
