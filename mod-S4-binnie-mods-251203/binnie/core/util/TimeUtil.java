// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.util;

import java.text.DecimalFormat;

public final class TimeUtil
{
    private TimeUtil() {
    }
    
    public static String getTimeString(final int time) {
        final int seconds = time / 20;
        final int minutes = seconds / 60;
        final int hours = minutes / 60;
        final DecimalFormat df = new DecimalFormat("#.0");
        if (hours > 1) {
            return df.format(hours) + " hours";
        }
        if (minutes > 1) {
            return df.format(minutes) + " min.";
        }
        return df.format(seconds) + " sec.";
    }
    
    public static String getMCDayString(final float time) {
        final float seconds = time / 20.0f;
        final float minutes = seconds / 60.0f;
        final float days = minutes / 20.0f;
        final DecimalFormat df = new DecimalFormat("#.#");
        return I18N.localise("genetics.gui.analyst.biology.mcDays", df.format(days));
    }
}
