package work.lqdfxnet.lqdfxspeacefulbliss.Utilities;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import work.lqdfxnet.lqdfxspeacefulbliss.Config;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class AggressionManager {
    private static final Map<UUID, MobAggressionData> CACHE = new ConcurrentHashMap<>();

    public static MobAggressionData get(Mob mob) {
        return CACHE.computeIfAbsent(mob.getUUID(), uuid -> loadFromEntity(mob));
    }

    // Excluded mobs, mobs from spawners, events, jockeys etc. and mobs in an unpacified Nether are left alone.
    // The Nether rule follows where the mob is now, so it changes when the mob goes through a portal.
    public static boolean staysVanilla(Mob mob) {
        return Config.isExcluded(mob) || isInVanillaNether(mob) || get(mob).isAlwaysVanilla();
    }

    private static boolean isInVanillaNether(Mob mob) {
        return !Config.peaceful_nether.getAsBoolean() && mob.level().dimension() == Level.NETHER;
    }

    public static void update(Mob mob, MobAggressionData data) {
        CACHE.replace(mob.getUUID(), data);
        saveToEntity(mob, data);

    }

    public static void onMobRemoved(Mob mob) {
        CACHE.remove(mob.getUUID());
    }

    private static MobAggressionData loadFromEntity(Mob mob) {
        CompoundTag tag = mob.getPersistentData().getCompoundOrEmpty("peaceful_bliss");
        return MobAggressionData.load(tag);
    }

    private static void saveToEntity(Mob mob, MobAggressionData data) {
        CompoundTag root = mob.getPersistentData();
        CompoundTag tag = data.save();
        root.put("peaceful_bliss", tag);
    }


}

