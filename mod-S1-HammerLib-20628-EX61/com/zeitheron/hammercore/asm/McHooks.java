// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import com.zeitheron.hammercore.api.events.EntityItemHurtEvent;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.item.EntityItem;
import com.zeitheron.hammercore.api.events.PostRenderChunkEvent;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.BlockRenderLayer;
import com.zeitheron.hammercore.api.events.DisableLightingEvent;
import com.zeitheron.hammercore.api.events.EnableLightingEvent;
import com.zeitheron.hammercore.api.events.RenderTileEntityEvent;
import com.zeitheron.hammercore.api.events.RenderEntityEvent;
import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.api.events.ProfilerEndEvent;
import com.zeitheron.hammercore.api.events.ProfilerEndStartEvent;
import com.zeitheron.hammercore.api.events.ProfilerStartEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.api.events.PreRenderChunkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.renderer.chunk.RenderChunk;
import com.zeitheron.hammercore.api.tile.ITickSlipAwareTile;
import com.zeitheron.hammercore.cfg.tickslip.TickSlipConfig;
import com.zeitheron.hammercore.api.tile.ITickSlipPreventTile;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ITickable;

public class McHooks
{
    public static final boolean[] FEATURES;
    
    public static void enableFeature(final EnumMcHook hook) {
        McHooks.FEATURES[hook.ordinal()] = true;
    }
    
    public static void tickTile(final ITickable tickable) {
        if (tickable instanceof TileEntity && !(tickable instanceof ITickSlipPreventTile)) {
            final TileEntity tile = (TileEntity)tickable;
            final int rate = TickSlipConfig.getTickRate(tile.func_145838_q());
            if (tile instanceof ITickSlipAwareTile) {
                ((ITickSlipAwareTile)tile).handleInterpolations(rate);
            }
            final long val = tile.func_145831_w().func_72820_D() + tile.func_174877_v().func_177986_g() * 36824626L;
            if (val % rate == 0L) {
                tickable.func_73660_a();
            }
        }
        else {
            tickable.func_73660_a();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void preRenderChunk(final RenderChunk c) {
        if (McHooks.FEATURES[0]) {
            MinecraftForge.EVENT_BUS.post((Event)new PreRenderChunkEvent(c));
        }
    }
    
    public static void profilerStart(final String section) {
        if (McHooks.FEATURES[1]) {
            MinecraftForge.EVENT_BUS.post((Event)new ProfilerStartEvent(section));
        }
    }
    
    public static void profilerEndStart(final String section) {
        if (McHooks.FEATURES[2]) {
            MinecraftForge.EVENT_BUS.post((Event)new ProfilerEndStartEvent(section));
        }
    }
    
    public static void profilerEnd() {
        if (McHooks.FEATURES[3]) {
            MinecraftForge.EVENT_BUS.post((Event)ProfilerEndEvent.INSTANCE);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderEntity(final Entity e) {
        if (McHooks.FEATURES[4]) {
            MinecraftForge.EVENT_BUS.post((Event)new RenderEntityEvent(e));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void renderTileEntity(final TileEntity e) {
        if (McHooks.FEATURES[5]) {
            MinecraftForge.EVENT_BUS.post((Event)new RenderTileEntityEvent(e));
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void enableLighting() {
        if (McHooks.FEATURES[6]) {
            MinecraftForge.EVENT_BUS.post((Event)EnableLightingEvent.INSTANCE);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void disableLighting() {
        if (McHooks.FEATURES[7]) {
            MinecraftForge.EVENT_BUS.post((Event)DisableLightingEvent.INSTANCE);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void postRenderChunk(final RenderChunk renderChunk, final BlockRenderLayer layer, final float x, final float y, final float z, final BufferBuilder bufferBuilderIn, final CompiledChunk compiledChunkIn) {
        if (McHooks.FEATURES[8]) {
            MinecraftForge.EVENT_BUS.post((Event)new PostRenderChunkEvent(renderChunk, layer, x, y, z, bufferBuilderIn, compiledChunkIn));
        }
    }
    
    public static boolean attackEntityItem(final EntityItem item, final DamageSource src, final float amount) {
        if (McHooks.FEATURES[9]) {
            final EntityItemHurtEvent e = new EntityItemHurtEvent(item, src, amount);
            return MinecraftForge.EVENT_BUS.post((Event)e);
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public static void setTransform(final ItemCameraTransforms.TransformType t) {
        client.itemTransformType = t;
    }
    
    @SideOnly(Side.CLIENT)
    public static ItemCameraTransforms.TransformType getItemTransformType() {
        return client.itemTransformType;
    }
    
    static {
        FEATURES = new boolean[EnumMcHook.values().length];
    }
    
    public enum EnumMcHook
    {
        PRE_RENDER_CHUNK, 
        PROFILER_START, 
        PROFILER_END_START, 
        PROFILER_END, 
        RENDER_ENTITY, 
        RENDER_TILE_ENTITY, 
        ENABLE_LIGHTING, 
        DISABLE_LIGHTING, 
        POST_RENDER_CHUNK, 
        ENTITY_ITEM_HURT;
    }
    
    @SideOnly(Side.CLIENT)
    public static class client
    {
        public static ItemCameraTransforms.TransformType itemTransformType;
        
        static {
            client.itemTransformType = ItemCameraTransforms.TransformType.NONE;
        }
    }
}
