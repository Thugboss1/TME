// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.client.model.obj.OBJModel;
import java.util.Arrays;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.HashMap;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBelljar;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderBelljar extends TileEntitySpecialRenderer<TileEntityBelljar>
{
    private static HashMap<EnumFacing, List<BakedQuad>> quads;
    private static HashMap<IBlockState, List<BakedQuad>> plantQuads;
    
    public void render(final TileEntityBelljar tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (tile.dummy != 0 || !tile.func_145831_w().func_175668_a(tile.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final BlockPos blockPos = tile.func_174877_v();
        if (!TileRenderBelljar.quads.containsKey(tile.getFacing())) {
            IBlockState state = this.func_178459_a().func_180495_p(blockPos);
            if (state.func_177230_c() != IEContent.blockMetalDevice1) {
                return;
            }
            state = state.func_185899_b((IBlockAccess)this.func_178459_a(), blockPos);
            final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
            if (state instanceof IExtendedBlockState) {
                state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)Arrays.asList("glass"), true));
            }
            TileRenderBelljar.quads.put(tile.getFacing(), model.func_188616_a(state, (EnumFacing)null, 0L));
        }
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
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
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        final BufferBuilder worldRenderer = Tessellator.func_178181_a().func_178180_c();
        GlStateManager.func_179089_o();
        final BelljarHandler.IPlantHandler plantHandler = tile.getCurrentPlantHandler();
        if (plantHandler != null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(0.0, 1.0625, 0.0);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final NonNullList<ItemStack> inventory = tile.getInventory();
            final float scale = plantHandler.getRenderSize((ItemStack)inventory.get(1), (ItemStack)inventory.get(0), tile.renderGrowth, tile);
            GlStateManager.func_179109_b((1.0f - scale) / 2.0f, 0.0f, (1.0f - scale) / 2.0f);
            GlStateManager.func_179152_a(scale, scale, scale);
            if (!plantHandler.overrideRender((ItemStack)inventory.get(1), (ItemStack)inventory.get(0), tile.renderGrowth, tile, blockRenderer)) {
                final IBlockState[] states = plantHandler.getRenderedPlant((ItemStack)inventory.get(1), (ItemStack)inventory.get(0), tile.renderGrowth, tile);
                if (states == null || states.length < 1) {
                    return;
                }
                for (final IBlockState s : states) {
                    List<BakedQuad> plantQuadList = TileRenderBelljar.plantQuads.get(s);
                    if (plantQuadList == null) {
                        final IBakedModel plantModel = blockRenderer.func_184389_a(s);
                        plantQuadList = new ArrayList<BakedQuad>(plantModel.func_188616_a(s, (EnumFacing)null, 0L));
                        for (final EnumFacing f : EnumFacing.values()) {
                            plantQuadList.addAll(plantModel.func_188616_a(s, f, 0L));
                        }
                        TileRenderBelljar.plantQuads.put(s, plantQuadList);
                    }
                    if (plantQuadList != null) {
                        GlStateManager.func_179094_E();
                        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
                        ClientUtils.renderModelTESRFancy(plantQuadList, worldRenderer, tile.func_145831_w(), blockPos, false);
                        Tessellator.func_178181_a().func_78381_a();
                        GlStateManager.func_179121_F();
                        GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
                    }
                }
            }
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179132_a(false);
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        ClientUtils.renderModelTESRFast(TileRenderBelljar.quads.get(tile.getFacing()), worldRenderer, tile.func_145831_w(), blockPos);
        Tessellator.func_178181_a().func_78381_a();
        RenderHelper.func_74519_b();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
        RenderHelper.func_74519_b();
    }
    
    public static void reset() {
        TileRenderBelljar.quads.clear();
        TileRenderBelljar.plantQuads.clear();
    }
    
    static {
        TileRenderBelljar.quads = new HashMap<EnumFacing, List<BakedQuad>>();
        TileRenderBelljar.plantQuads = new HashMap<IBlockState, List<BakedQuad>>();
    }
}
