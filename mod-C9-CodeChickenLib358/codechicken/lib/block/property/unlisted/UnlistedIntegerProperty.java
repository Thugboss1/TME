// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

public class UnlistedIntegerProperty extends UnlistedPropertyBase<Integer>
{
    public UnlistedIntegerProperty(final String name) {
        super(name);
    }
    
    public Class<Integer> getType() {
        return Integer.class;
    }
    
    public String valueToString(final Integer value) {
        return value.toString();
    }
}
