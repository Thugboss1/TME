// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class OverlayTesr extends TileEntitySpecialRenderer<TileEntityBlock>
{
    public void render(final TileEntityBlock te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final IBlockState state = te.getBlockType().func_176223_P();
        GL11.glPushAttrib(64);
        GL11.glPushMatrix();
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
        this.func_147499_a(TextureMap.field_110575_b);
        final float zScale = 1.001f;
        GlStateManager.func_179109_b((float)(x + 0.5), (float)(y + 0.5), (float)(z + 0.5));
        GlStateManager.func_179152_a(zScale, zScale, zScale);
        GlStateManager.func_179109_b((float)(-(x + 0.5)), (float)(-(y + 0.5)), (float)(-(z + 0.5)));
        final BlockRendererDispatcher renderer = Minecraft.func_71410_x().func_175602_ab();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder wr = tessellator.func_178180_c();
        wr.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        wr.func_178969_c(x - te.func_174877_v().func_177958_n(), y - te.func_174877_v().func_177956_o(), z - te.func_174877_v().func_177952_p());
        renderer.func_175019_b().func_178267_a((IBlockAccess)te.func_145831_w(), renderer.func_184389_a(state), state, te.func_174877_v(), wr, true);
        wr.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GL11.glPopMatrix();
        GL11.glPopAttrib();
    }
}
