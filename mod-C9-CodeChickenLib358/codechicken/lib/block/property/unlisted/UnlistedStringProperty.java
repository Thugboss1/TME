// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

public class UnlistedStringProperty extends UnlistedPropertyBase<String>
{
    public UnlistedStringProperty(final String name) {
        super(name);
    }
    
    public Class<String> getType() {
        return String.class;
    }
    
    public String valueToString(final String value) {
        return value;
    }
}
