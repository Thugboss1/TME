// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump.types;

public class DumpZenType extends DumpClassBase
{
    private transient Class<?> clazz;
    
    public DumpZenType(final Class<?> clazz, final String zsAliasPath) {
        super(clazz.getCanonicalName(), zsAliasPath);
        this.clazz = clazz;
    }
    
    public Class<?> getClazz() {
        return this.clazz;
    }
}
