package work.lqdfxnet.lqdfxspeacefulbliss.mixin;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.behavior.StartAttacking;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import work.lqdfxnet.lqdfxspeacefulbliss.aggression.AggressionHandler;

/** Stops passive mobs that use brains (piglins, hoglins) from targeting players. */
@Mixin(StartAttacking.class)
public abstract class StartAttackingMixin {

    @ModifyVariable(
            method = "create(Lnet/minecraft/world/entity/ai/behavior/StartAttacking$StartAttackingCondition;Lnet/minecraft/world/entity/ai/behavior/StartAttacking$TargetFinder;)Lnet/minecraft/world/entity/ai/behavior/BehaviorControl;",
            at = @At("HEAD"), argsOnly = true)
    private static <E extends Mob> StartAttacking.TargetFinder<E> lqdfxspeacefulbliss$filterTarget(StartAttacking.TargetFinder<E> finder) {
        return (level, mob) -> finder.get(level, mob).filter(target -> AggressionHandler.canTarget(mob, target));
    }
}
