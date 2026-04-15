// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import thaumcraft.api.aspects.Aspect;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import com.zeitheron.hammercore.client.utils.RenderBlocks;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.client.models.ModelAspectCombiner;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.tiles.TileAspectCombiner;
import com.zeitheron.hammercore.client.render.tesr.TESR;

public class TESRAspectCombiner extends TESR<TileAspectCombiner>
{
    public ResourceLocation texture;
    public ModelAspectCombiner model;
    
    public TESRAspectCombiner() {
        this.texture = new ResourceLocation("thaumadditions", "textures/models/aspect_combiner.png");
        this.model = new ModelAspectCombiner();
    }
    
    public void renderTileEntityAt(final TileAspectCombiner te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        for (int i = 0; i < ((destroyStage != null) ? 2 : 1); ++i) {
            GL11.glPushMatrix();
            GL11.glTranslated(x + 0.5, y + 1.5, z + 0.5);
            if (te.front != null && te.front.func_176740_k() == EnumFacing.Axis.X) {
                GL11.glRotated(90.0, 0.0, 1.0, 0.0);
            }
            GL11.glRotated(180.0, 1.0, 0.0, 0.0);
            this.func_147499_a((i == 1) ? destroyStage : this.texture);
            this.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            GL11.glPushMatrix();
            GL11.glRotatef(te.prevRotation + (te.rotation - te.prevRotation) * partialTicks, 0.0f, 1.0f, 0.0f);
            this.model.shape2.func_78785_a(0.0625f);
            GL11.glRotatef(45.0f, 0.0f, 1.0f, 0.0f);
            this.model.shape2.func_78785_a(0.0625f);
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
        final float vis = (te.prevVis + (te.vis - te.prevVis) * partialTicks) / 3.0f;
        final Aspect aa = te.inA;
        final Aspect ab = te.inB;
        Integer rgb = (aa != null || ab != null) ? Integer.valueOf((aa != null) ? aa.getColor() : ((ab != null) ? ab.getColor() : 0)) : null;
        if (te.output != null) {
            rgb = te.output.getColor();
        }
        else if (aa != null && ab != null) {
            final int rgb2 = aa.getColor();
            final int rgb3 = ab.getColor();
            float r1 = ColorHelper.getRed(rgb2);
            float g1 = ColorHelper.getGreen(rgb2);
            float b1 = ColorHelper.getBlue(rgb2);
            float r2 = ColorHelper.getRed(rgb3);
            float g2 = ColorHelper.getGreen(rgb3);
            float b2 = ColorHelper.getBlue(rgb3);
            rgb = ColorHelper.packRGB((r1 + r2) / 2.0f, (g1 + g2) / 2.0f, (b1 + b2) / 2.0f);
            final Aspect out = TileAspectCombiner.getOutput(aa, ab);
            if (out != null) {
                final int rgb4 = out.getColor();
                final float interp = Math.min(te.craftingTime / (float)(te.getMaxCraftTime() - 20), 1.0f);
                r1 = ColorHelper.getRed((int)rgb) * (1.0f - interp);
                g1 = ColorHelper.getGreen((int)rgb) * (1.0f - interp);
                b1 = ColorHelper.getBlue((int)rgb) * (1.0f - interp);
                r2 = ColorHelper.getRed(rgb4) * interp;
                g2 = ColorHelper.getGreen(rgb4) * interp;
                b2 = ColorHelper.getBlue(rgb4) * interp;
                rgb = ColorHelper.packARGB(1.0f, (r1 + r2) / 2.0f, (g1 + g2) / 2.0f, (b1 + b2) / 2.0f);
            }
        }
        if (rgb == null || vis <= 0.0f) {
            return;
        }
        GL11.glPushMatrix();
        GL11.glTranslated(x + 0.815625, y + 0.315625 + 5.8 * vis / 16.0, z + 0.184375);
        GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        final RenderBlocks renderBlocks = RenderBlocks.forMod("thaumadditions");
        GL11.glDisable(2896);
        final Tessellator t = Tessellator.func_178181_a();
        renderBlocks.setRenderBounds(0.0, 0.0, 0.0, 0.3625, 5.8 * vis / 16.0, 0.3625);
        t.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
        final TextureAtlasSprite icon = Minecraft.func_71410_x().func_147117_R().func_110572_b("thaumcraft:blocks/animatedglow");
        Minecraft.func_71410_x().func_110434_K().func_110577_a(TextureMap.field_110575_b);
        final float r3 = ColorHelper.getRed((int)rgb);
        final float g3 = ColorHelper.getGreen((int)rgb);
        final float b3 = ColorHelper.getBlue((int)rgb);
        renderBlocks.renderFaceYNeg(-0.5, 0.0, -0.5, icon, r3, g3, b3, 200);
        renderBlocks.renderFaceYPos(-0.5, 0.0, -0.5, icon, r3, g3, b3, 200);
        renderBlocks.renderFaceZNeg(-0.5, 0.0, -0.5, icon, r3, g3, b3, 200);
        renderBlocks.renderFaceZPos(-0.5, 0.0, -0.5, icon, r3, g3, b3, 200);
        renderBlocks.renderFaceXNeg(-0.5, 0.0, -0.5, icon, r3, g3, b3, 200);
        renderBlocks.renderFaceXPos(-0.5, 0.0, -0.5, icon, r3, g3, b3, 200);
        t.func_78381_a();
        GL11.glEnable(2896);
        GL11.glPopMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void renderItem(final ItemStack item) {
        GL11.glPushMatrix();
        GL11.glTranslated(0.5, 1.5, 0.5);
        GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        this.func_147499_a(this.texture);
        this.model.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
        this.model.shape2.func_78785_a(0.0625f);
        GL11.glRotatef(45.0f, 0.0f, 1.0f, 0.0f);
        this.model.shape2.func_78785_a(0.0625f);
        GL11.glPopMatrix();
    }
}
