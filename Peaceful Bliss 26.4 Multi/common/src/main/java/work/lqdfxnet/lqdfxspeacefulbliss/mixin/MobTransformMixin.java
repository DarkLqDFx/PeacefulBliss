package work.lqdfxnet.lqdfxspeacefulbliss.mixin;

import net.minecraft.world.entity.ConversionParams;
import net.minecraft.world.entity.ConversionType;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionHandler;

/** Carries aggression over when a mob turns into another one. Slimes that split are not included. */
@Mixin(Mob.class)
public abstract class MobTransformMixin {

    @Inject(
            method = "convertTo(Lnet/minecraft/world/entity/EntityType;Lnet/minecraft/world/entity/ConversionParams;Lnet/minecraft/world/entity/EntitySpawnReason;Lnet/minecraft/world/entity/ConversionParams$AfterConversion;)Lnet/minecraft/world/entity/Mob;",
            at = @At("RETURN"))
    private <T extends Mob> void lqdfxspeacefulbliss$onTransformed(EntityType<T> entityType, ConversionParams params, EntitySpawnReason spawnReason, ConversionParams.AfterConversion<T> afterConversion, CallbackInfoReturnable<T> cir) {
        Mob newMob = cir.getReturnValue();
        if (newMob != null && params.type() == ConversionType.SINGLE) {
            AggressionHandler.onTransformed((Mob) (Object) this, newMob);
        }
    }
}
