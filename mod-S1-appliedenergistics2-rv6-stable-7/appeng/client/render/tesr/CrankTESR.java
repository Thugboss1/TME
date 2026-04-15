// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.tesr;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.block.state.IBlockState;
import appeng.client.render.FacingToRotation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import appeng.tile.grindstone.TileCrank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

@SideOnly(Side.CLIENT)
public class CrankTESR extends TileEntitySpecialRenderer<TileCrank>
{
    public void render(final TileCrank te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float p_render_10_) {
        final Tessellator tessellator = Tessellator.func_178181_a();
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
        final IBlockState blockState = te.func_145831_w().func_180495_p(te.func_174877_v());
        final BlockRendererDispatcher dispatcher = Minecraft.func_71410_x().func_175602_ab();
        final IBakedModel model = dispatcher.func_184389_a(blockState);
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        buffer.func_178969_c((double)(-te.func_174877_v().func_177958_n()), (double)(-te.func_174877_v().func_177956_o()), (double)(-te.func_174877_v().func_177952_p()));
        dispatcher.func_175019_b().func_178267_a((IBlockAccess)te.func_145831_w(), model, blockState, te.func_174877_v(), buffer, false);
        buffer.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
        FacingToRotation.get(te.getForward(), te.getUp()).glRotateCurrentMat();
        GlStateManager.func_179114_b(te.getVisibleRotation(), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        RenderHelper.func_74519_b();
    }
}
