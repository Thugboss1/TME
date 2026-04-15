// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity;

import java.lang.reflect.Constructor;
import com.google.common.base.Throwables;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import net.minecraft.client.renderer.entity.Render;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraft.entity.Entity;

public class RenderFactory<T extends Entity> implements IRenderFactory<T>
{
    Class<Render<? super T>> clazz;
    
    public RenderFactory(final Class clazz) {
        this.clazz = clazz;
    }
    
    public static void registerRenderer(final Class<EntityBoomerang> entityClass, final Class<RenderEntityBoomerang> renderEntityClass) {
        RenderingRegistry.registerEntityRenderingHandler((Class)entityClass, (IRenderFactory)new RenderFactory(renderEntityClass));
    }
    
    public Render<? super T> createRenderFor(final RenderManager manager) {
        try {
            final Constructor<? extends Render<? super T>> constructor = this.clazz.getConstructor(RenderManager.class);
            return (Render<? super T>)constructor.newInstance(manager);
        }
        catch (final Throwable e) {
            throw Throwables.propagate(e);
        }
    }
}
