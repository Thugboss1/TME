// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.render;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.client.renderer.BufferBuilder;
import java.awt.Color;
import net.minecraft.block.properties.IProperty;
import net.minecraft.world.IBlockAccess;
import com.buuz135.industrial.proxy.block.BlockConveyor;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.tileentity.TileEntity;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class FluidConveyorTESR extends TileEntitySpecialRenderer<TileEntityConveyor>
{
    public void render(final TileEntityConveyor te, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        super.func_192841_a((TileEntity)te, x, y, z, partialTicks, destroyStage, alpha);
        if (te.getTank().getFluidAmount() > 0) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179137_b(x, y, z);
            final EnumFacing facing = te.getFacing();
            if (facing == EnumFacing.NORTH) {
                GlStateManager.func_179109_b(1.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            }
            if (facing == EnumFacing.EAST) {
                GlStateManager.func_179109_b(0.0f, 0.0f, 1.0f);
                GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            }
            if (facing == EnumFacing.WEST) {
                GlStateManager.func_179109_b(1.0f, 0.0f, 0.0f);
                GlStateManager.func_179114_b(-90.0f, 0.0f, 1.0f, 0.0f);
            }
            final Tessellator tessellator = Tessellator.func_178181_a();
            final BufferBuilder buffer = tessellator.func_178180_c();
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
            buffer.func_181668_a(7, DefaultVertexFormats.field_181709_i);
            final Fluid fluid = te.getTank().getFluid().getFluid();
            final TextureAtlasSprite flow = Minecraft.func_71410_x().func_147117_R().func_110572_b(fluid.getFlowing().toString());
            final TextureAtlasSprite still = Minecraft.func_71410_x().func_147117_R().func_110572_b(fluid.getStill().toString());
            final double posY = 0.09375;
            double right = 0.0625;
            double left = 0.9375;
            BlockConveyor.EnumSides sides = BlockConveyor.EnumSides.NONE;
            if (te.func_145831_w().func_180495_p(te.func_174877_v()).func_177230_c() instanceof BlockConveyor) {
                sides = (BlockConveyor.EnumSides)te.func_145831_w().func_180495_p(te.func_174877_v()).func_177230_c().func_176221_a(te.func_145831_w().func_180495_p(te.func_174877_v()), (IBlockAccess)te.func_145831_w(), te.func_174877_v()).func_177229_b((IProperty)BlockConveyor.SIDES);
            }
            if (sides == BlockConveyor.EnumSides.BOTH || sides == BlockConveyor.EnumSides.RIGHT) {
                right = 0.0;
            }
            if (sides == BlockConveyor.EnumSides.BOTH || sides == BlockConveyor.EnumSides.LEFT) {
                left = 1.0;
            }
            final Color color = new Color(fluid.getColor(te.getTank().getFluid()));
            buffer.func_181662_b(right, posY, 0.0).func_187315_a((double)flow.func_94214_a(0.0), (double)flow.func_94207_b(0.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
            buffer.func_181662_b(left, posY, 0.0).func_187315_a((double)flow.func_94214_a(8.0), (double)flow.func_94207_b(0.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
            buffer.func_181662_b(left, posY, 1.0).func_187315_a((double)flow.func_94214_a(8.0), (double)flow.func_94207_b(8.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
            buffer.func_181662_b(right, posY, 1.0).func_187315_a((double)flow.func_94214_a(0.0), (double)flow.func_94207_b(8.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
            final boolean shouldRenderNext = !(te.func_145831_w().func_175625_s(te.func_174877_v().func_177972_a(facing)) instanceof TileEntityConveyor) || ((TileEntityConveyor)te.func_145831_w().func_175625_s(te.func_174877_v().func_177972_a(facing))).getTank().getFluidAmount() <= 0;
            if (shouldRenderNext) {
                buffer.func_181662_b(right, posY, 1.0).func_187315_a((double)still.func_94214_a(0.0), (double)still.func_94207_b(0.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
                buffer.func_181662_b(left, posY, 1.0).func_187315_a((double)still.func_94214_a(8.0), (double)still.func_94207_b(0.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
                buffer.func_181662_b(left, 0.0625, 1.0).func_187315_a((double)still.func_94214_a(8.0), (double)still.func_94207_b(8.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
                buffer.func_181662_b(right, 0.0625, 1.0).func_187315_a((double)still.func_94214_a(0.0), (double)still.func_94207_b(8.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
            }
            final boolean shouldRenderPrev = !(te.func_145831_w().func_175625_s(te.func_174877_v().func_177972_a(facing.func_176734_d())) instanceof TileEntityConveyor) || ((TileEntityConveyor)te.func_145831_w().func_175625_s(te.func_174877_v().func_177972_a(facing.func_176734_d()))).getTank().getFluidAmount() <= 0;
            if (shouldRenderPrev) {
                buffer.func_181662_b(right, posY, 0.0).func_187315_a((double)still.func_94214_a(0.0), (double)still.func_94207_b(0.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
                buffer.func_181662_b(left, posY, 0.0).func_187315_a((double)still.func_94214_a(8.0), (double)still.func_94207_b(0.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
                buffer.func_181662_b(left, 0.0625, 0.0).func_187315_a((double)still.func_94214_a(8.0), (double)still.func_94207_b(8.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
                buffer.func_181662_b(right, 0.0625, 0.0).func_187315_a((double)still.func_94214_a(0.0), (double)still.func_94207_b(8.0)).func_181669_b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha()).func_181675_d();
            }
            tessellator.func_78381_a();
            GlStateManager.func_179121_F();
        }
    }
}
