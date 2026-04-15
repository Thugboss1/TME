// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexFormat;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.compatibility.TESRCompat;
import com.rwtema.extrautils2.tile.XUTile;

public abstract class XUTESRBase<T extends XUTile> extends TESRCompat<T>
{
    public void render(@Nonnull final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final IVertexBuffer vertexBuffer = CompatClientHelper.wrap(tessellator.func_178180_c());
        this.func_147499_a(TextureMap.field_110575_b);
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        this.preRender(te, destroyStage);
        vertexBuffer.begin(this.getDrawMode(te), this.getVertexFormat(te));
        this.renderTileEntityFast(te, x, y, z, partialTicks, destroyStage, vertexBuffer);
        vertexBuffer.setTranslation(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        this.postRender(te, destroyStage);
        RenderHelper.func_74519_b();
    }
    
    protected VertexFormat getVertexFormat(final T te) {
        return DefaultVertexFormats.field_176600_a;
    }
    
    protected int getDrawMode(final T te) {
        return 7;
    }
    
    public void preRender(final T te, final int destroyStage) {
    }
    
    public void postRender(final T te, final int destroyStage) {
    }
    
    public void renderTileEntityFast(final T te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final IVertexBuffer renderer) {
        final BlockPos pos = te.func_174877_v();
        renderer.setTranslation(x - pos.func_177958_n(), y - pos.func_177956_o(), z - pos.func_177952_p());
        this.render(te, x, y, z, partialTicks, destroyStage, renderer);
    }
    
    public abstract void render(final T p0, final double p1, final double p2, final double p3, final float p4, final int p5, final IVertexBuffer p6);
}
