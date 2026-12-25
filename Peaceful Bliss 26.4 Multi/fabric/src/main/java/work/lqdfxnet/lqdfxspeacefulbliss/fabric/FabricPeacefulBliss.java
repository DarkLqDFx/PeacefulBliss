package work.lqdfxnet.lqdfxspeacefulbliss.fabric;

import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.fabric.platform.runtime.FabricLoadContext;
import net.fabricmc.api.ModInitializer;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;

public class FabricPeacefulBliss implements ModInitializer {

    @Override
    public void onInitialize() {
        Balm.initializeMod(PeacefulBliss.MOD_ID, FabricLoadContext.INSTANCE, PeacefulBliss::initialize);
    }
}
