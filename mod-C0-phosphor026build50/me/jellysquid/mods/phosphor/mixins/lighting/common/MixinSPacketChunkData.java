// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.common;

import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.network.play.server.SPacketChunkData;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ SPacketChunkData.class })
public abstract class MixinSPacketChunkData
{
    @Inject(method = { "calculateChunkSize" }, at = { @At("HEAD") })
    private void onCalculateChunkSize(final Chunk chunkIn, final boolean hasSkyLight, final int changedSectionFilter, final CallbackInfoReturnable<Integer> cir) {
        ((ILightingEngineProvider)chunkIn).getLightingEngine().processLightUpdates();
    }
}
