package ironfurnaces.capability;

import net.minecraft.world.entity.player.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Loader-neutral player attachments. Fabric and NeoForge 26.3 used different attachment APIs;
 * this keeps the same in-memory player data for both loaders.
 */
public final class PlayerAttachments {

    private static final Map<UUID, PlayerFurnacesListProvider> FURNACES = new ConcurrentHashMap<>();
    private static final Map<UUID, PlayerShowConfigProvider> SHOW_CONFIG = new ConcurrentHashMap<>();

    private PlayerAttachments() {
    }

    public static PlayerFurnacesListProvider furnaces(Player player) {
        return FURNACES.computeIfAbsent(player.getUUID(), id -> new PlayerFurnacesListProvider());
    }

    public static PlayerShowConfigProvider showConfig(Player player) {
        return SHOW_CONFIG.computeIfAbsent(player.getUUID(), id -> new PlayerShowConfigProvider());
    }
}
