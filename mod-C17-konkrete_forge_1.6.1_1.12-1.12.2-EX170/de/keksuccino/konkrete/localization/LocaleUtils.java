// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.localization;

import java.util.Iterator;
import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.client.resources.Locale;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.client.resources.I18n;

public class LocaleUtils
{
    public static String getKeyForString(final String s) {
        try {
            final Field f = ObfuscationReflectionHelper.findField((Class)I18n.class, "field_135054_a");
            final Locale l = (Locale)f.get(I18n.class);
            final Field f2 = ObfuscationReflectionHelper.findField((Class)Locale.class, "field_135032_a");
            final Map<String, String> properties = (Map<String, String>)f2.get(l);
            for (final Map.Entry<String, String> m : properties.entrySet()) {
                if (m.getValue().equals(s)) {
                    return m.getKey();
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
