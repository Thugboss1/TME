// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.util.format;

import net.minecraft.util.text.translation.I18n;

public interface ILocalizable
{
    String getTranslationKey();
    
    default String getLocalizedName() {
        return I18n.func_74838_a(this.getTranslationKey());
    }
}
