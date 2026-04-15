// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal.chat;

import net.minecraft.client.gui.ChatLine;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.List;
import net.minecraft.client.Minecraft;
import java.util.function.Function;
import java.util.ArrayList;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import com.zeitheron.hammercore.internal.Chat;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketEditMessage implements IPacket
{
    public Chat.ChatFingerprint print;
    public ITextComponent text;
    
    public PacketEditMessage withText(final ITextComponent text) {
        this.text = text;
        return this;
    }
    
    public PacketEditMessage withPrint(final Chat.ChatFingerprint print) {
        this.print = print;
        return this;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_179237_a(this.print.serializeNBT());
        nbt.func_74773_a("Text", ITextComponent.Serializer.func_150696_a(this.text).getBytes());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.print = new Chat.ChatFingerprint(nbt);
        this.text = ITextComponent.Serializer.func_150699_a(new String(nbt.func_74770_j("Text")));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        final List<Chat.FingerprintedChatLine> edited = new ArrayList<Chat.FingerprintedChatLine>();
        Chat.FingerprintedChatLine.getChatLines().stream().filter(l -> l instanceof Chat.FingerprintedChatLine).map((Function<? super Object, ?>)Chat.FingerprintedChatLine.class::cast).filter(l -> l.isThisLine(this.print)).forEach(l -> {
            l.setLineComponent(this.text);
            edited.add(l);
            return;
        });
        if (edited.isEmpty()) {
            new Chat.FingerprintedChatLine(Minecraft.func_71410_x().field_71456_v.func_73834_c(), this.text, this.print).add();
        }
    }
    
    static {
        IPacket.handle(PacketEditMessage.class, PacketEditMessage::new);
    }
}
