package work.lqdfxnet.peacefulbliss.neoforge.client;

import net.blay09.mods.balm.client.BalmClient;
import net.blay09.mods.balm.neoforge.platform.runtime.NeoForgeLoadContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import work.lqdfxnet.peacefulbliss.Peacefulbliss;
import work.lqdfxnet.peacefulbliss.client.PeacefulblissClient;

@Mod(value = Peacefulbliss.MOD_ID, dist = Dist.CLIENT)
public class NeoForgePeacefulblissClient {

    public NeoForgePeacefulblissClient(ModContainer modContainer, IEventBus modEventBus) {
        final var context = new NeoForgeLoadContext(modContainer, modEventBus);
        BalmClient.initializeMod(Peacefulbliss.MOD_ID, context, PeacefulblissClient::initialize);
    }
}
