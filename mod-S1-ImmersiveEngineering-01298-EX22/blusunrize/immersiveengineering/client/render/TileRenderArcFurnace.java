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
import org.lwjgl.util.vector.Vector3f;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.Tessellator;
import java.util.List;
import net.minecraftforge.client.model.obj.OBJModel;
import net.minecraftforge.common.property.Properties;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.block.properties.IProperty;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.world.IBlockAccess;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.client.Minecraft;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileRenderArcFurnace extends TileEntitySpecialRenderer<TileEntityArcFurnace>
{
    private TextureAtlasSprite hotMetal_flow;
    private TextureAtlasSprite hotMetal_still;
    
    public TileRenderArcFurnace() {
        this.hotMetal_flow = null;
        this.hotMetal_still = null;
    }
    
    public void render(final TileEntityArcFurnace te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (!te.formed || te.isDummy() || !te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            return;
        }
        List<String> renderedParts = null;
        for (int i = 0; i < 3; ++i) {
            if (!((ItemStack)te.getInventory().get(23 + i)).func_190926_b()) {
                if (renderedParts == null) {
                    renderedParts = Lists.newArrayList((Object[])new String[] { "electrode" + (i + 1) });
                }
                else {
                    renderedParts.add("electrode" + (i + 1));
                }
            }
        }
        if (renderedParts == null) {
            return;
        }
        if (te.shouldRenderAsActive()) {
            renderedParts.add("active");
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
        if (state instanceof IExtendedBlockState) {
            state = (IBlockState)((IExtendedBlockState)state).withProperty(Properties.AnimationProperty, (Object)new OBJModel.OBJState((List)renderedParts, true));
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldRenderer = tessellator.func_178180_c();
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179137_b(0.5, 0.5, 0.5);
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
        worldRenderer.func_181668_a(7, DefaultVertexFormats.field_176600_a);
        worldRenderer.func_178969_c(-0.5 - blockPos.func_177958_n(), -0.5 - blockPos.func_177956_o(), -0.5 - blockPos.func_177952_p());
        worldRenderer.func_181669_b(255, 255, 255, 255);
        blockRenderer.func_175019_b().func_178267_a((IBlockAccess)te.func_145831_w(), model, state, blockPos, worldRenderer, true);
        worldRenderer.func_178969_c(0.0, 0.0, 0.0);
        tessellator.func_78381_a();
        RenderHelper.func_74519_b();
        if (te.pouringMetal > 0) {
            if (this.hotMetal_flow == null) {
                this.hotMetal_still = ApiUtils.getRegisterSprite(ClientUtils.mc().func_147117_R(), "immersiveengineering:blocks/fluid/hot_metal_still");
                this.hotMetal_flow = ApiUtils.getRegisterSprite(ClientUtils.mc().func_147117_R(), "immersiveengineering:blocks/fluid/hot_metal_flow");
            }
            GlStateManager.func_179114_b(-te.facing.func_185119_l() + 180.0f, 0.0f, 1.0f, 0.0f);
            final int process = 40;
            final float speed = 5.0f;
            final int pour = process - te.pouringMetal;
            final Vector3f tmp = new Vector3f();
            final float h = ((pour > process - speed) ? ((process - pour) / speed * 27.0f) : ((pour > speed) ? 27.0f : (pour / speed * 27.0f))) / 16.0f;
            GlStateManager.func_179137_b(-0.5, 0.5625, 1.5);
            worldRenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            GlStateManager.func_179140_f();
            this.func_190053_a(true);
            if (pour > process - speed) {
                this.addTranslation(tmp, worldRenderer, 0.0f, -1.6875f + h, 0.0f);
            }
            if (h > 1.0f) {
                this.addTranslation(tmp, worldRenderer, 0.0f, -h, 0.0f);
                ClientUtils.renderTexturedBox(worldRenderer, 0.375, 0.0, 0.375, 0.625, 1.0, 0.625, this.hotMetal_flow, true);
                this.addTranslation(tmp, worldRenderer, 0.0f, 1.0f, 0.0f);
                ClientUtils.renderTexturedBox(worldRenderer, 0.375, 0.0, 0.375, 0.625, h - 1.0f, 0.625, this.hotMetal_flow, true);
                this.addTranslation(tmp, worldRenderer, 0.0f, -1.0f, 0.0f);
                this.addTranslation(tmp, worldRenderer, 0.0f, h, 0.0f);
            }
            else {
                this.addTranslation(tmp, worldRenderer, 0.0f, -h, 0.0f);
                ClientUtils.renderTexturedBox(worldRenderer, 0.375, 0.0, 0.375, 0.625, h, 0.625, this.hotMetal_flow, true);
                this.addTranslation(tmp, worldRenderer, 0.0f, h, 0.0f);
            }
            if (pour > process - speed) {
                this.addTranslation(tmp, worldRenderer, 0.0f, 1.6875f - h, 0.0f);
            }
            if (pour > speed) {
                final float h2 = (pour > process - speed) ? 0.625f : (pour / (process - speed) * 0.625f);
                this.addTranslation(tmp, worldRenderer, 0.0f, -1.6875f, 0.0f);
                ClientUtils.renderTexturedBox(worldRenderer, 0.125, 0.0, 0.125, 0.875, h2, 0.875, this.hotMetal_still, false);
                this.addTranslation(tmp, worldRenderer, 0.0f, 1.6875f, 0.0f);
            }
            worldRenderer.func_178969_c(0.0, 0.0, 0.0);
            tessellator.func_78381_a();
            this.func_190053_a(false);
            GlStateManager.func_179145_e();
        }
        GlStateManager.func_179121_F();
    }
    
    private void addTranslation(final Vector3f tmp, final BufferBuilder bb, final float x, final float y, final float z) {
        tmp.translate(x, y, z);
        bb.func_178969_c((double)tmp.x, (double)tmp.y, (double)tmp.z);
    }
}
