// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.util;

import net.minecraft.util.text.translation.I18n;

public class TranslationHelper
{
    public static String translateToLocal(final String key) {
        return I18n.func_74838_a(key);
    }
    
    public static String getLocalPageInfo(final int page, final int lastPage) {
        return translateToLocal("jer.page") + " " + (page + 1) + " " + translateToLocal("jer.of") + " " + (lastPage + 1);
    }
    
    public static boolean canTranslate(final String key) {
        return I18n.func_94522_b(key);
    }
    
    public static String tryDimensionTranslate(String dimension) {
        if (canTranslate("jer.dim." + dimension)) {
            dimension = "jer.dim." + dimension;
        }
        return translateToLocal(dimension);
    }
}
