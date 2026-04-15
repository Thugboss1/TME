// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.render.tile;

import net.minecraft.tileentity.TileEntity;
import com.zeitheron.thaumicadditions.client.isr.ItemRenderJar;
import thaumcraft.client.lib.UtilsFX;
import thaumcraft.common.config.ModConfig;
import thaumcraft.api.ThaumcraftApiHelper;
import net.minecraft.util.EnumFacing;
import org.lwjgl.opengl.GL11;
import net.minecraft.util.ResourceLocation;
import thaumcraft.client.renderers.models.block.ModelJar;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.thaumicadditions.tiles.TileAbstractJarFillable;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileAbstractJarFillable.class)
public class TESRAbstractJar extends TESR<TileAbstractJarFillable>
{
    private ModelJar model;
    public static final ResourceLocation TEX_LABEL;
    private static final ResourceLocation TEX_BRINE;
    
    public TESRAbstractJar() {
        this.model = new ModelJar();
    }
    
    public void renderTileEntityAt(final TileAbstractJarFillable tile, final double x, final double y, final double z, final float f, final ResourceLocation destroyStage, final float alpha) {
        GL11.glPushMatrix();
        GL11.glDisable(2884);
        GL11.glTranslatef((float)x + 0.5f, (float)y + 0.01f, (float)z + 0.5f);
        GL11.glRotatef(180.0f, 1.0f, 0.0f, 0.0f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glDisable(2896);
        if (tile.blocked) {
            GL11.glPushMatrix();
            this.func_147499_a(TESRAbstractJar.TEX_BRINE);
            GL11.glScaled(1.001, 1.001, 1.001);
            this.model.renderLidBrace();
            GL11.glPopMatrix();
        }
        if (ThaumcraftApiHelper.getConnectableTile(tile.func_145831_w(), tile.func_174877_v(), EnumFacing.UP) != null) {
            GL11.glPushMatrix();
            this.func_147499_a(TESRAbstractJar.TEX_BRINE);
            GL11.glScaled(0.9, 1.0, 0.9);
            this.model.renderLidExtension();
            GL11.glPopMatrix();
        }
        if (tile.aspectFilter != null) {
            GL11.glPushMatrix();
            GL11.glBlendFunc(770, 771);
            switch (tile.facing) {
                case 3: {
                    GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 5: {
                    GL11.glRotatef(90.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
                case 4: {
                    GL11.glRotatef(270.0f, 0.0f, 1.0f, 0.0f);
                    break;
                }
            }
            final float rot = (float)((tile.aspectFilter.getTag().hashCode() + tile.func_174877_v().func_177958_n() + tile.facing) % 4 - 2);
            GL11.glPushMatrix();
            GL11.glTranslatef(0.0f, -0.4f, 0.315f);
            if (ModConfig.CONFIG_GRAPHICS.crooked) {
                GL11.glRotatef(rot, 0.0f, 0.0f, 1.0f);
            }
            UtilsFX.renderQuadCentered(TESRAbstractJar.TEX_LABEL, 0.5f, 1.0f, 1.0f, 1.0f, -99, 771, 1.0f);
            GL11.glPopMatrix();
            GL11.glPushMatrix();
            GL11.glTranslatef(0.0f, -0.4f, 0.316f);
            if (ModConfig.CONFIG_GRAPHICS.crooked) {
                GL11.glRotatef(rot, 0.0f, 0.0f, 1.0f);
            }
            GL11.glScaled(0.021, 0.021, 0.021);
            GL11.glRotatef(180.0f, 0.0f, 1.0f, 0.0f);
            if (tile.aspectFilter != null) {
                UtilsFX.drawTag(-8, -8, tile.aspectFilter);
            }
            GL11.glPopMatrix();
            GL11.glPopMatrix();
        }
        if (tile.amount > 0) {
            ItemRenderJar.renderLiquidInItem(tile.amount, tile.aspect, tile.getCapacity(), x, y, z);
        }
        GL11.glEnable(2896);
        GL11.glEnable(2884);
        GL11.glPopMatrix();
    }
    
    static {
        TEX_LABEL = new ResourceLocation("thaumcraft", "textures/models/label.png");
        TEX_BRINE = new ResourceLocation("thaumcraft", "textures/models/jarbrine.png");
    }
}
