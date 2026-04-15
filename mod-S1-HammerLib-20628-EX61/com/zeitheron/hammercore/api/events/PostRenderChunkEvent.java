// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;

@SideOnly(Side.CLIENT)
public class PostRenderChunkEvent extends Event
{
    RenderChunk renderChunk;
    BlockRenderLayer layer;
    float x;
    float y;
    float z;
    BufferBuilder bufferBuilderIn;
    CompiledChunk compiledChunkIn;
    
    public PostRenderChunkEvent(final RenderChunk renderChunk, final BlockRenderLayer layer, final float x, final float y, final float z, final BufferBuilder bufferBuilderIn, final CompiledChunk compiledChunkIn) {
        this.renderChunk = renderChunk;
        this.layer = layer;
        this.x = x;
        this.y = y;
        this.z = z;
        this.bufferBuilderIn = bufferBuilderIn;
        this.compiledChunkIn = compiledChunkIn;
    }
    
    public RenderChunk getRenderChunk() {
        return this.renderChunk;
    }
    
    public BlockRenderLayer getLayer() {
        return this.layer;
    }
    
    public float getX() {
        return this.x;
    }
    
    public float getY() {
        return this.y;
    }
    
    public float getZ() {
        return this.z;
    }
    
    public BufferBuilder getBufferBuilder() {
        return this.bufferBuilderIn;
    }
    
    public CompiledChunk getCompiledChunk() {
        return this.compiledChunkIn;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.POST_RENDER_CHUNK);
    }
}
