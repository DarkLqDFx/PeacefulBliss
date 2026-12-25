package work.lqdfxnet.lqdfxspeacefulbliss.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionHandler;

/** Stops passive mobs that use goals (zombies, skeletons, creepers) from targeting players. */
@Mixin(Mob.class)
public abstract class MobTargetMixin {

    @ModifyVariable(method = "setTarget", at = @At("HEAD"), argsOnly = true)
    private LivingEntity lqdfxspeacefulbliss$filterTarget(LivingEntity target) {
        return AggressionHandler.canTarget((Mob) (Object) this, target) ? target : null;
    }
}
