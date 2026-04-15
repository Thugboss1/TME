// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.ActionResult;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockCompat extends ItemBlock
{
    public ItemBlockCompat(final Block block) {
        super(block);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final EnumActionResult enumActionResult = this.onItemUse(player.func_184586_b(hand), player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
        if (enumActionResult != EnumActionResult.PASS) {
            return enumActionResult;
        }
        return super.func_180614_a(player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public EnumActionResult onItemUse(final ItemStack stack, @Nonnull final EntityPlayer playerIn, final World worldIn, @Nonnull final BlockPos pos, final EnumHand hand, @Nonnull final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.PASS;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ActionResult<ItemStack> result = this.onItemRightClick(playerIn.func_184586_b(handIn), worldIn, playerIn, handIn);
        if (result != null) {
            return result;
        }
        return (ActionResult<ItemStack>)super.func_77659_a(worldIn, playerIn, handIn);
    }
    
    public ActionResult<ItemStack> onItemRightClick(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer player, final EnumHand hand) {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        this.addInformation(stack, (EntityPlayer)Minecraft.func_71410_x().field_71439_g, tooltip, flagIn.func_194127_a());
    }
    
    public void addInformation(final ItemStack stack, @Nullable final EntityPlayer player, final List<String> tooltip, final boolean flagIn) {
    }
}
