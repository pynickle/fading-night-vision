package com.euphony.fading_night_vision.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import static com.euphony.fading_night_vision.FadingNightVision.config;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @ModifyReturnValue(method = "nightVisionScale", at = @At("RETURN"))
    private static float fading_night_vision$nightVisionScale(float original, LivingEntity camera, float partialTick) {
        int fadingOutTicks = (int) (config.fadingOutDuration * 20);
        if (fadingOutTicks <= 0) {
            return original;
        }
        MobEffectInstance effect = camera.getEffect(MobEffects.NIGHT_VISION);
        if (effect == null) {
            return original;
        }
        return !effect.endsWithin(fadingOutTicks)
                ? 1.0F
                : Math.clamp((effect.getDuration() - partialTick) / fadingOutTicks, 0.0F, 1.0F);
    }
}
