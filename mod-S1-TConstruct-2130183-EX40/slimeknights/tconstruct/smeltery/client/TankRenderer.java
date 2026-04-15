// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.client;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidStack;
import slimeknights.tconstruct.library.fluid.FluidTankAnimated;
import slimeknights.tconstruct.library.client.RenderUtil;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import slimeknights.tconstruct.smeltery.tileentity.TileTank;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;

public class TankRenderer extends TileEntitySpecialRenderer<TileTank>
{
    protected static Minecraft mc;
    
    public void render(@Nonnull final TileTank tile, final double x, final double y, final double z, final float partialTicks, final int destroyStage, final float alpha) {
        final FluidTankAnimated tank = tile.getInternalTank();
        final FluidStack liquid = tank.getFluid();
        if (liquid != null) {
            final float height = (liquid.amount - tank.renderOffset) / tank.getCapacity();
            if (tank.renderOffset > 1.2f || tank.renderOffset < -1.2f) {
                final FluidTankAnimated fluidTankAnimated = tank;
                fluidTankAnimated.renderOffset -= (tank.renderOffset / 12.0f + 0.1f) * partialTicks;
            }
            else {
                tank.renderOffset = 0.0f;
            }
            final float d = RenderUtil.FLUID_OFFSET;
            if (liquid.getFluid().isGaseous(liquid)) {
                RenderUtil.renderFluidCuboid(liquid, tile.func_174877_v(), x, y, z, d, 1.0f - (d + height), d, 1.0 - d, 1.0 - d, 1.0 - d);
            }
            else {
                RenderUtil.renderFluidCuboid(liquid, tile.func_174877_v(), x, y, z, d, d, d, 1.0 - d, height - d, 1.0 - d);
            }
        }
    }
    
    static {
        TankRenderer.mc = Minecraft.func_71410_x();
    }
}
