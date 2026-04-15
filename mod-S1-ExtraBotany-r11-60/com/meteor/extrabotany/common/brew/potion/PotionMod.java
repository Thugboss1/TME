// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.ResourceLocation;
import net.minecraft.potion.Potion;

public class PotionMod extends Potion
{
    private static final ResourceLocation resource;
    private final int iconIndex;
    
    public PotionMod(final String name, final boolean badEffect, final int color, final int iconIndex) {
        super(badEffect, color);
        this.setRegistryName(new ResourceLocation("extrabotany", name));
        this.func_76390_b("extrabotany.potion." + name);
        this.iconIndex = iconIndex;
    }
    
    public boolean hasEffect(final EntityLivingBase entity) {
        return this.hasEffect(entity, this);
    }
    
    public boolean hasEffect(final EntityLivingBase entity, final Potion potion) {
        return entity.func_70660_b(potion) != null;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        this.render(x + 6, y + 7, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc, final float alpha) {
        this.render(x + 3, y + 3, alpha);
    }
    
    @SideOnly(Side.CLIENT)
    private void render(final int x, final int y, final float alpha) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(PotionMod.resource);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buf = tessellator.func_178180_c();
        buf.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, alpha);
        final int textureX = this.iconIndex % 8 * 18;
        final int textureY = 198 + this.iconIndex / 8 * 18;
        buf.func_181662_b((double)x, (double)(y + 18), 0.0).func_187315_a(textureX * 0.00390625, (textureY + 18) * 0.00390625).func_181675_d();
        buf.func_181662_b((double)(x + 18), (double)(y + 18), 0.0).func_187315_a((textureX + 18) * 0.00390625, (textureY + 18) * 0.00390625).func_181675_d();
        buf.func_181662_b((double)(x + 18), (double)y, 0.0).func_187315_a((textureX + 18) * 0.00390625, textureY * 0.00390625).func_181675_d();
        buf.func_181662_b((double)x, (double)y, 0.0).func_187315_a(textureX * 0.00390625, textureY * 0.00390625).func_181675_d();
        tessellator.func_78381_a();
    }
    
    static {
        resource = new ResourceLocation("extrabotany:textures/gui/potions.png");
    }
}
