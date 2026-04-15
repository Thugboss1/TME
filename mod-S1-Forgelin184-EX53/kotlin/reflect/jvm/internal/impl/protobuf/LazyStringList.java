// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

public interface LazyStringList extends ProtocolStringList
{
    ByteString getByteString(final int p0);
    
    void add(final ByteString p0);
    
    List<?> getUnderlyingElements();
    
    LazyStringList getUnmodifiableView();
}
