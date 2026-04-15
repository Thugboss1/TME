// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.proxy;

import com.verdantartifice.thaumicwonders.client.renderers.entity.RenderFluxFireball;
import com.verdantartifice.thaumicwonders.common.entities.EntityFluxFireball;
import com.verdantartifice.thaumicwonders.client.renderers.entity.monsters.RenderCorruptionAvatar;
import com.verdantartifice.thaumicwonders.common.entities.monsters.EntityCorruptionAvatar;
import com.verdantartifice.thaumicwonders.client.renderers.entity.RenderPrimalArrow;
import com.verdantartifice.thaumicwonders.common.entities.EntityPrimalArrow;
import com.verdantartifice.thaumicwonders.client.renderers.entity.RenderHexamitePrimed;
import com.verdantartifice.thaumicwonders.common.entities.EntityHexamitePrimed;
import com.verdantartifice.thaumicwonders.client.renderers.entity.RenderVoidPortal;
import com.verdantartifice.thaumicwonders.common.entities.EntityVoidPortal;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import com.verdantartifice.thaumicwonders.client.renderers.entity.RenderFlyingCarpet;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import com.verdantartifice.thaumicwonders.common.entities.EntityFlyingCarpet;

public class ProxyEntities
{
    public void setupEntityRenderers() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFlyingCarpet.class, (IRenderFactory)new IRenderFactory<EntityFlyingCarpet>() {
            public Render<? super EntityFlyingCarpet> createRenderFor(final RenderManager manager) {
                return new RenderFlyingCarpet(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityVoidPortal.class, (IRenderFactory)new IRenderFactory<EntityVoidPortal>() {
            public Render<? super EntityVoidPortal> createRenderFor(final RenderManager manager) {
                return new RenderVoidPortal(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityHexamitePrimed.class, (IRenderFactory)new IRenderFactory<EntityHexamitePrimed>() {
            public Render<? super EntityHexamitePrimed> createRenderFor(final RenderManager manager) {
                return new RenderHexamitePrimed(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPrimalArrow.class, (IRenderFactory)new IRenderFactory<EntityPrimalArrow>() {
            public Render<? super EntityPrimalArrow> createRenderFor(final RenderManager manager) {
                return (Render<? super EntityPrimalArrow>)new RenderPrimalArrow(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityCorruptionAvatar.class, (IRenderFactory)new IRenderFactory<EntityCorruptionAvatar>() {
            public Render<? super EntityCorruptionAvatar> createRenderFor(final RenderManager manager) {
                return (Render<? super EntityCorruptionAvatar>)new RenderCorruptionAvatar(manager);
            }
        });
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFluxFireball.class, (IRenderFactory)new IRenderFactory<EntityFluxFireball>() {
            public Render<? super EntityFluxFireball> createRenderFor(final RenderManager manager) {
                return new RenderFluxFireball(manager);
            }
        });
    }
}
