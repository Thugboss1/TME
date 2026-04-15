// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.common.item;

import java.util.Collection;
import slimeknights.mantle.util.LocUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import slimeknights.tconstruct.library.book.TinkerBook;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraft.item.Item;

public class ItemTinkerBook extends Item
{
    public ItemTinkerBook() {
        this.func_77637_a((CreativeTabs)TinkerRegistry.tabGeneral);
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemStack = playerIn.func_184586_b(handIn);
        if (worldIn.field_72995_K) {
            TinkerBook.INSTANCE.openGui(itemStack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemStack);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (I18n.func_94522_b(super.func_77667_c(stack) + ".tooltip")) {
            tooltip.addAll(LocUtils.getTooltips(TextFormatting.GRAY.toString() + LocUtils.translateRecursive(super.func_77667_c(stack) + ".tooltip", new Object[0])));
        }
    }
}
