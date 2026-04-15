// 
// Decompiled by Procyon v0.6.0
// 

package bl4ckscor3.mod.particleculling.mixin;

import org.spongepowered.asm.mixin.injection.Inject;
import bl4ckscor3.mod.particleculling.ParticleCulling;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import bl4ckscor3.mod.particleculling.CullCheck;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ParticleManager.class })
public class MixinParticleManager
{
    @Redirect(method = { "renderParticles" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/Particle;renderParticle(Lnet/minecraft/client/renderer/BufferBuilder;Lnet/minecraft/entity/Entity;FFFFFF)V"))
    private void particleculling$maybeCullParticle(final Particle particle, final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (!((CullCheck)particle).isCulled()) {
            particle.func_180434_a(buffer, entity, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
        }
    }
    
    @Redirect(method = { "renderLitParticles" }, at = @At(value = "INVOKE", target = "Lnet/minecraft/client/particle/Particle;renderParticle(Lnet/minecraft/client/renderer/BufferBuilder;Lnet/minecraft/entity/Entity;FFFFFF)V"))
    private void particleculling$maybeCullLitParticle(final Particle particle, final BufferBuilder buffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (!((CullCheck)particle).isCulled()) {
            particle.func_180434_a(buffer, entity, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
        }
    }
    
    @Inject(method = { "addEffect" }, at = { @At("TAIL") })
    private void particleculling$initializeCullState(final Particle particle, final CallbackInfo ci) {
        ((CullCheck)particle).setCulled(!ParticleCulling.isParticleIgnored(particle.getClass()));
    }
}
