package work.lqdfxnet.lqdfxspeacefulbliss.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.ServerLevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionHandler;

/** Applies the "no surface spawns" option before the game creates the mob. */
@Mixin(SpawnPlacements.class)
public abstract class SpawnPlacementsMixin {

    @Inject(method = "checkSpawnRules", at = @At("HEAD"), cancellable = true)
    private static void lqdfxspeacefulbliss$blockSurfaceSpawns(EntityType<?> type, ServerLevelAccessor level, EntitySpawnReason spawnReason, BlockPos pos, RandomSource random, CallbackInfoReturnable<Boolean> cir) {
        if (AggressionHandler.blocksSpawn(type, level, spawnReason, pos)) cir.setReturnValue(false);
    }
}
