// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.machine;

import javax.annotation.Nullable;

public enum IOType
{
    INPUT, 
    OUTPUT;
    
    @Nullable
    public static IOType getByString(final String name) {
        for (final IOType val : values()) {
            if (val.name().equalsIgnoreCase(name)) {
                return val;
            }
        }
        return null;
    }
}
