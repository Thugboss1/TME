// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.util.helpers;

import net.minecraft.item.Item;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalfoundation.init.TFItems;
import cofh.core.util.helpers.RedstoneControlHelper;
import cofh.core.util.helpers.StringHelper;
import java.util.List;
import net.minecraft.item.ItemStack;

public class RedprintHelper
{
    private RedprintHelper() {
    }
    
    public static void addInformation(final ItemStack stack, final List<String> tooltip) {
        if (!stack.func_77942_o()) {
            tooltip.add(StringHelper.getActivationText("info.thermalfoundation.diagram.redprint.0"));
            tooltip.add(StringHelper.getInfoText("info.cofh.blank"));
            return;
        }
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getDeactivationText("info.thermalfoundation.diagram.erase"));
        tooltip.add(StringHelper.getActivationText("info.thermalfoundation.diagram.redprint.1"));
        tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.offhandUse"));
        RedstoneControlHelper.addRSControlInformation(stack, (List)tooltip);
    }
    
    public static String getDisplayName(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            return "";
        }
        if (stack.func_77978_p().func_74764_b("DisplayType")) {
            return ": " + StringHelper.localize(stack.func_77978_p().func_74779_i("Type")) + " (" + StringHelper.localize(stack.func_77978_p().func_74779_i("DisplayType")) + ")";
        }
        return ": " + StringHelper.localize(stack.func_77978_p().func_74779_i("Type"));
    }
    
    public static boolean isRedprint(final ItemStack stack) {
        return ItemHelper.itemsEqual(stack.func_77973_b(), (Item)TFItems.itemDiagramRedprint);
    }
}
