// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.isr;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.zeitheron.hammercore.client.utils.RenderBlocks;
import thaumcraft.api.aspects.AspectList;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import thaumcraft.client.lib.UtilsFX;
import com.zeitheron.thaumicadditions.client.render.tile.TESRAbstractJar;
import thaumcraft.common.config.ModConfig;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.blocks.BlockAbstractEssentiaJar;
import thaumcraft.common.blocks.essentia.BlockJarItem;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.client.render.item.IItemRender;

public class ItemRenderJar implements IItemRender
{
    public void renderItem(final ItemStack stack) {
        int amount = 0;
        int cap = 250;
        Aspect aspect = null;
        Aspect aspectFilter = null;
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("AspectFilter")) {
            aspectFilter = Aspect.getAspect(stack.func_77978_p().func_74779_i("AspectFilter"));
        }
        if (stack.func_77973_b() instanceof BlockJarItem) {
            final BlockJarItem it = (BlockJarItem)stack.func_77973_b();
            final AspectList al = it.getAspects(stack);
            if (al != null && al.size() > 0) {
                aspect = al.getAspectsSortedByAmount()[0];
                amount = al.getAmount(aspect);
            }
        }
        else if (stack.func_77973_b() instanceof BlockAbstractEssentiaJar.BlockAbstractJarItem) {
            final BlockAbstractEssentiaJar.BlockAbstractJarItem it2 = (BlockAbstractEssentiaJar.BlockAbstractJarItem)stack.func_77973_b();
            final AspectList al = it2.getAspects(stack);
            if (al != null && al.size() > 0) {
                aspect = al.getAspectsSortedByAmount()[0];
                amount = al.getAmount(aspect);
                cap = it2.field_150939_a.capacity;
            }
        }
        renderJarEssentia(amount, cap, aspect);
        if (aspectFilter != null) {
            GL11.glPushMatrix();
            GlStateManager.func_179084_k();
            GL11.glTranslatef(0.5f, 0.4f, -0.135f);
            GL11.glBlendFunc(770, 771);
            final float rot = (float)(aspectFilter.getTag().hashCode() % 4 - 2);
            GL11.glPushMatrix();
            GL11.glTranslatef(0.0f, 0.0f, 0.315f);
            if (ModConfig.CONFIG_GRAPHICS.crooked) {
                GL11.glRotatef(rot, 0.0f, 0.0f, 1.0f);
            }
            UtilsFX.renderQuadCentered(TESRAbstractJar.TEX_LABEL, 0.5f, 1.0f, 1.0f, 1.0f, -99, 771, 1.0f);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslatef(0.0f, 0.0f, 0.316f);
            if (ModConfig.CONFIG_GRAPHICS.crooked) {
                GL11.glRotatef(rot, 0.0f, 0.0f, 1.0f);
            }
            GL11.glScaled(-0.021, -0.021, -0.021);
            UtilsFX.drawTag(-8, -8, aspectFilter);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
            GlStateManager.func_179147_l();
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        }
    }
    
    public static void renderJarEssentia(final int amount, final int cap, final Aspect aspect) {
        if (amount > 0 && cap > 0 && aspect != null) {
            GL11.glPushMatrix();
            GL11.glTranslatef(0.5f, 0.01f, 0.5f);
            GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            renderLiquidInItem(amount, aspect, cap, 0.0, 0.0, 0.0);
            GL11.glPopMatrix();
        }
    }
    
    public static void renderLiquidInItem(final int amount, final Aspect aspect, final int cap, final double x, final double y, final double z) {
        if (aspect == null) {
            return;
        }
        GL11.glPushMatrix();
        GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        final RenderBlocks renderBlocks = RenderBlocks.forMod("thaumadditions");
        GL11.glDisable(2896);
        final float level = amount / (float)cap * 0.625f;
        final Tessellator t = Tessellator.func_178181_a();
        renderBlocks.setRenderBounds(0.25, 0.0625, 0.25, 0.75, 0.0625 + level, 0.75);
        t.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
        final int rgb = aspect.getColor();
        final TextureAtlasSprite icon = Minecraft.func_71410_x().func_147117_R().func_110572_b("thaumcraft:blocks/animatedglow");
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        final float r = ColorHelper.getRed(rgb);
        final float g = ColorHelper.getGreen(rgb);
        final float b = ColorHelper.getBlue(rgb);
        renderBlocks.renderFaceYNeg(-0.5, 0.0, -0.5, icon, r, g, b, 200);
        renderBlocks.renderFaceYPos(-0.5, 0.0, -0.5, icon, r, g, b, 200);
        renderBlocks.renderFaceZNeg(-0.5, 0.0, -0.5, icon, r, g, b, 200);
        renderBlocks.renderFaceZPos(-0.5, 0.0, -0.5, icon, r, g, b, 200);
        renderBlocks.renderFaceXNeg(-0.5, 0.0, -0.5, icon, r, g, b, 200);
        renderBlocks.renderFaceXPos(-0.5, 0.0, -0.5, icon, r, g, b, 200);
        t.func_78381_a();
        GL11.glEnable(2896);
        GL11.glPopMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
