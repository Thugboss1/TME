// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api;

import jeresources.api.render.IMobRenderHook;
import jeresources.api.render.IScissorHook;
import jeresources.api.drop.LootDrop;
import net.minecraft.util.ResourceLocation;
import jeresources.api.conditionals.LightLevel;
import net.minecraft.entity.EntityLivingBase;

public interface IMobRegistry
{
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final int p3, final String[] p4, final ResourceLocation p5);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final int p3, final ResourceLocation p4);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final String[] p3, final ResourceLocation p4);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final ResourceLocation p3);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final String[] p2, final ResourceLocation p3);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final ResourceLocation p2);
    
    void register(final EntityLivingBase p0, final ResourceLocation p1);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final int p3, final String[] p4, final LootDrop... p5);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final int p3, final LootDrop... p4);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final String[] p3, final LootDrop... p4);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final int p2, final LootDrop... p3);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final String[] p2, final LootDrop... p3);
    
    void register(final EntityLivingBase p0, final LightLevel p1, final LootDrop... p2);
    
    void register(final EntityLivingBase p0, final LootDrop... p1);
    
    void registerScissorHook(final Class p0, final IScissorHook p1);
    
    void registerRenderHook(final Class<? extends EntityLivingBase> p0, final IMobRenderHook p1);
}
