// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

public class UnlistedBooleanProperty extends UnlistedPropertyBase<Boolean>
{
    public UnlistedBooleanProperty(final String name) {
        super(name);
    }
    
    public Class<Boolean> getType() {
        return Boolean.class;
    }
    
    public String valueToString(final Boolean value) {
        return value.toString();
    }
}
