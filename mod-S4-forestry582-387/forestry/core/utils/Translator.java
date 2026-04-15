// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.IllegalFormatException;
import net.minecraft.util.text.translation.I18n;

public class Translator
{
    private Translator() {
    }
    
    public static String translateToLocal(final String key) {
        if (I18n.func_94522_b(key)) {
            return I18n.func_74838_a(key);
        }
        return I18n.func_150826_b(key);
    }
    
    public static boolean canTranslateToLocal(final String key) {
        return I18n.func_94522_b(key);
    }
    
    public static String translateToLocalFormatted(final String key, final Object... format) {
        final String s = translateToLocal(key);
        try {
            return String.format(s, format);
        }
        catch (final IllegalFormatException e) {
            final String errorMessage = "Format error: " + s;
            Log.error(errorMessage, e);
            return errorMessage;
        }
    }
}
