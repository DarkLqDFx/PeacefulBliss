package work.lqdfxnet.peacefulbliss.fabric.client;

import net.blay09.mods.balm.client.BalmClient;
import net.blay09.mods.balm.fabric.platform.runtime.FabricLoadContext;
import net.fabricmc.api.ClientModInitializer;
import work.lqdfxnet.peacefulbliss.Peacefulbliss;
import work.lqdfxnet.peacefulbliss.client.PeacefulblissClient;

public class FabricPeacefulblissClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BalmClient.initializeMod(Peacefulbliss.MOD_ID, FabricLoadContext.INSTANCE, PeacefulblissClient::initialize);
    }
}
