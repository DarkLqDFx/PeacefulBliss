package work.lqdfxnet.lqdfxspeacefulbliss;

import net.blay09.mods.balm.platform.config.reflection.Comment;
import net.blay09.mods.balm.platform.config.reflection.Config;
import net.blay09.mods.balm.platform.config.reflection.NestedType;
import net.blay09.mods.balm.platform.config.reflection.Range;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;

import java.util.List;

// Field names are the option names in the config file. They match the NeoForge-only versions of the mod.
@Config(PeacefulBliss.MOD_ID)
public class PeacefulBlissConfig {

    @Comment("Enable Debug Console output. Leave false unless otherwise asked!")
    public boolean debug_output = false;

    @Comment("Turn off Overworld surface spawning of Creepers, Skeletons, and Zombies")
    public boolean no_surface_spawns = false;

    @NestedType(String.class)
    @Comment("Mobs excluded from pacification")
    public List<String> exclude_mobs = List.of(
            "minecraft:ender_dragon", "minecraft:wither", "minecraft:elder_guardian", "minecraft:enderman",
            "minecraft:pillager", "minecraft:vindicator", "minecraft:evoker", "minecraft:ravager");

    @Comment("Allow pacification in the Nether?")
    public boolean in_nether = false;

    @Comment("Skip the Ender Dragon fight? Four end crystals on the exit portal then open another end gateway")
    public boolean pacify_end = false;

    @Range(min = "100", max = "600")
    @Comment("Aggression cooldown in ticks (min 100 [5 Sec], max 600 [30 sec])")
    public int cooldown_ticks = 100;

    public boolean isExcluded(Mob mob) {
        return exclude_mobs.contains(EntityType.getKey(mob.getType()).toString());
    }
}
