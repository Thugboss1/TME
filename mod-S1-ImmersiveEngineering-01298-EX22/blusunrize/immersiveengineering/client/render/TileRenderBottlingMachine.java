// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraftforge.client.model.obj.OBJModel;
import java.util.Arrays;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.opengl.GL11;
import blusunrize.immersiveengineering.client.ClientProxy;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.RenderHelper;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBottlingMachine;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderBottlingMachine extends TileEntitySpecialRenderer<TileEntityBottlingMachine>
{
    public void render(final TileEntityBottlingMachine te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!te.formed || te.isDummy() || !te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            return;
        }
        final BlockRendererDispatcher blockRenderer = Minecraft.func_71410_x().func_175602_ab();
        final BlockPos blockPos = te.func_174877_v();
        IBlockState state = this.func_178459_a().func_180495_p(blockPos);
        if (state.func_177230_c() != IEContent.blockMetalMultiblock) {
            return;
        }
        state = state.func_177230_c().func_176221_a(state, (IBlockAccess)this.func_178459_a(), blockPos);
        state = state.func_177226_a((IProperty)IEProperties.DYNAMICRENDER, (Comparable)true);
        final IBakedModel model = blockRenderer.func_175023_a().func_178125_b(state);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        if (te.mirrored) {
            GlStateManager.func_179152_a((te.facing.func_82601_c() == 0) ? -1.0f : 1.0f, 1.0f, (te.facing.func_82599_e() == 0) ? -1.0f : 1.0f);
        }
        final float[][] itemDisplays = new float[te.bottlingProcessQueue.size()][];
        float lift = 0.0f;
        for (int i = 0; i < itemDisplays.length; ++i) {
            final TileEntityBottlingMachine.BottlingProcess process = te.bottlingProcessQueue.get(i);
            if (process != null) {
                if (process.processTick != process.maxProcessTick) {
                    final float processTimer = process.processTick / (float)process.maxProcessTick * 120.0f;
                    float itemX = -1.5f;
                    float itemY = -0.15625f;
                    final float itemZ = 1.0f;
                    float itemFill = 0.0f;
                    if (processTimer <= 35.0f) {
                        itemX += (float)(processTimer / 35.0f * 1.5);
                    }
                    else if (processTimer <= 85.0f) {
                        itemX = 0.0f;
                        if (processTimer <= 55.0f) {
                            lift = (processTimer - 35.0f) / 20.0f * 0.125f;
                        }
                        else if (processTimer <= 65.0f) {
                            lift = 0.125f;
                            itemFill = (processTimer - 55.0f) / 10.0f;
                        }
                        else {
                            lift = (85.0f - processTimer) / 20.0f * 0.125f;
                            itemFill = 1.0f;
                        }
                        itemY += lift;
                        lift += 0.0625;
                    }
                    else {
                        itemX = (processTimer - 85.0f) / 35.0f * 1.5f;
                        itemFill = 1.0f;
                    }
                    itemDisplays[i] = new float[] { processTimer, itemX, itemY, itemZ, itemFill };
                }
            }
        }
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, lift, 0.0f);
        renderModelPart(blockRenderer, tessellator, worldRenderer, te.func_145831_w(), state, model, blockPos, "lift");
        GlStateManager.func_179109_b(0.0f, -lift, 0.0f);
        RenderHelper.func_74519_b();
        GlStateManager.func_179121_F();
        switch (te.facing) {
            case SOUTH: {
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case WEST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
            case EAST: {
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
                break;
            }
        }
        float scale = 0.0625f;
        final FluidStack fs = te.tanks[0].getFluid();
        if (fs != null) {
            GlStateManager.func_179094_E();
            final float level = fs.amount / (float)te.tanks[0].getCapacity();
            GlStateManager.func_179137_b(-0.21875, 0.376, 1.21875);
            GlStateManager.func_179152_a(scale, scale, scale);
            final float h = level * 9.0f;
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 7.0f, h);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 7.0f, h);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(-7.0f, 0.0f, 7.0f);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 7.0f, h);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 7.0f, h);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 7.0f, 7.0f);
            GlStateManager.func_179109_b(0.0f, 0.0f, -h);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 7.0f, 7.0f);
            GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
            GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
            GlStateManager.func_179121_F();
        }
        for (int j = 0; j < itemDisplays.length; ++j) {
            if (itemDisplays[j] != null) {
                final TileEntityBottlingMachine.BottlingProcess process2 = te.bottlingProcessQueue.get(j);
                if (process2 != null) {
                    final ItemStack display = (ItemStack)((itemDisplays[j][4] == 0.0f || ((ItemStack)process2.items.get(1)).func_190926_b()) ? process2.items.get(0) : ((ItemStack)process2.items.get(1)));
                    scale = 0.4375f;
                    GlStateManager.func_179109_b(itemDisplays[j][1], itemDisplays[j][2], itemDisplays[j][3]);
                    GlStateManager.func_179152_a(scale, scale, scale);
                    if (itemDisplays[j][4] == 0.0f) {
                        ClientUtils.mc().func_175599_af().func_181564_a((ItemStack)process2.items.get(0), ItemCameraTransforms.TransformType.FIXED);
                    }
                    else if (itemDisplays[j][4] == 1.0f || !ClientProxy.stencilBufferEnabled) {
                        ClientUtils.mc().func_175599_af().func_181564_a(display, ItemCameraTransforms.TransformType.FIXED);
                    }
                    else {
                        final float h2 = -0.5f;
                        final float h3 = h2 + itemDisplays[j][4];
                        final BufferBuilder worldrenderer = tessellator.func_178180_c();
                        GL11.glEnable(2960);
                        GlStateManager.func_179135_a(false, false, false, false);
                        GlStateManager.func_179132_a(false);
                        GL11.glStencilFunc(512, 1, 255);
                        GL11.glStencilOp(7681, 7680, 7680);
                        GL11.glStencilMask(255);
                        GlStateManager.func_179086_m(1024);
                        GlStateManager.func_179114_b(90.0f - ClientUtils.mc().func_175598_ae().field_78735_i, 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179090_x();
                        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                        ClientUtils.renderBox(worldrenderer, -0.5, h2, -0.5, 0.5, h3, 0.5);
                        tessellator.func_78381_a();
                        GlStateManager.func_179098_w();
                        GlStateManager.func_179114_b(-(90.0f - ClientUtils.mc().func_175598_ae().field_78735_i), 0.0f, 1.0f, 0.0f);
                        GlStateManager.func_179135_a(true, true, true, true);
                        GlStateManager.func_179132_a(true);
                        GL11.glStencilMask(0);
                        GL11.glStencilFunc(514, 0, 255);
                        ClientUtils.mc().func_175599_af().func_181564_a((ItemStack)process2.items.get(0), ItemCameraTransforms.TransformType.FIXED);
                        GL11.glStencilFunc(514, 1, 255);
                        ClientUtils.mc().func_175599_af().func_181564_a(display, ItemCameraTransforms.TransformType.FIXED);
                        GL11.glDisable(2960);
                    }
                    GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
                    GlStateManager.func_179109_b(-itemDisplays[j][1], -itemDisplays[j][2], -itemDisplays[j][3]);
                }
            }
        }
        GlStateManager.func_179121_F();
    }
    
    public static void renderModelPart(final BlockRendererDispatcher blockRenderer, final Tessellator tessellator, final BufferBuilder worldRenderer, final World world, IBlockState state, final IBakedModel model, final BlockPos pos, final String... parts) {
        if (state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)Arrays.asList(parts), true));
        }
        RenderHelper.func_74518_a();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179129_p();
        GlStateManager.func_179131_c(1.0f, 0.0f, 0.0f, 1.0f);
        if (Minecraft.func_71379_u()) {
            GlStateManager.func_179103_j(7425);
        }
        else {
            GlStateManager.func_179103_j(7424);
        }
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - pos.func_177958_n(), -0.5 - pos.func_177956_o(), -0.5 - pos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)world, model, state, pos, worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
    }
}
