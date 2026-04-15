// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.fpg.common.network.message;

import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageAlert implements IMessage
{
    private String name;
    private String desc;
    
    public MessageAlert() {
    }
    
    public MessageAlert(final String name, final String desc) {
        this.name = name;
        this.desc = desc;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getDesc() {
        return this.desc;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.name = ByteBufUtils.readUTF8String(buf);
        this.desc = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.name);
        ByteBufUtils.writeUTF8String(buf, this.desc);
    }
}
