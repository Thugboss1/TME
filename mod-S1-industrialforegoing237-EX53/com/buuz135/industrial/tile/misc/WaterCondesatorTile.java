// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.tile.misc;

import net.minecraftforge.items.ItemStackHandler;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.ndrei.teslacorelib.inventory.BoundingRectangle;
import net.minecraft.item.EnumDyeColor;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import com.buuz135.industrial.utils.WorkUtils;
import net.minecraftforge.fluids.IFluidTank;
import com.buuz135.industrial.tile.CustomSidedTileEntity;

public class WaterCondesatorTile extends CustomSidedTileEntity
{
    private IFluidTank fluidTank;
    
    public WaterCondesatorTile() {
        super(WaterCondesatorTile.class.getName().hashCode());
    }
    
    protected void innerUpdate() {
        if (WorkUtils.isDisabled(this.func_145838_q())) {
            return;
        }
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        final int sources = this.getWaterSources();
        if (sources < 2) {
            return;
        }
        this.fluidTank.fill(new FluidStack(FluidRegistry.WATER, sources * 100), true);
    }
    
    @Override
    protected void initializeInventories() {
        super.initializeInventories();
        this.fluidTank = this.addFluidTank(FluidRegistry.WATER, 8000, EnumDyeColor.BLUE, "Water tank", new BoundingRectangle(16, 25, 18, 54));
    }
    
    private int getWaterSources() {
        int sources = 0;
        for (final EnumFacing facing : EnumFacing.values()) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v().func_177972_a(facing));
            if (state.func_177230_c().equals(FluidRegistry.WATER.getBlock()) && state.func_177230_c().func_176201_c(state) == 0) {
                ++sources;
            }
        }
        return sources;
    }
    
    protected boolean acceptsFluidItem(final ItemStack stack) {
        return ItemStackUtils.acceptsFluidItem(stack);
    }
    
    protected void processFluidItems(final ItemStackHandler fluidItems) {
        ItemStackUtils.fillItemFromTank(fluidItems, this.fluidTank);
    }
}
