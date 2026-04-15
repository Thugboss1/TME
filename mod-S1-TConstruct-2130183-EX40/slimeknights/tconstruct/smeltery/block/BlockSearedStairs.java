// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.smeltery.block;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import slimeknights.tconstruct.smeltery.tileentity.TileSmelteryComponent;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import slimeknights.mantle.block.BlockStairsBase;

public class BlockSearedStairs extends BlockStairsBase implements ITileEntityProvider
{
    private Block block;
    
    public BlockSearedStairs(final IBlockState modelState) {
        super(modelState);
        this.block = modelState.func_177230_c();
        this.field_149758_A = true;
    }
    
    @Nonnull
    public TileEntity func_149915_a(@Nonnull final World worldIn, final int meta) {
        return (TileEntity)new TileSmelteryComponent();
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        this.block.func_180633_a(worldIn, pos, state, placer, stack);
    }
    
    @Deprecated
    public boolean func_189539_a(final IBlockState state, final World worldIn, final BlockPos pos, final int id, final int param) {
        return this.block.func_189539_a(state, worldIn, pos, id, param);
    }
}
