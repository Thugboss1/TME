// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import net.minecraftforge.common.property.IUnlistedProperty;

public abstract class UnlistedPropertyBase<V> implements IUnlistedProperty<V>
{
    protected final String name;
    
    public UnlistedPropertyBase(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isValid(final V value) {
        return true;
    }
}
