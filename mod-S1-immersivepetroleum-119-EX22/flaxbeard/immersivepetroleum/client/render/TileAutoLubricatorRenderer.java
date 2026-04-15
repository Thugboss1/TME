// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.render;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.EnumFacing;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraftforge.client.MinecraftForgeClient;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.client.ClientUtils;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import flaxbeard.immersivepetroleum.client.model.ModelLubricantPipes;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityAutoLubricator;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TileAutoLubricatorRenderer extends TileEntitySpecialRenderer<TileEntityAutoLubricator>
{
    private static ModelLubricantPipes.Base base;
    
    public boolean isGlobalRenderer(final TileEntityAutoLubricator te) {
        return true;
    }
    
    public void render(final TileEntityAutoLubricator te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        if (te == null) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            GlStateManager.func_179147_l();
            GlStateManager.func_179141_d();
            GL11.glScalef(0.65f, 0.65f, 0.65f);
            GL11.glTranslatef(0.25f, -0.1f, 0.25f);
            ClientUtils.bindTexture("immersivepetroleum:textures/models/lubricator.png");
            TileAutoLubricatorRenderer.base.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179141_d();
            TileAutoLubricatorRenderer.base.renderTank(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            GlStateManager.func_179121_F();
            return;
        }
        if (te.isDummy() || !te.func_145831_w().func_175668_a(te.func_174877_v(), false)) {
            return;
        }
        final int pass = MinecraftForgeClient.getRenderPass();
        ClientUtils.bindAtlas();
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
        final float height = 16.0f;
        final FluidStack fs = te.tank.getFluid();
        float level = 0.0f;
        if (fs != null) {
            level = fs.amount / (float)te.tank.getCapacity();
        }
        final float yOffset = (1.0f - level) * height * -1.0f / 16.0f;
        final float scale = 0.0625f;
        GlStateManager.func_179147_l();
        GlStateManager.func_179141_d();
        if (pass == 1 && level > 0.0f) {
            RenderHelper.func_74518_a();
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(-0.25f, 0.375f, -0.25f);
            GlStateManager.func_179152_a(scale, scale, scale);
            final float h = level * height;
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 8.0f, h);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-7.98, 0.0, 0.0);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 8.0f, h);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-7.98, 0.0, 0.0);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 8.0f, h);
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-7.98, 0.0, 0.0);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 8.0f, h);
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, 0.0f, -h);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 8.0f, 8.0f);
            GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -9.0f, -h);
            ClientUtils.drawRepeatedFluidSprite(fs, 0.0f, 0.0f, 8.0f, 8.0f);
            GlStateManager.func_179152_a(1.0f / scale, 1.0f / scale, 1.0f / scale);
            GlStateManager.func_179109_b(0.0f, -1.0f, -1.0f);
            GlStateManager.func_179121_F();
            RenderHelper.func_74519_b();
        }
        GlStateManager.func_179121_F();
        if (pass == 1) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            GlStateManager.func_179147_l();
            GlStateManager.func_179141_d();
            ClientUtils.bindTexture("immersivepetroleum:textures/models/lubricator.png");
            TileAutoLubricatorRenderer.base.renderTank(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            GlStateManager.func_179121_F();
        }
        if (pass == 0) {
            GlStateManager.func_179084_k();
            GlStateManager.func_179118_c();
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            final BlockPos target = te.func_174877_v().func_177972_a(te.getFacing());
            final TileEntity test = te.func_145831_w().func_175625_s(target);
            final LubricatedHandler.ILubricationHandler handler = LubricatedHandler.getHandlerForTile(test);
            if (handler != null) {
                final TileEntity master = handler.isPlacedCorrectly(te.func_145831_w(), te, te.getFacing());
                if (master != null) {
                    handler.renderPipes(te.func_145831_w(), te, te.getFacing(), master);
                }
            }
            GlStateManager.func_179121_F();
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x + 0.5, y + 0.5, z + 0.5);
            GlStateManager.func_179141_d();
            int rotate = 0;
            if (te.getFacing() == EnumFacing.NORTH) {
                rotate = 1;
            }
            if (te.getFacing() == EnumFacing.SOUTH) {
                rotate = 3;
            }
            if (te.getFacing() == EnumFacing.WEST) {
                rotate = 2;
            }
            GlStateManager.func_179114_b((float)(rotate * 90), 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(-0.5f, -0.5f, -0.5f);
            ClientUtils.bindTexture("immersivepetroleum:textures/models/lubricator.png");
            TileAutoLubricatorRenderer.base.func_78088_a(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0625f);
            GlStateManager.func_179109_b(0.0f, yOffset, 0.0f);
            GlStateManager.func_179121_F();
        }
        GlStateManager.func_179084_k();
    }
    
    static {
        TileAutoLubricatorRenderer.base = new ModelLubricantPipes.Base();
    }
}
