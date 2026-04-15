// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.lang;

import net.minecraft.client.resources.I18n;
import thaumicenergistics.api.IThELangKey;

public class ThELangKey implements IThELangKey
{
    private String key;
    
    protected ThELangKey(final String key) {
        this.key = key;
    }
    
    @Override
    public String getUnlocalizedKey() {
        return this.key;
    }
    
    @Override
    public String getLocalizedKey(final Object... args) {
        if (I18n.func_188566_a(this.getUnlocalizedKey())) {
            return I18n.func_135052_a(this.getUnlocalizedKey(), args);
        }
        return this.getUnlocalizedKey();
    }
}
