// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.net;

import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class MessageBase implements IMessage
{
    MessageBase() {
    }
    
    public abstract NetworkWrapper getWrapper();
    
    public final void toBytes(final ByteBuf buf) {
        this.writeData(new DataOut(buf));
    }
    
    public final void fromBytes(final ByteBuf buf) {
        this.readData(new DataIn(buf));
    }
    
    public void writeData(final DataOut data) {
    }
    
    public void readData(final DataIn data) {
    }
}
