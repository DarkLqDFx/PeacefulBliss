package work.lqdfxnet.lqdfxspeacefulbliss.aggression;

import net.minecraft.core.BlockPos;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jspecify.annotations.Nullable;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBlissConfig;

/**
 * The mod's rules. Aggression is 0 = vanilla, 1 = passive to players, 2 = provoked.
 */
public final class AggressionHandler {

    private AggressionHandler() {
    }

    // -----------------------------
    // Spawning
    // -----------------------------

    /** Whether the "no surface spawns" option stops this spawn. Pos is the block the mob would stand in. */
    public static boolean blocksSpawn(EntityType<?> type, ServerLevelAccessor level, EntitySpawnReason reason, BlockPos pos) {
        // Spawners, spawn eggs, commands and events are not surface spawns
        if (reason != EntitySpawnReason.NATURAL && reason != EntitySpawnReason.CHUNK_GENERATION) return false;
        if (type != EntityTypes.CREEPER && type != EntityTypes.SKELETON && type != EntityTypes.ZOMBIE) return false;

        return PeacefulBliss.config().no_surface_spawns
                && level.getLevel().dimension() == Level.OVERWORLD
                && level.canSeeSky(pos);
    }

    public static void onSpawn(Mob mob, EntitySpawnReason reason) {
        if (mob.level().isClientSide()) return;
        if (mob.getType().getCategory() != MobCategory.MONSTER) return;

        AggressionManager.update(mob, isForcedVanillaSpawn(reason)
                ? MobAggressionData.alwaysVanilla()
                : new MobAggressionData(PeacefulBliss.config().isExcluded(mob) ? 0 : 1, 0));
    }

    /**
     * Excluded mobs, mobs from spawners, events, jockeys etc. and mobs in an unpacified Nether are left alone.
     * The Nether rule follows where the mob is now, so it changes when the mob goes through a portal.
     */
    private static boolean staysVanilla(Mob mob) {
        PeacefulBlissConfig config = PeacefulBliss.config();
        return config.isExcluded(mob)
                || !config.in_nether && mob.level().dimension() == Level.NETHER
                || AggressionManager.get(mob).isAlwaysVanilla();
    }

    /** Hoglin to zoglin, zombie to drowned and so on. The new mob takes over the old mob's aggression. */
    public static void onTransformed(Mob oldMob, Mob newMob) {
        if (oldMob.level().isClientSide()) return;
        if (oldMob.getType().getCategory() != MobCategory.MONSTER || newMob.getType().getCategory() != MobCategory.MONSTER) return;

        // An excluded mob stays vanilla, even if what it turns into isn't on the list
        AggressionManager.update(newMob, PeacefulBliss.config().isExcluded(oldMob)
                ? MobAggressionData.alwaysVanilla()
                : AggressionManager.get(oldMob).copy());
        if (oldMob.isRemoved()) AggressionManager.onMobRemoved(oldMob);
    }

    private static boolean isForcedVanillaSpawn(EntitySpawnReason reason) {
        return reason == EntitySpawnReason.SPAWNER
                || reason == EntitySpawnReason.TRIAL_SPAWNER
                || reason == EntitySpawnReason.EVENT
                || reason == EntitySpawnReason.REINFORCEMENT
                || reason == EntitySpawnReason.JOCKEY
                || reason == EntitySpawnReason.TRIGGERED;
    }

    // -----------------------------
    // Targeting
    // -----------------------------

    /** Whether the mob may start targeting this entity. Only passive monsters targeting players are stopped. */
    public static boolean canTarget(Mob mob, @Nullable LivingEntity target) {
        if (!(target instanceof Player)) return true;
        if (mob.level().isClientSide()) return true;
        if (mob.getType().getCategory() != MobCategory.MONSTER) return true;
        if (staysVanilla(mob)) return true;

        MobAggressionData data = AggressionManager.get(mob);
        logDebug("canTarget", mob, data);
        return data.mobAggression() != 1;
    }

    // -----------------------------
    // Damage and cooldown
    // -----------------------------

    public static void onDamaged(Mob mob, DamageSource source) {
        if (staysVanilla(mob)) return;

        Entity attacker = findAttacker(source);
        if (attacker instanceof Mob attackingMob) {
            mob.setTarget(attackingMob);
            return;
        }

        if (!(attacker instanceof Player)) return;

        MobAggressionData data = AggressionManager.get(mob);
        data.setMobAggression(2);
        data.setLastAggressionTimestamp(mob.level().getGameTime());
        AggressionManager.update(mob, data);
        logDebug("onDamaged", mob, data);
    }

    private static @Nullable Entity findAttacker(DamageSource source) {
        if (source.getEntity() != null) return source.getEntity();
        return source.getDirectEntity() instanceof Projectile projectile ? projectile.getOwner() : null;
    }

    public static void tick(Mob mob) {
        MobAggressionData data = AggressionManager.get(mob);
        if (data.mobAggression() != 2 || staysVanilla(mob)) return;

        logDebug("tick", mob, data);
        if (elapsed(mob, data) >= PeacefulBliss.config().cooldown_ticks) {
            data.setMobAggression(1);
            data.setLastAggressionTimestamp(0);
            AggressionManager.update(mob, data);
            mob.setTarget(null);
        }
    }

    private static long elapsed(Mob mob, MobAggressionData data) {
        return data.lastAggressionTimestamp() == 0 ? 0 : mob.level().getGameTime() - data.lastAggressionTimestamp();
    }

    private static void logDebug(String event, Mob mob, MobAggressionData data) {
        if (!PeacefulBliss.config().debug_output) return;

        PeacefulBliss.LOGGER.info("{} | Mob: {} | UUID: {} | Aggression: {} | Last Aggression: {} | Elapsed: {} ticks",
                event, mob.getName().getString(), mob.getUUID(), data.mobAggression(), data.lastAggressionTimestamp(), elapsed(mob, data));
    }
}
