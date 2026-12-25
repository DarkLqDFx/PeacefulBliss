package work.lqdfxnet.lqdfxspeacefulbliss.fabric.client;

import net.blay09.mods.balm.client.BalmClient;
import net.blay09.mods.balm.fabric.platform.runtime.FabricLoadContext;
import net.fabricmc.api.ClientModInitializer;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;
import work.lqdfxnet.lqdfxspeacefulbliss.client.PeacefulBlissClient;

public class FabricPeacefulBlissClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        BalmClient.initializeMod(PeacefulBliss.MOD_ID, FabricLoadContext.INSTANCE, PeacefulBlissClient::initialize);
    }
}
