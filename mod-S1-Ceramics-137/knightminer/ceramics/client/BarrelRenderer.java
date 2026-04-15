// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics.client;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fluids.FluidStack;
import knightminer.ceramics.library.tank.BarrelTank;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.BufferBuilder;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import knightminer.ceramics.tileentity.TileBarrel;
import net.minecraftforge.client.model.animation.FastTESR;

public class BarrelRenderer extends FastTESR<TileBarrel>
{
    public static Minecraft mc;
    
    public void renderTileEntityFast(@Nonnull final TileBarrel barrel, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float partial, final BufferBuilder renderer) {
        final BarrelTank tank = barrel.getTank();
        final FluidStack fluid = tank.getFluid();
        if (fluid == null) {
            return;
        }
        final BlockPos pos = barrel.func_174877_v();
        final int blockHeight = 1 + barrel.height;
        float height = (fluid.amount - (float)tank.renderOffset) / tank.getCapacity() * blockHeight - 0.0625f;
        height = Math.max(0.0675f, Math.min(height, blockHeight - 0.0625f));
        if (tank.renderOffset > 1.2f || tank.renderOffset < -1.2f) {
            final BarrelTank barrelTank = tank;
            barrelTank.renderOffset -= (int)((tank.renderOffset / 12.0f + 0.1f) * partialTicks);
        }
        else {
            tank.renderOffset = 0;
        }
        renderer.func_178969_c(x, y, z);
        final TextureAtlasSprite sprite = BarrelRenderer.mc.func_147117_R().getTextureExtry(fluid.getFluid().getStill(fluid).toString());
        final int color = fluid.getFluid().getColor(fluid);
        final int brightness = BarrelRenderer.mc.field_71441_e.func_175626_b(pos, fluid.getFluid().getLuminosity());
        RenderUtils.putTexturedQuad(renderer, sprite, 0.125, height, 0.125, 0.75, 0.0, 0.75, EnumFacing.UP, color, brightness, false);
    }
    
    static {
        BarrelRenderer.mc = Minecraft.func_71410_x();
    }
}
