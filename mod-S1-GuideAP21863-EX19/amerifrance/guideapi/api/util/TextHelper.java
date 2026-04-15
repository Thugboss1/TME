// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.util;

import org.apache.commons.lang3.text.WordUtils;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.text.translation.I18n;

public class TextHelper
{
    public static String getFormattedText(final String string) {
        return string.replaceAll("&", "§");
    }
    
    public static String localize(final String input, final Object... format) {
        return I18n.func_74837_a(input, format);
    }
    
    public static String localizeEffect(final String input, final Object... format) {
        return getFormattedText(localize(input, format));
    }
    
    public static String[] localizeAll(final String[] input) {
        final String[] ret = new String[input.length];
        for (int i = 0; i < input.length; ++i) {
            ret[i] = localize(input[i], new Object[0]);
        }
        return ret;
    }
    
    public static String[] localizeAllEffect(final String[] input) {
        final String[] ret = new String[input.length];
        for (int i = 0; i < input.length; ++i) {
            ret[i] = localizeEffect(input[i], new Object[0]);
        }
        return ret;
    }
    
    public static ArrayList<String> localizeAll(final List<String> input) {
        final ArrayList<String> ret = new ArrayList<String>(input.size());
        for (int i = 0; i < input.size(); ++i) {
            ret.add(i, localize(input.get(i), new Object[0]));
        }
        return ret;
    }
    
    public static ArrayList<String> localizeAllEffect(final List<String> input) {
        final ArrayList<String> ret = new ArrayList<String>(input.size());
        for (int i = 0; i < input.size(); ++i) {
            ret.add(i, localizeEffect(input.get(i), new Object[0]));
        }
        return ret;
    }
    
    public static String[] cutWithFormatting(final String string) {
        return string.split("\\n");
    }
    
    public static String[] cutLongString(final String string, final int characters) {
        return WordUtils.wrap(string, characters, "/cut", false).split("/cut");
    }
    
    public static String[] cutLongString(final String string) {
        return cutLongString(string, 30);
    }
}
