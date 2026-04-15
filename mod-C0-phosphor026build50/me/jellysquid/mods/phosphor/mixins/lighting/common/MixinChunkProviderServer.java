// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.common;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import java.util.Set;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.world.WorldServer;
import net.minecraft.world.gen.ChunkProviderServer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ ChunkProviderServer.class })
public abstract class MixinChunkProviderServer
{
    @Shadow
    @Final
    public WorldServer field_73251_h;
    @Shadow
    @Final
    private Set<Long> field_73248_b;
    
    @Inject(method = { "saveChunks" }, at = { @At("HEAD") })
    private void onSaveChunks(final boolean all, final CallbackInfoReturnable<Boolean> cir) {
        ((ILightingEngineProvider)this.field_73251_h).getLightingEngine().processLightUpdates();
    }
    
    @Inject(method = { "tick" }, at = { @At("HEAD") })
    private void onTick(final CallbackInfoReturnable<Boolean> cir) {
        if (!this.field_73251_h.field_73058_d && !this.field_73248_b.isEmpty()) {
            ((ILightingEngineProvider)this.field_73251_h).getLightingEngine().processLightUpdates();
        }
    }
}
