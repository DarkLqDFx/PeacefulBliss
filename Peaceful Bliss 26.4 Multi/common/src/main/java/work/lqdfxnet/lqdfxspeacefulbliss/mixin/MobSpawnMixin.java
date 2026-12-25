package work.lqdfxnet.lqdfxspeacefulbliss.mixin;

import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.monster.spider.CaveSpider;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionHandler;

/** Sets a mob's starting aggression. The cave spider is listed because it doesn't call the method in Mob. */
@Mixin({Mob.class, CaveSpider.class})
public abstract class MobSpawnMixin {

    @Inject(method = "finalizeSpawn", at = @At("HEAD"))
    private void lqdfxspeacefulbliss$onSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason spawnReason, SpawnGroupData groupData, CallbackInfoReturnable<SpawnGroupData> cir) {
        AggressionHandler.onSpawn((Mob) (Object) this, spawnReason);
    }
}
