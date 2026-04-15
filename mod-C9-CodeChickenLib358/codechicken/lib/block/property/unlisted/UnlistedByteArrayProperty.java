// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import com.google.common.base.MoreObjects;

public class UnlistedByteArrayProperty extends UnlistedPropertyBase<byte[]>
{
    public UnlistedByteArrayProperty(final String name) {
        super(name);
    }
    
    public Class<byte[]> getType() {
        return byte[].class;
    }
    
    public String valueToString(final byte[] value) {
        final MoreObjects.ToStringHelper helper = MoreObjects.toStringHelper("ByteArray");
        if (value != null) {
            for (int i1 = 0; i1 < value.length; ++i1) {
                final byte j = value[i1];
                helper.add("Index:" + i1, (int)j);
            }
        }
        return helper.toString();
    }
}
