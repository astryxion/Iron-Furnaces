package ironfurnaces;

import ironfurnaces.init.ClientSetup;
import net.fabricmc.api.ClientModInitializer;

public class IronFurnacesClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        ClientSetup.init();
    }
}
