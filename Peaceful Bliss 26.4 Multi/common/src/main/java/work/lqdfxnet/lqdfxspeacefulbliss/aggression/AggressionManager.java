package work.lqdfxnet.lqdfxspeacefulbliss.aggression;

import net.blay09.mods.balm.Balm;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Mob;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public final class AggressionManager {

    private static final String DATA_KEY = "peaceful_bliss";
    private static final Map<UUID, MobAggressionData> CACHE = new ConcurrentHashMap<>();

    // Reads data saved by the NeoForge-only versions of the mod, which stored it in a different place
    private static Function<Mob, CompoundTag> legacyData = mob -> new CompoundTag();

    private AggressionManager() {
    }

    public static void setLegacyDataReader(Function<Mob, CompoundTag> reader) {
        legacyData = reader;
    }

    public static MobAggressionData get(Mob mob) {
        return CACHE.computeIfAbsent(mob.getUUID(), uuid -> loadFromEntity(mob));
    }

    public static void update(Mob mob, MobAggressionData data) {
        // Only replace here. A mob that is still being spawned may never reach the level, and would stay cached forever.
        CACHE.replace(mob.getUUID(), data);
        saveToEntity(mob, data);
    }

    public static void onMobRemoved(Mob mob) {
        CACHE.remove(mob.getUUID());
    }

    private static MobAggressionData loadFromEntity(Mob mob) {
        CompoundTag tag = Balm.hooks().getPersistentData(mob).getCompoundOrEmpty(DATA_KEY);
        return MobAggressionData.load(tag.isEmpty() ? legacyData.apply(mob) : tag);
    }

    private static void saveToEntity(Mob mob, MobAggressionData data) {
        Balm.hooks().getPersistentData(mob).put(DATA_KEY, data.save());
        // The first tag Balm hands out for a mob isn't attached to it yet. Asking again once it has content attaches it.
        // Without this, mobs that are saved before their first tick (chunk generation, portals) lose their data.
        Balm.hooks().getPersistentData(mob);
    }
}
