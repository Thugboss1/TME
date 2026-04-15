// 
// Decompiled by Procyon v0.6.0
// 

package bl4ckscor3.mod.particleculling.mixin;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Unique;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.RenderGlobal;
import org.spongepowered.asm.mixin.Mixin;
import bl4ckscor3.mod.particleculling.CameraHolder;

@Mixin({ RenderGlobal.class })
public class MixinRenderGlobal implements CameraHolder
{
    @Unique
    private ICamera camera;
    
    @Inject(method = { "setupTerrain" }, at = { @At("HEAD") })
    private void particleculling$setCamera(final Entity viewEntity, final double partialTicks, final ICamera camera, final int frameCount, final boolean playerSpectator, final CallbackInfo callback) {
        this.camera = camera;
    }
    
    @Override
    public ICamera getCamera() {
        return this.camera;
    }
}
