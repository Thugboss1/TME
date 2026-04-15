// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import com.zeitheron.hammercore.lib.zlib.utils.Threading;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import java.io.InputStream;

public interface ITransportAcceptor
{
    void read(final InputStream p0, final int p1);
    
    default void setInitialContext(final Side side, final PacketContext ctx) {
    }
    
    default void onTransmissionComplete(final Side side, final PacketContext ctx) {
    }
    
    default boolean executeOnMainThread() {
        return Threading.isMainThreaded(this.getClass());
    }
}
