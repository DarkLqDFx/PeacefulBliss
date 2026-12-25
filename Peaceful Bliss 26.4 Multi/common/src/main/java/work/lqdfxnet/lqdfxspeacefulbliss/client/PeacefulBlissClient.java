package work.lqdfxnet.lqdfxspeacefulbliss.client;

import net.blay09.mods.balm.client.BalmClientRegistrars;
import net.blay09.mods.balm.client.platform.event.callback.ClientLifecycleCallback;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;

public class PeacefulBlissClient {

    public static void initialize(BalmClientRegistrars registrars) {
        // The client doesn't exist yet when NeoForge creates the mod, so wait until it has started
        ClientLifecycleCallback.Started.EVENT.register(client ->
                PeacefulBliss.LOGGER.info("Thank you {}, for using my mod!", client.getUser().getName()));
    }
}
