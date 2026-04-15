// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal.chat;

import net.minecraft.client.gui.ChatLine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.Collection;
import java.util.ArrayList;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.internal.Chat;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketDeleteMessage implements IPacket
{
    public Chat.ChatFingerprint print;
    
    public PacketDeleteMessage withPrint(final Chat.ChatFingerprint print) {
        this.print = print;
        return this;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_179237_a(this.print.serializeNBT());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.print = new Chat.ChatFingerprint(nbt);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        new ArrayList(Chat.FingerprintedChatLine.getChatLines()).stream().filter(l -> l instanceof Chat.FingerprintedChatLine).map(Chat.FingerprintedChatLine.class::cast).filter(l -> l.isThisLine(this.print)).forEach(Chat.FingerprintedChatLine::deleteChatLine);
    }
    
    static {
        IPacket.handle(PacketDeleteMessage.class, PacketDeleteMessage::new);
    }
}
