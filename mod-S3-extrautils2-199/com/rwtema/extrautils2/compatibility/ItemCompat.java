// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;

public class ItemCompat extends Item
{
    public static void invokeGetSubItems(final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        itemIn.func_150895_a(tab, (NonNullList)NonNullListWrapper.wrap(subItems));
    }
    
    public static EnumActionResult invokeOnItemUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return stack.func_77973_b().func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    public static ActionResult<ItemStack> invokeOnItemRightClick(final ItemStack itemStack, final World playerIn, final EntityPlayer handIn, final EnumHand p_77659_4_) {
        return (ActionResult<ItemStack>)itemStack.func_77973_b().func_77659_a(playerIn, handIn, p_77659_4_);
    }
    
    public static EnumActionResult invokeOnItemUseFirst(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return stack.func_77973_b().onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    public void getSubItemsBase(final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        subItems.add(new ItemStack(itemIn));
    }
    
    public EnumActionResult onItemUseBase(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.PASS;
    }
    
    public ActionResult<ItemStack> onItemRightClickBase(final ItemStack itemStack, final World playerIn, final EntityPlayer handIn, final EnumHand p_77659_4_) {
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemStack);
    }
    
    public EnumActionResult onItemUseFirstBase(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return EnumActionResult.PASS;
    }
    
    public final void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> subItems) {
        if (this.func_194125_a(tab)) {
            this.getSubItemsBase(this, tab, (List<ItemStack>)subItems);
        }
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return this.onItemUseBase(player.func_184586_b(hand), player, worldIn, pos, hand, facing, hitX, hitY, hitZ);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        return this.onItemRightClickBase(playerIn.func_184586_b(handIn), worldIn, playerIn, handIn);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        return this.onItemUseFirstBase(player.func_184586_b(hand), player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public final void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        this.addInformation(stack, null, tooltip, flagIn.func_194127_a());
    }
    
    public void addInformation(final ItemStack stack, @Nullable final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
    }
}
