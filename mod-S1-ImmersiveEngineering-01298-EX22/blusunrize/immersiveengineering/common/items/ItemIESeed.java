// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items;

import net.minecraftforge.common.EnumPlantType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;

public class ItemIESeed extends ItemIEBase implements IPlantable
{
    private Block cropBlock;
    
    public ItemIESeed(final Block cropBlock, final String... subNames) {
        super("seed", 64, subNames);
        this.cropBlock = cropBlock;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (side != EnumFacing.UP) {
            return EnumActionResult.PASS;
        }
        if (!player.func_175151_a(pos, side, stack) || !player.func_175151_a(pos.func_177982_a(0, 1, 0), side, stack)) {
            return EnumActionResult.PASS;
        }
        final IBlockState state = world.func_180495_p(pos);
        if (state.func_177230_c().canSustainPlant(state, (IBlockAccess)world, pos, EnumFacing.UP, (IPlantable)this) && world.func_175623_d(pos.func_177982_a(0, 1, 0))) {
            world.func_175656_a(pos.func_177982_a(0, 1, 0), this.cropBlock.func_176223_P());
            stack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return ((IPlantable)this.cropBlock).getPlantType(world, pos);
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return this.cropBlock.func_176223_P();
    }
}
