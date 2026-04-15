// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.util;

import net.minecraft.client.resources.I18n;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import java.util.List;

public final class TooltipHandler
{
    @SideOnly(Side.CLIENT)
    public static void tooltipIfShift(final List<String> tooltip, final Runnable r) {
        if (GuiScreen.func_146272_n()) {
            r.run();
        }
        else {
            addToTooltip(tooltip, "arl.misc.shiftForInfo", new Object[0]);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void addToTooltip(final List<String> tooltip, String s, final Object... format) {
        s = local(s).replaceAll("&", "§");
        final Object[] formatVals = new String[format.length];
        for (int i = 0; i < format.length; ++i) {
            formatVals[i] = local(format[i].toString()).replaceAll("&", "§");
        }
        if (formatVals.length > 0) {
            s = String.format(s, formatVals);
        }
        tooltip.add(s);
    }
    
    @SideOnly(Side.CLIENT)
    public static String local(final String s) {
        return I18n.func_135052_a(s, new Object[0]);
    }
}
