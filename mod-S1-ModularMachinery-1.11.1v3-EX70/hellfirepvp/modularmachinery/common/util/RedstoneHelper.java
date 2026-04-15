// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.util;

import net.minecraftforge.fluids.FluidTank;
import hellfirepvp.modularmachinery.common.tiles.base.TileEnergyHatch;
import net.minecraft.util.math.MathHelper;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import hellfirepvp.modularmachinery.common.tiles.base.TileInventory;
import net.minecraft.tileentity.TileEntity;

public class RedstoneHelper
{
    public static int getRedstoneLevel(final TileEntity sync) {
        if (sync == null) {
            return 0;
        }
        if (sync instanceof TileInventory) {
            return ItemHandlerHelper.calcRedstoneFromInventory((IItemHandler)((TileInventory)sync).getInventory());
        }
        if (sync instanceof TileFluidTank) {
            final FluidTank tank = ((TileFluidTank)sync).getTank();
            final float cap = (float)tank.getCapacity();
            final float cur = (float)tank.getFluidAmount();
            return MathHelper.func_76125_a(Math.round(15.0f * (cur / cap)), 0, 15);
        }
        if (sync instanceof TileEnergyHatch) {
            final float cap2 = (float)((TileEnergyHatch)sync).getMaxEnergy();
            final float cur2 = (float)((TileEnergyHatch)sync).getCurrentEnergy();
            return MathHelper.func_76125_a(Math.round(15.0f * (cur2 / cap2)), 0, 15);
        }
        return 0;
    }
}
