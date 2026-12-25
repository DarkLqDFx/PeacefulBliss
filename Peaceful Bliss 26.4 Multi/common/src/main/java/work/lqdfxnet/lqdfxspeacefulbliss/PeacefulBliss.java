package work.lqdfxnet.lqdfxspeacefulbliss;

import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.core.BalmRegistrars;
import net.blay09.mods.balm.platform.event.callback.EntityCallback;
import net.blay09.mods.balm.platform.event.callback.LivingEntityCallback;
import net.blay09.mods.balm.platform.event.callback.ServerTickCallback;
import net.minecraft.world.entity.Mob;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionHandler;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionManager;

public class PeacefulBliss {

    public static final String MOD_ID = "lqdfxspeacefulbliss";

    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static PeacefulBlissConfig config() {
        return Balm.config().getActiveConfig(PeacefulBlissConfig.class);
    }

    public static void initialize(BalmRegistrars registrars) {
        Balm.config().registerConfig(PeacefulBlissConfig.class);

        // Spawning and targeting have no shared events, see the mixin package for those
        ServerTickCallback.ServerEntityTick.BEFORE.register(entity -> {
            if (entity instanceof Mob mob) AggressionHandler.tick(mob);
        });
        LivingEntityCallback.Damage.Before.EVENT.register((entity, source, amount) -> {
            if (entity instanceof Mob mob && !mob.level().isClientSide()) AggressionHandler.onDamaged(mob, source);
            return amount;
        });
        EntityCallback.RemovedFromLevel.EVENT.register((level, entity) -> {
            if (entity instanceof Mob mob && !level.isClientSide()) AggressionManager.onMobRemoved(mob);
        });
    }
}
