// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.config;

import io.netty.buffer.ByteBuf;

public interface IEnumSerializer<T extends Enum<T>>
{
    void serialize(final T p0, final ByteBuf p1);
    
    T deserialize(final ByteBuf p0);
}
