// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.items.tools;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;

public class ItemIEShovel extends ItemToolBase
{
    public ItemIEShovel(final Item.ToolMaterial materialIn, final String name, final String toolclass, final String oreDict) {
        super(materialIn, name, toolclass, oreDict, ItemIEShovel.SHOVEL_EFFECTIVE, 1.5f, -3.0f);
    }
    
    public boolean func_150897_b(final IBlockState blockIn) {
        final Block block = blockIn.func_177230_c();
        return block == Blocks.field_150431_aC || block == Blocks.field_150433_aE;
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack itemstack = player.func_184586_b(hand);
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, itemstack)) {
            return EnumActionResult.FAIL;
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (facing != EnumFacing.DOWN && worldIn.func_180495_p(pos.func_177984_a()).func_185904_a() == Material.field_151579_a && block == Blocks.field_150349_c) {
            final IBlockState iblockstate2 = Blocks.field_185774_da.func_176223_P();
            worldIn.func_184133_a(player, pos, SoundEvents.field_187771_eN, SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (!worldIn.field_72995_K) {
                worldIn.func_180501_a(pos, iblockstate2, 11);
                itemstack.func_77972_a(1, (EntityLivingBase)player);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
}
