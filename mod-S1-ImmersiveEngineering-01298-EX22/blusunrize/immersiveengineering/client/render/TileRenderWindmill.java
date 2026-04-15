// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.common.property.Properties;
import java.util.ArrayList;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWindmill;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderWindmill extends TileEntitySpecialRenderer<TileEntityWindmill>
{
    private static List<BakedQuad>[] quads;
    
    public void render(final TileEntityWindmill tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final BlockPos blockPos = tile.func_174877_v();
        if (TileRenderWindmill.quads[tile.sails] == null) {
            IBlockState state = this.func_178459_a().func_180495_p(blockPos);
            if (state.func_177230_c() != IEContent.blockWoodenDevice1) {
                return;
            }
            state = state.func_185899_b((IBlockAccess)this.func_178459_a(), blockPos);
            state = state.func_177226_a((IProperty)IEProperties.FACING_ALL, (Comparable)EnumFacing.NORTH);
            final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
            if (state instanceof IExtendedBlockState) {
                final List<String> parts = new ArrayList<String>();
                parts.add("base");
                for (int i = 1; i <= tile.sails; ++i) {
                    parts.add("sail_" + i);
                }
                state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)parts, true));
            }
            TileRenderWindmill.quads[tile.sails] = model.func_188616_a(state, (EnumFacing)null, 0L);
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        final float dir = (tile.facing == EnumFacing.SOUTH) ? 0.0f : ((tile.facing == EnumFacing.NORTH) ? 180.0f : ((tile.facing == EnumFacing.EAST) ? 90.0f : -90.0f));
        final float rot = 360.0f * (tile.rotation + ((!tile.canTurn || tile.rotation == 0.0f) ? 0.0f : partialTicks) * tile.perTick);
        GlStateManager.func_179114_b(rot, (tile.facing.func_176740_k() == EnumFacing.Axis.X) ? 1.0f : 0.0f, 0.0f, (tile.facing.func_176740_k() == EnumFacing.Axis.Z) ? 1.0f : 0.0f);
        GlStateManager.func_179114_b(dir, 0.0f, 1.0f, 0.0f);
        RenderHelper.func_74518_a();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5, -0.5, -0.5);
        ClientUtils.renderModelTESRFast(TileRenderWindmill.quads[tile.sails], worldRenderer, tile.func_145831_w(), blockPos);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
    }
    
    public static void reset() {
        for (int i = 0; i < TileRenderWindmill.quads.length; ++i) {
            TileRenderWindmill.quads[i] = null;
        }
    }
    
    static {
        TileRenderWindmill.quads = new List[9];
    }
}
