package work.lqdfxnet.peacefulbliss.fabric;

import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.fabric.platform.runtime.FabricLoadContext;
import net.fabricmc.api.ModInitializer;
import work.lqdfxnet.peacefulbliss.Peacefulbliss;

public class FabricPeacefulbliss implements ModInitializer {
    @Override
    public void onInitialize() {
        Balm.initializeMod(Peacefulbliss.MOD_ID, FabricLoadContext.INSTANCE, Peacefulbliss::initialize);
    }
}
