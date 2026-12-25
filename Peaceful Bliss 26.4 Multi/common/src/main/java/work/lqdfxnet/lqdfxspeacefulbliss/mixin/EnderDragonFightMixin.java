package work.lqdfxnet.lqdfxspeacefulbliss.mixin;

import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.level.dimension.end.DragonRespawnStage;
import net.minecraft.world.level.dimension.end.EnderDragonFight;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import work.lqdfxnet.lqdfxspeacefulbliss.PeacefulBliss;

import java.util.List;
import java.util.UUID;

/**
 * The "Pacify the End?" option. The dragon counts as beaten without a fight, and the four end crystals
 * that normally bring it back open another end gateway instead.
 */
@Mixin(EnderDragonFight.class)
public abstract class EnderDragonFightMixin {

    @Unique
    private static final Identifier lqdfxspeacefulbliss$FREE_THE_END = Identifier.withDefaultNamespace("end/kill_dragon");

    @Shadow
    private ServerBossEvent dragonEvent;
    @Shadow
    private ServerLevel level;
    @Shadow
    @Final
    private List<Integer> gateways;
    @Shadow
    private boolean dragonKilled;
    @Shadow
    private @Nullable UUID dragonUUID;
    @Shadow
    private @Nullable DragonRespawnStage respawnStage;

    @Shadow
    private void spawnExitPortal(boolean activated) {
        throw new AssertionError();
    }

    @Shadow
    private void spawnNewGateway() {
        throw new AssertionError();
    }

    /** A respawn that had already started when the option was turned on is left to finish first. */
    @Unique
    private boolean lqdfxspeacefulbliss$isPacified() {
        return PeacefulBliss.config().pacify_end && respawnStage == null;
    }

    /** Runs once the main island is loaded and scanned, just before the game would create the dragon. */
    @Inject(method = "tick", at = @At(value = "FIELD", target = "Lnet/minecraft/world/level/dimension/end/EnderDragonFight;respawnStage:Lnet/minecraft/world/level/dimension/end/DragonRespawnStage;", ordinal = 0))
    private void lqdfxspeacefulbliss$skipFight(CallbackInfo ci) {
        if (dragonKilled || !lqdfxspeacefulbliss$isPacified()) return;

        // hasPreviouslyKilledDragon stays false, so a first real kill still drops the egg if the option is turned off later
        dragonKilled = true;
        lqdfxspeacefulbliss$removeDragon();
        spawnExitPortal(true);
        spawnNewGateway();
        ((EnderDragonFight) (Object) this).setDirty();
        PeacefulBliss.LOGGER.info("Pacified the End: skipped the dragon fight");
    }

    /** Runs every second for the players on the main island. */
    @Inject(method = "updatePlayers", at = @At("TAIL"))
    private void lqdfxspeacefulbliss$onPlayerScan(CallbackInfo ci) {
        if (!dragonKilled || !lqdfxspeacefulbliss$isPacified()) return;

        // The dragon may have been in an unloaded chunk when the fight was skipped
        lqdfxspeacefulbliss$removeDragon();

        AdvancementHolder advancement = level.getServer().getAdvancements().get(lqdfxspeacefulbliss$FREE_THE_END);
        if (advancement == null) return;
        for (ServerPlayer player : dragonEvent.getPlayers()) {
            AdvancementProgress progress = player.getAdvancements().getOrStartProgress(advancement);
            if (progress.isDone()) continue;
            for (String criterion : progress.getRemainingCriteria()) {
                player.getAdvancements().award(advancement, criterion);
            }
        }
    }

    /** Hides the boss bar during the few seconds before the main island has loaded. */
    @ModifyArg(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerBossEvent;setVisible(Z)V"))
    private boolean lqdfxspeacefulbliss$hideBossBar(boolean visible) {
        return visible && !lqdfxspeacefulbliss$isPacified();
    }

    @Inject(method = "respawnDragon", at = @At("HEAD"), cancellable = true)
    private void lqdfxspeacefulbliss$openGatewayInstead(List<EndCrystal> crystals, CallbackInfo ci) {
        if (!dragonKilled || !lqdfxspeacefulbliss$isPacified()) return;
        ci.cancel();

        if (gateways.isEmpty()) {
            Component message = Component.translatableWithFallback("lqdfxspeacefulbliss.message.all_gateways_open", "All end gateways are already open");
            dragonEvent.getPlayers().forEach(player -> player.sendOverlayMessage(message));
            return;
        }

        for (EndCrystal crystal : crystals) {
            level.sendParticles(ParticleTypes.EXPLOSION, crystal.getX(), crystal.getY() + 1, crystal.getZ(), 1, 0, 0, 0, 0);
            // Crystals in the End light a fire where they stand, which would block placing the next ones
            if (level.getBlockState(crystal.blockPosition()).is(BlockTags.FIRE)) level.removeBlock(crystal.blockPosition(), false);
            crystal.discard();
        }
        spawnNewGateway();
    }

    @Unique
    private void lqdfxspeacefulbliss$removeDragon() {
        // A dying dragon was really killed, so it gets to finish its animation and drop its experience
        if (dragonUUID != null && level.getEntity(dragonUUID) instanceof EnderDragon dragon && !dragon.isDeadOrDying()) {
            dragon.discard();
        }
    }
}
