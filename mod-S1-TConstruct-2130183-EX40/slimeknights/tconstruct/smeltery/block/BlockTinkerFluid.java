// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.block;

import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.block.material.Material;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.BlockFluidClassic;

public class BlockTinkerFluid extends BlockFluidClassic
{
    public BlockTinkerFluid(final Fluid fluid, final Material material) {
        super(fluid, material);
        this.func_149647_a((CreativeTabs)TinkerRegistry.tabSmeltery);
    }
    
    @Nonnull
    public String func_149739_a() {
        final Fluid fluid = FluidRegistry.getFluid(this.fluidName);
        if (fluid != null) {
            return fluid.getUnlocalizedName();
        }
        return super.func_149739_a();
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
}
