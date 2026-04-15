// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.item;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumFacing;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraftforge.common.util.BlockSnapshot;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;

public class ItemBOPLilypad extends ItemBOPBlock
{
    public ItemBOPLilypad(final Block block) {
        super(block);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final ItemStack itemStackIn = playerIn.func_184586_b(hand);
        final RayTraceResult movingobjectposition = this.func_77621_a(worldIn, playerIn, true);
        if (movingobjectposition == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        if (movingobjectposition.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos blockpos = movingobjectposition.func_178782_a();
            if (!worldIn.func_175660_a(playerIn, blockpos)) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
            }
            if (!playerIn.func_175151_a(blockpos.func_177972_a(movingobjectposition.field_178784_b), movingobjectposition.field_178784_b, itemStackIn)) {
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
            }
            final BlockPos blockpos2 = blockpos.func_177984_a();
            final IBlockState iblockstate = worldIn.func_180495_p(blockpos);
            if (iblockstate.func_185904_a() == Material.field_151586_h && (int)iblockstate.func_177229_b((IProperty)BlockLiquid.field_176367_b) == 0 && worldIn.func_175623_d(blockpos2)) {
                final BlockSnapshot blocksnapshot = BlockSnapshot.getBlockSnapshot(worldIn, blockpos2);
                worldIn.func_175656_a(blockpos2, BOPBlocks.waterlily.func_176203_a(itemStackIn.func_77960_j()));
                if (ForgeEventFactory.onPlayerBlockPlace(playerIn, blocksnapshot, EnumFacing.UP, hand).isCanceled()) {
                    blocksnapshot.restore(true, false);
                    return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemStackIn);
                }
                if (!playerIn.field_71075_bZ.field_75098_d) {
                    itemStackIn.func_190920_e(itemStackIn.func_190916_E() - 1);
                }
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
}
