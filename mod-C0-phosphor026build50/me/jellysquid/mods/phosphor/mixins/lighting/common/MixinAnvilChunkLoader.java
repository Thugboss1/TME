// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mixins.lighting.common;

import me.jellysquid.mods.phosphor.api.IChunkLightingData;
import me.jellysquid.mods.phosphor.mod.world.lighting.LightingHooks;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.nbt.NBTTagCompound;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import me.jellysquid.mods.phosphor.api.ILightingEngineProvider;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ AnvilChunkLoader.class })
public abstract class MixinAnvilChunkLoader
{
    @Inject(method = { "saveChunk" }, at = { @At("HEAD") })
    private void onConstructed(final World world, final Chunk chunkIn, final CallbackInfo callbackInfo) {
        ((ILightingEngineProvider)world).getLightingEngine().processLightUpdates();
    }
    
    @Inject(method = { "readChunkFromNBT" }, at = { @At("RETURN") })
    private void onReadChunkFromNBT(final World world, final NBTTagCompound compound, final CallbackInfoReturnable<Chunk> cir) {
        final Chunk chunk = cir.getReturnValue();
        LightingHooks.readNeighborLightChecksFromNBT(chunk, compound);
        ((IChunkLightingData)chunk).setLightInitialized(compound.func_74767_n("LightPopulated"));
    }
    
    @Inject(method = { "writeChunkToNBT" }, at = { @At("RETURN") })
    private void onWriteChunkToNBT(final Chunk chunk, final World world, final NBTTagCompound compound, final CallbackInfo ci) {
        LightingHooks.writeNeighborLightChecksToNBT(chunk, compound);
        compound.func_74757_a("LightPopulated", ((IChunkLightingData)chunk).isLightInitialized());
    }
}
