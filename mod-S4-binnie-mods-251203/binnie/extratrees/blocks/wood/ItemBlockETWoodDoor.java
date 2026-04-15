// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.blocks.wood;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.SoundType;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.SoundCategory;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemDoor;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import forestry.core.items.IColoredItem;

public class ItemBlockETWoodDoor extends ItemBlockETWood<BlockETDoor> implements IColoredItem
{
    public ItemBlockETWoodDoor(final BlockETDoor block) {
        super((Block)block);
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (facing != EnumFacing.UP) {
            return EnumActionResult.FAIL;
        }
        final IBlockState iblockstate = worldIn.func_180495_p(pos);
        final Block block = iblockstate.func_177230_c();
        if (!block.func_176200_f((IBlockAccess)worldIn, pos)) {
            pos = pos.func_177972_a(facing);
        }
        final ItemStack itemstack = player.func_184586_b(hand);
        if (player.func_175151_a(pos, facing, itemstack) && this.field_150939_a.func_176196_c(worldIn, pos)) {
            final EnumFacing enumfacing = EnumFacing.func_176733_a((double)player.field_70177_z);
            final int i = enumfacing.func_82601_c();
            final int j = enumfacing.func_82599_e();
            final boolean flag = (i < 0 && hitZ < 0.5f) || (i > 0 && hitZ > 0.5f) || (j < 0 && hitX > 0.5f) || (j > 0 && hitX < 0.5f);
            ItemDoor.func_179235_a(worldIn, pos, enumfacing, this.field_150939_a, flag);
            final SoundType soundtype = worldIn.func_180495_p(pos).func_177230_c().getSoundType(worldIn.func_180495_p(pos), worldIn, pos, (Entity)player);
            worldIn.func_184133_a(player, pos, soundtype.func_185841_e(), SoundCategory.BLOCKS, (soundtype.func_185843_a() + 1.0f) / 2.0f, soundtype.func_185847_b() * 0.8f);
            itemstack.func_190918_g(1);
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.FAIL;
    }
    
    @SideOnly(Side.CLIENT)
    public int getColorFromItemstack(final ItemStack stack, final int tintIndex) {
        return ((BlockETDoor)this.func_179223_d()).getWoodType(0).getPlank().getColour();
    }
}
