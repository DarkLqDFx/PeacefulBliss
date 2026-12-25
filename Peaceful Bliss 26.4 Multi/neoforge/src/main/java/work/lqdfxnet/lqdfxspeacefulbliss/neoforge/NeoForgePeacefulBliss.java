package work.lqdfxnet.lqdfxspeacefulbliss.neoforge;

import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.neoforge.platform.runtime.NeoForgeLoadContext;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionManager;

@Mod(PeacefulBliss.MOD_ID)
public class NeoForgePeacefulBliss {

    public NeoForgePeacefulBliss(ModContainer modContainer, IEventBus modEventBus) {
        final var context = new NeoForgeLoadContext(modContainer, modEventBus);
        Balm.initializeMod(PeacefulBliss.MOD_ID, context, PeacefulBliss::initialize);

        // Mobs saved by the 26.2 and 26.3 versions keep their aggression
        AggressionManager.setLegacyDataReader(mob -> mob.getPersistentData().getCompoundOrEmpty("peaceful_bliss"));
    }
}
