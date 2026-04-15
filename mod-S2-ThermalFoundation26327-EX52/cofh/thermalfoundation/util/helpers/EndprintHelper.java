// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.util.helpers;

import cofh.core.util.helpers.StringHelper;
import java.util.List;
import net.minecraft.item.ItemStack;

public class EndprintHelper
{
    private EndprintHelper() {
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
    
    public static boolean isEndprint(final ItemStack stack) {
        return false;
    }
}
