// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.util.text.translation.I18n;

public class LangProxy
{
    public final String namespace;
    
    public LangProxy(final String namespace) {
        this.namespace = namespace + ".";
    }
    
    public String translate(final String key) {
        return I18n.func_74838_a(this.namespace + key);
    }
    
    public String format(final String key, final Object... params) {
        return I18n.func_74837_a(this.namespace + key, params);
    }
}
