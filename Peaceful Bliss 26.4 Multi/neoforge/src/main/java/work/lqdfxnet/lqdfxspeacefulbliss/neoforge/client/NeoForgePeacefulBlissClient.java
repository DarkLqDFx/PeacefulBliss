package work.lqdfxnet.lqdfxspeacefulbliss.neoforge.client;

import net.blay09.mods.balm.client.BalmClient;
import net.blay09.mods.balm.neoforge.platform.runtime.NeoForgeLoadContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;
import work.lqdfxnet.lqdfxspeacefulbliss.client.PeacefulBlissClient;

@Mod(value = PeacefulBliss.MOD_ID, dist = Dist.CLIENT)
public class NeoForgePeacefulBlissClient {

    public NeoForgePeacefulBlissClient(ModContainer modContainer, IEventBus modEventBus) {
        final var context = new NeoForgeLoadContext(modContainer, modEventBus);
        BalmClient.initializeMod(PeacefulBliss.MOD_ID, context, PeacefulBlissClient::initialize);
    }
}
