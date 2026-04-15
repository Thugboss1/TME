// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.cbcore;

import net.minecraft.util.text.translation.I18n;

public class LangUtil
{
    public static LangUtil instance;
    public String prefix;
    
    public LangUtil(final String prefix) {
        this.prefix = prefix;
    }
    
    public String translate(String s, final Object... format) {
        if (this.prefix != null && !s.startsWith(this.prefix + ".")) {
            s = this.prefix + "." + s;
        }
        return I18n.func_74837_a(s, format);
    }
    
    public static String translateG(final String s, final Object... format) {
        return LangUtil.instance.translate(s, format);
    }
    
    static {
        LangUtil.instance = new LangUtil(null);
    }
}
