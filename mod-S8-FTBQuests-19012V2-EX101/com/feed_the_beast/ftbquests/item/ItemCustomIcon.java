// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.util.EnumActionResult;
import com.feed_the_beast.ftbquests.FTBQuests;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemCustomIcon extends Item
{
    public ItemCustomIcon() {
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (world.field_72995_K) {
            FTBQuests.PROXY.openCustomIconGui(stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            final ItemStack stack = new ItemStack((Item)this);
            stack.func_77983_a("icon", (NBTBase)new NBTTagString("ftblib:textures/icons/support.png"));
            items.add((Object)stack);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(I18n.func_135052_a("item.ftbquests.custom_icon.tooltip", new Object[0]));
        if (stack.func_77942_o() && stack.func_77978_p().func_74764_b("icon")) {
            tooltip.add(TextFormatting.DARK_GRAY + stack.func_77978_p().func_74779_i("icon"));
        }
    }
}
