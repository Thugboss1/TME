// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.render;

import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import com.rwtema.extrautils2.utils.datastructures.WeakSet;

public class LayersHandler
{
    public static WeakSet<RenderLivingBase<?>> initRenderers;
    public static WeakLinkedSet<RenderLivingBase<?>> toInit;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new LayersHandler());
    }
    
    @SubscribeEvent
    public void renderStart(final RenderLivingEvent.Pre event) {
        if (!LayersHandler.initRenderers.contains(event.getRenderer())) {
            LayersHandler.initRenderers.add((RenderLivingBase<?>)event.getRenderer());
            LayersHandler.toInit.add((RenderLivingBase<?>)event.getRenderer());
        }
    }
    
    @SubscribeEvent
    public void layers(final TickEvent.RenderTickEvent event) {
        if (LayersHandler.toInit.isEmpty()) {
            return;
        }
        for (final RenderLivingBase<?> renderLivingBase : LayersHandler.toInit) {
            this.addLayers(renderLivingBase);
        }
        LayersHandler.toInit.clear();
    }
    
    private void addLayers(final RenderLivingBase<?> renderer) {
        if (renderer instanceof RenderPlayer) {
            final RenderPlayer renderPlayer = (RenderPlayer)renderer;
            renderer.func_177094_a((LayerRenderer)new LayerWings(renderPlayer));
            renderer.func_177094_a((LayerRenderer)new LayerSword(renderPlayer));
        }
    }
    
    static {
        LayersHandler.initRenderers = new WeakSet<RenderLivingBase<?>>();
        LayersHandler.toInit = new WeakLinkedSet<RenderLivingBase<?>>();
    }
}
