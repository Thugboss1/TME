// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.ArrayList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.Map;
import blusunrize.immersiveengineering.client.models.IESmartObjModel;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import java.util.List;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import com.google.common.collect.Lists;
import net.minecraftforge.common.property.IExtendedBlockState;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.block.model.IBakedModel;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBucketWheel;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderBucketWheel extends TileEntitySpecialRenderer<TileEntityBucketWheel>
{
    private static IBakedModel model;
    
    public void render(final TileEntityBucketWheel tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!tile.formed || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false) || tile.isDummy()) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
        if (state.func_177230_c() != IEContent.blockMetalMultiblock) {
            return;
        }
        if (TileRenderBucketWheel.model == null) {
            state = state.func_177226_a((IProperty)IEProperties.DYNAMICRENDER, (Comparable)true);
            state = state.func_177226_a((IProperty)IEProperties.FACING_HORIZONTAL, (Comparable)EnumFacing.NORTH);
            TileRenderBucketWheel.model = blockRenderer.func_184389_a(state);
        }
        OBJModel.OBJState objState = null;
        final HashMap<String, String> texMap = new HashMap<String, String>();
        if (state instanceof IExtendedBlockState) {
            final ArrayList<String> list = Lists.newArrayList((Object[])new String[] { "bucketWheel" });
            synchronized (tile.digStacks) {
                for (int i = 0; i < tile.digStacks.size(); ++i) {
                    if (!((ItemStack)tile.digStacks.get(i)).func_190926_b()) {
                        list.add("dig" + i);
                        final Block b = Block.func_149634_a(((ItemStack)tile.digStacks.get(i)).func_77973_b());
                        final IBlockState digState = (b != Blocks.field_150350_a) ? b.func_176203_a(((ItemStack)tile.digStacks.get(i)).func_77960_j()) : Blocks.field_150347_e.func_176223_P();
                        final IBakedModel digModel = Minecraft.func_71410_x().func_175602_ab().func_175023_a().func_178125_b(digState);
                        if (digModel != null && digModel.func_177554_e() != null) {
                            texMap.put("dig" + i, digModel.func_177554_e().func_94215_i());
                        }
                    }
                }
            }
            objState = new OBJModel.OBJState((List)list, true);
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        final EnumFacing facing = tile.facing;
        if (tile.mirrored) {
            GlStateManager.func_179152_a((facing.func_176740_k() == EnumFacing.Axis.X) ? -1.0f : 1.0f, 1.0f, (facing.func_176740_k() == EnumFacing.Axis.Z) ? -1.0f : 1.0f);
            GlStateManager.func_179129_p();
        }
        final float dir = (tile.facing == EnumFacing.SOUTH) ? 90.0f : ((tile.facing == EnumFacing.NORTH) ? -90.0f : ((tile.facing == EnumFacing.EAST) ? 180.0f : 0.0f));
        GlStateManager.func_179114_b(dir, 0.0f, 1.0f, 0.0f);
        final float rot = tile.rotation + (float)(tile.active ? (Config.IEConfig.Machines.excavator_speed * partialTicks) : 0.0);
        GlStateManager.func_179114_b(rot, 1.0f, 0.0f, 0.0f);
        RenderHelper.func_74518_a();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5, -0.5, -0.5);
        List<BakedQuad> quads;
        if (TileRenderBucketWheel.model instanceof IESmartObjModel) {
            quads = ((IESmartObjModel)TileRenderBucketWheel.model).getQuads(state, null, 0L, objState, texMap, true);
        }
        else {
            quads = TileRenderBucketWheel.model.func_188616_a(state, (EnumFacing)null, 0L);
        }
        ClientUtils.renderModelTESRFast(quads, worldRenderer, tile.func_145831_w(), tile.func_174877_v());
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        GlStateManager.func_179121_F();
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179089_o();
        if (tile.mirrored) {
            GlStateManager.func_179089_o();
        }
    }
    
    static {
        TileRenderBucketWheel.model = null;
    }
}
