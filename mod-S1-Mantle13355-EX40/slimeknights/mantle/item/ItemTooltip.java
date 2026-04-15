// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.item;

import java.util.Collection;
import slimeknights.mantle.util.LocUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.translation.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemTooltip extends Item
{
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        addOptionalTooltip(stack, tooltip);
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
    
    public static void addOptionalTooltip(final ItemStack stack, final List<String> tooltip) {
        if (I18n.func_94522_b(stack.func_77977_a() + ".tooltip")) {
            tooltip.addAll(LocUtils.getTooltips(TextFormatting.GRAY.toString() + LocUtils.translateRecursive(stack.func_77977_a() + ".tooltip", new Object[0])));
        }
        else if (I18n.func_94522_b(stack.func_77977_a() + ".tooltip")) {
            tooltip.addAll(LocUtils.getTooltips(TextFormatting.GRAY.toString() + LocUtils.translateRecursive(stack.func_77977_a() + ".tooltip", new Object[0])));
        }
    }
}
