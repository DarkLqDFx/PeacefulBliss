package work.lqdfxnet.peacefulbliss.neoforge;

import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.neoforge.platform.runtime.NeoForgeLoadContext;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import work.lqdfxnet.peacefulbliss.Peacefulbliss;

@Mod(Peacefulbliss.MOD_ID)
public class NeoForgePeacefulbliss {

    public NeoForgePeacefulbliss(ModContainer modContainer, IEventBus modEventBus) {
        final var context = new NeoForgeLoadContext(modContainer, modEventBus);
        Balm.initializeMod(Peacefulbliss.MOD_ID, context, Peacefulbliss::initialize);
    }
}
