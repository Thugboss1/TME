// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.util;

import net.minecraft.client.resources.Language;
import net.minecraft.client.resources.LanguageManager;
import net.minecraft.client.Minecraft;
import java.util.Locale;
import java.util.IllegalFormatException;
import net.minecraft.util.text.translation.I18n;

public final class Translator
{
    private Translator() {
    }
    
    public static String translateToLocal(final String key) {
        if (I18n.func_94522_b(key)) {
            return I18n.func_74838_a(key);
        }
        return I18n.func_150826_b(key);
    }
    
    public static String translateToLocalFormatted(final String key, final Object... format) {
        final String s = translateToLocal(key);
        try {
            return String.format(s, format);
        }
        catch (final IllegalFormatException e) {
            Log.get().error("Format error: {}", (Object)s, (Object)e);
            return "Format error: " + s;
        }
    }
    
    public static String toLowercaseWithLocale(final String string) {
        return string.toLowerCase(getLocale());
    }
    
    private static Locale getLocale() {
        final Minecraft minecraft = Minecraft.func_71410_x();
        if (minecraft != null) {
            final LanguageManager languageManager = minecraft.func_135016_M();
            if (languageManager != null) {
                final Language currentLanguage = languageManager.func_135041_c();
                if (currentLanguage != null) {
                    return currentLanguage.getJavaLocale();
                }
            }
        }
        return Locale.getDefault();
    }
}
