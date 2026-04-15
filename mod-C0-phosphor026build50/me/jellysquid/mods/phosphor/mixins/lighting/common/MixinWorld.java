// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.common;

import me.jellysquid.mods.phosphor.api.ILightingEngine;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumSkyBlock;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import me.jellysquid.mods.phosphor.mod.world.lighting.LightingEngine;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;

@Mixin({ World.class })
public abstract class MixinWorld implements ILightingEngineProvider
{
    private LightingEngine lightingEngine;
    
    @Inject(method = { "<init>" }, at = { @At("RETURN") })
    private void onConstructed(final CallbackInfo ci) {
        this.lightingEngine = new LightingEngine((World)this);
    }
    
    @Inject(method = { "checkLightFor" }, at = { @At("HEAD") }, cancellable = true)
    private void checkLightFor(final EnumSkyBlock type, final BlockPos pos, final CallbackInfoReturnable<Boolean> cir) {
        this.lightingEngine.scheduleLightUpdate(type, pos);
        cir.setReturnValue(true);
    }
    
    @Override
    public LightingEngine getLightingEngine() {
        return this.lightingEngine;
    }
}
