// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.common.EnumPlantType;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.IPlantable;

public class ItemGarlic extends VampirismItem implements IPlantable
{
    private static final String regName = "item_garlic";
    
    public ItemGarlic() {
        super("item_garlic");
    }
    
    public IBlockState getPlant(final IBlockAccess world, final BlockPos pos) {
        return ModBlocks.garlic.func_176223_P();
    }
    
    public EnumPlantType getPlantType(final IBlockAccess world, final BlockPos pos) {
        return EnumPlantType.Crop;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (side != EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        if (!player.func_175151_a(pos.func_177972_a(side), side, stack)) {
            return EnumActionResult.FAIL;
        }
        if (worldIn.func_180495_p(pos).func_177230_c().canSustainPlant(worldIn.func_180495_p(pos), (IBlockAccess)worldIn, pos, EnumFacing.UP, (IPlantable)this) && worldIn.func_175623_d(pos.func_177984_a())) {
            worldIn.func_175656_a(pos.func_177984_a(), this.getPlant((IBlockAccess)worldIn, pos));
            stack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
}
