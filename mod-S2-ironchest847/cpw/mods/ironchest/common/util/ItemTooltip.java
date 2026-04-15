// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.util;

import com.google.common.collect.Lists;
import java.util.Collection;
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
    public void func_77624_a(final ItemStack stack, @Nullable final World playerIn, final List<String> tooltip, final ITooltipFlag advanced) {
        addOptionalTooltip(stack, tooltip);
        super.func_77624_a(stack, playerIn, (List)tooltip, advanced);
    }
    
    public static void addOptionalTooltip(final ItemStack stack, final List<String> tooltip) {
        if (I18n.func_94522_b(stack.func_77977_a() + ".tooltip")) {
            tooltip.addAll(getTooltips(TextFormatting.GRAY.toString() + translateRecursive(stack.func_77977_a() + ".tooltip", new Object[0])));
        }
        else if (I18n.func_94522_b(stack.func_77977_a() + ".tooltip")) {
            tooltip.addAll(getTooltips(TextFormatting.GRAY.toString() + translateRecursive(stack.func_77977_a() + ".tooltip", new Object[0])));
        }
    }
    
    public static String translateRecursive(final String key, final Object... params) {
        return I18n.func_74838_a(I18n.func_74837_a(key, params));
    }
    
    public static List<String> getTooltips(final String text) {
        final List<String> list = Lists.newLinkedList();
        if (text == null) {
            return list;
        }
        int j;
        int k;
        for (j = 0; (k = text.indexOf("\\n", j)) >= 0; j = k + 2) {
            list.add(text.substring(j, k));
        }
        list.add(text.substring(j, text.length()));
        return list;
    }
}
