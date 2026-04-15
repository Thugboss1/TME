// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.cloth;

import net.minecraft.util.EnumFacing;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumActionResult;
import blusunrize.immersiveengineering.common.IEContent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.Block;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;

public class ItemBlockClothDevice extends ItemBlockIEBase
{
    public ItemBlockClothDevice(final Block b) {
        super(b);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        final ItemStack itemStackIn = playerIn.func_184586_b(hand);
        if (itemStackIn.func_77960_j() != BlockTypes_ClothDevice.BALLOON.getMeta()) {
            return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, hand);
        }
        if (playerIn.func_70093_af()) {
            this.increaseOffset(itemStackIn);
        }
        else {
            final Vec3d pos = playerIn.func_174791_d().func_72441_c(0.0, (double)playerIn.func_70047_e(), 0.0).func_178787_e(playerIn.func_70040_Z());
            BlockPos bPos = new BlockPos(pos);
            final NBTTagCompound nbt = itemStackIn.func_77978_p();
            final int offset = (nbt == null) ? 0 : nbt.func_74771_c("offset");
            bPos = bPos.func_177981_b(offset);
            if (worldIn.func_175623_d(bPos)) {
                if (!worldIn.field_72995_K) {
                    worldIn.func_175656_a(bPos, IEContent.blockClothDevice.func_176203_a(BlockTypes_ClothDevice.BALLOON.getMeta()));
                    itemStackIn.func_190918_g(1);
                    if (itemStackIn.func_190916_E() <= 0) {
                        playerIn.func_184611_a(hand, ItemStack.field_190927_a);
                    }
                }
                return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
            }
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemStackIn);
    }
    
    @Override
    public EnumActionResult func_180614_a(final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (stack.func_77960_j() == BlockTypes_ClothDevice.BALLOON.getMeta() && playerIn.func_70093_af()) {
            this.increaseOffset(stack);
            return EnumActionResult.SUCCESS;
        }
        return super.func_180614_a(playerIn, worldIn, pos, hand, side, hitX, hitY, hitZ);
    }
    
    public String func_77653_i(final ItemStack stack) {
        String ret = super.func_77653_i(stack);
        final NBTTagCompound nbt = stack.func_77978_p();
        if (nbt != null && nbt.func_74771_c("offset") != 0) {
            ret = ret + " (+" + nbt.func_74771_c("offset") + ")";
        }
        return ret;
    }
    
    private void increaseOffset(final ItemStack s) {
        if (s.func_77978_p() == null) {
            s.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = s.func_77978_p();
        final byte offset = tag.func_74771_c("offset");
        tag.func_74774_a("offset", (byte)((offset + 1) % 5));
    }
}
