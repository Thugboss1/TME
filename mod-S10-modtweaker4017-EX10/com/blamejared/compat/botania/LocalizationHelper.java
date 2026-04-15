// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania;

import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.client.resources.Locale;
import net.minecraft.client.resources.I18n;

public class LocalizationHelper
{
    public static void setLocale(final String unlocalized, final String localized) {
        try {
            final Field locale = I18n.class.getDeclaredField("i18nLocale");
            locale.setAccessible(true);
            final Locale loc = (Locale)locale.get(null);
            final Field propMap = loc.getClass().getDeclaredField("properties");
            propMap.setAccessible(true);
            final Map<String, String> map = (Map<String, String>)propMap.get(loc);
            map.put(unlocalized, localized);
        }
        catch (final Exception ex) {}
    }
}
