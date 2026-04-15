// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.data;

import java.util.Map;
import java.util.List;

public interface IDataConverter<T>
{
    T fromBool(final boolean p0);
    
    T fromByte(final byte p0);
    
    T fromShort(final short p0);
    
    T fromInt(final int p0);
    
    T fromLong(final long p0);
    
    T fromFloat(final float p0);
    
    T fromDouble(final double p0);
    
    T fromString(final String p0);
    
    T fromList(final List<IData> p0);
    
    T fromMap(final Map<String, IData> p0);
    
    T fromByteArray(final byte[] p0);
    
    T fromIntArray(final int[] p0);
}
