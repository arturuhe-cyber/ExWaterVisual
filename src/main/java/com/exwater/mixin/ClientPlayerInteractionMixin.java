package com.exwater.mixin;

import com.exwater.ExWaterClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ClientPlayerInteractionManager.class)
public final class ClientPlayerInteractionMixin {
    @Inject(method = "attackEntity", at = @At("HEAD"))
    private void exwater$onAttack(ClientPlayerEntity player, Entity entity, CallbackInfo callback) {
        if (entity instanceof LivingEntity) {
            ExWaterClient.getHitParticleRenderer().addHitParticle(new Vec3d(entity.getX(), entity.getY(), entity.getZ()), false);
            ExWaterClient.getDamageNumberRenderer().addDamageNumber(new Vec3d(entity.getX(), entity.getY(), entity.getZ()).add(0, entity.getHeight(), 0), 5.0f, false);
        }
    }

    @Inject(method = "breakBlock", at = @At("HEAD"))
    private void exwater$onBreak(BlockPos pos, CallbackInfoReturnable<Boolean> callback) {
        Vec3d center = Vec3d.of(pos).add(.5, .5, .5);
        ExWaterClient.getHitParticleRenderer().addHitParticle(center, false);
    }
}
