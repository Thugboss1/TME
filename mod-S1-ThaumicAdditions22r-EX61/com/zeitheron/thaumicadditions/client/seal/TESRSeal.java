// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.seal;

import net.minecraft.tileentity.TileEntity;
import java.lang.reflect.Method;
import thaumcraft.api.aspects.Aspect;
import java.lang.reflect.Modifier;
import com.zeitheron.thaumicadditions.items.ItemSealSymbol;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.block.properties.IProperty;
import com.zeitheron.hammercore.utils.EnumRotation;
import net.minecraft.util.EnumFacing;
import org.lwjgl.opengl.GL11;
import com.zeitheron.thaumicadditions.init.BlocksTAR;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.annotations.AtTESR;
import com.zeitheron.thaumicadditions.tiles.TileSeal;
import com.zeitheron.hammercore.client.render.tesr.TESR;

@AtTESR(TileSeal.class)
public class TESRSeal extends TESR<TileSeal>
{
    public void renderTileEntityAt(final TileSeal te, final double x, final double y, final double z, final float partialTicks, final ResourceLocation destroyStage, final float alpha) {
        if (te.getLocation().getBlock() != BlocksTAR.SEAL) {
            return;
        }
        GL11.glPushMatrix();
        this.translateFromOrientation(x, y, z, (EnumFacing)te.getLocation().getState().func_177229_b((IProperty)EnumRotation.EFACING));
        GL11.glRotated(90.0, 1.0, 0.0, 0.0);
        GL11.glTranslated(0.0, -0.125, 0.0);
        this.mc.func_175599_af().func_181564_a(te.stack.get(), ItemCameraTransforms.TransformType.GROUND);
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_DST_ALPHA);
        for (int i = 0; i < 3; ++i) {
            final Aspect ss = te.getSymbol(i);
            if (ss != null) {
                ItemSealSymbol.renderSymbol(ss, te, 0.0, 0.0, 0.0, partialTicks, i);
            }
        }
        Label_0315: {
            if (te.combination != null) {
                Method render = null;
                try {
                    final String patz = te.combination.getRender(te, 0);
                    final int j = patz.lastIndexOf(".");
                    final String claz = patz.substring(0, j);
                    final String meth = patz.substring(j + 1, patz.length());
                    render = Class.forName(claz).getMethod(meth, TileSeal.class, Double.TYPE, Double.TYPE, Double.TYPE, Float.TYPE);
                    render.setAccessible(true);
                    if (!Modifier.isStatic(render.getModifiers())) {
                        break Label_0315;
                    }
                }
                catch (final Throwable t) {}
                try {
                    render.invoke(null, te, x, y, z, partialTicks);
                }
                catch (final Throwable t2) {}
            }
        }
        GL11.glPopMatrix();
    }
    
    public void translateFromOrientation(final double x, final double y, final double z, final EnumFacing facing) {
        final int orientation = facing.ordinal();
        if (orientation == 0) {
            GL11.glTranslated(x + 0.5, y + 1.0, z + 0.5);
            GL11.glRotated(180.0, 1.0, 0.0, 0.0);
        }
        else if (orientation == 1) {
            GL11.glTranslated(x + 0.5, y, z + 0.5);
        }
        else if (orientation == 2) {
            GL11.glTranslated(x + 0.5, y + 0.5, z + 1.0);
            GL11.glRotatef(-90.0f, 1.0f, 0.0f, 0.0f);
        }
        else if (orientation == 3) {
            GL11.glTranslated(x + 0.5, y + 0.5, z);
            GL11.glRotatef(90.0f, 1.0f, 0.0f, 0.0f);
        }
        else if (orientation == 4) {
            GL11.glTranslated(x + 1.0, y + 0.5, z + 0.5);
            GL11.glRotatef(90.0f, 0.0f, 0.0f, 1.0f);
        }
        else if (orientation == 5) {
            GL11.glTranslated(x, y + 0.5, z + 0.5);
            GL11.glRotatef(-90.0f, 0.0f, 0.0f, 1.0f);
        }
    }
}
