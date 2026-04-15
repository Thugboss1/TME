// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

public class UnlistedByteProperty extends UnlistedPropertyBase<Byte>
{
    public UnlistedByteProperty(final String name) {
        super(name);
    }
    
    public Class<Byte> getType() {
        return Byte.class;
    }
    
    public String valueToString(final Byte value) {
        return value.toString();
    }
}
