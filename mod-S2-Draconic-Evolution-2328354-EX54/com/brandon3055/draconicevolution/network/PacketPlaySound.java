// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import net.minecraft.util.SoundEvent;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraft.util.SoundCategory;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import com.brandon3055.brandonscore.network.MessageHandlerWrapper;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketPlaySound implements IMessage
{
    public double x;
    public double y;
    public double z;
    public String sound;
    public String category;
    public float volume;
    public float pitch;
    public boolean distanceDelay;
    
    public PacketPlaySound() {
    }
    
    public PacketPlaySound(final double x, final double y, final double z, final String sound, final String category, final float volume, final float pitch, final boolean distanceDelay) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.sound = sound;
        this.category = category;
        this.volume = volume;
        this.pitch = pitch;
        this.distanceDelay = distanceDelay;
    }
    
    public void toBytes(final ByteBuf bytes) {
        bytes.writeFloat((float)this.x);
        bytes.writeFloat((float)this.y);
        bytes.writeFloat((float)this.z);
        ByteBufUtils.writeUTF8String(bytes, this.sound);
        ByteBufUtils.writeUTF8String(bytes, this.category);
        bytes.writeFloat(this.volume);
        bytes.writeFloat(this.pitch);
        bytes.writeBoolean(this.distanceDelay);
    }
    
    public void fromBytes(final ByteBuf bytes) {
        this.x = bytes.readFloat();
        this.y = bytes.readFloat();
        this.z = bytes.readFloat();
        this.sound = ByteBufUtils.readUTF8String(bytes);
        this.category = ByteBufUtils.readUTF8String(bytes);
        this.volume = bytes.readFloat();
        this.pitch = bytes.readFloat();
        this.distanceDelay = bytes.readBoolean();
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketPlaySound, IMessage>
    {
        public IMessage handleMessage(final PacketPlaySound message, final MessageContext ctx) {
            final SoundEvent event = DESoundHandler.getSound(message.sound);
            final SoundCategory category = SoundCategory.func_187950_a(message.category);
            if (event != null) {
                BrandonsCore.proxy.getClientWorld().func_184134_a(message.x, message.y, message.z, event, category, message.volume, message.pitch, message.distanceDelay);
            }
            else {
                LogHelper.error("Unable to find sound in vanilla or DE's sound events [%s]", message.sound);
            }
            return null;
        }
    }
}
