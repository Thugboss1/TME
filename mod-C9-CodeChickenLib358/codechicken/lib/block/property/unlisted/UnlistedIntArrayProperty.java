// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.block.property.unlisted;

import com.google.common.base.MoreObjects;

public class UnlistedIntArrayProperty extends UnlistedPropertyBase<int[]>
{
    public UnlistedIntArrayProperty(final String name) {
        super(name);
    }
    
    public Class<int[]> getType() {
        return int[].class;
    }
    
    public String valueToString(final int[] value) {
        final MoreObjects.ToStringHelper helper = MoreObjects.toStringHelper("IntArray");
        if (value != null) {
            for (int i1 = 0; i1 < value.length; ++i1) {
                final int j = value[i1];
                helper.add("Index:" + i1, j);
            }
        }
        return helper.toString();
    }
}
