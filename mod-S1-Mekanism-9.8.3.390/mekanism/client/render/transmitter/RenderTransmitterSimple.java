// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.transmitter;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import mekanism.common.tile.transmitter.TileEntityTransmitter;

public abstract class RenderTransmitterSimple<T extends TileEntityTransmitter> extends RenderTransmitterBase<T>
{
    protected abstract void renderSide(final BufferBuilder p0, final EnumFacing p1, final T p2);
    
    protected void render(final T transmitter, final double x, final double y, final double z, final int glow) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179089_o();
        GlStateManager.func_179147_l();
        GlStateManager.func_179140_f();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        GlStateManager.func_179109_b((float)x + 0.5f, (float)y + 0.5f, (float)z + 0.5f);
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            this.renderSide(worldRenderer, side, transmitter);
        }
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow(glow);
        tessellator.func_78381_a();
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179145_e();
        GlStateManager.func_179084_k();
        GlStateManager.func_179129_p();
        GlStateManager.func_179121_F();
    }
}
