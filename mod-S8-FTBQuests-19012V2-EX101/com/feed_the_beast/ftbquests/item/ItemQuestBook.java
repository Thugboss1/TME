// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.item;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.item.Item;

public class ItemQuestBook extends Item
{
    public ItemQuestBook() {
        this.func_77625_d(1);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (world.field_72995_K) {
            this.openGui(player);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)player.func_184586_b(hand));
    }
    
    private void openGui(final EntityPlayer player) {
        ClientQuestFile.INSTANCE.openQuestGui(player);
    }
    
    public ItemStack getContainerItem(final ItemStack stack) {
        return stack.func_77946_l();
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (ClientQuestFile.exists() && ClientQuestFile.INSTANCE.disableGui && !ClientQuestFile.INSTANCE.editingMode) {
            tooltip.add(TextFormatting.RED + I18n.func_135052_a("item.ftbquests.book.disabled", new Object[0]));
        }
        else {
            tooltip.add(I18n.func_135052_a("item.ftbquests.book.tooltip", new Object[0]));
        }
    }
}
