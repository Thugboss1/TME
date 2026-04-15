// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import java.util.regex.Pattern;

public class StringUtil
{
    private static final Pattern camelCaseToUnderscores;
    
    public static String camelCaseToUnderscores(final String uid) {
        return StringUtil.camelCaseToUnderscores.matcher(uid).replaceAll("$1_$2").toLowerCase(Locale.ENGLISH);
    }
    
    public static String append(final String delim, final String source, final String appendix) {
        if (source.length() <= 0) {
            return appendix;
        }
        if (appendix.length() <= 0) {
            return source;
        }
        return source + delim + appendix;
    }
    
    public static String readableBoolean(final boolean flag, final String trueStr, final String falseStr) {
        if (flag) {
            return trueStr;
        }
        return falseStr;
    }
    
    public static String floatAsPercent(final float val) {
        return (int)(val * 100.0f) + " %";
    }
    
    public static String line(final int length) {
        final StringBuilder line = new StringBuilder();
        for (int i = 0; i < length; ++i) {
            line.append('-');
        }
        return line.toString();
    }
    
    @SideOnly(Side.CLIENT)
    public static int getLineHeight(final int maxWidth, final String... strings) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        final FontRenderer fontRenderer = minecraft.field_71466_p;
        int lineCount = 0;
        for (final String string : strings) {
            lineCount += fontRenderer.func_78271_c(string, maxWidth).size();
        }
        return lineCount * fontRenderer.field_78288_b;
    }
    
    static {
        camelCaseToUnderscores = Pattern.compile("(.)([A-Z])");
    }
}
