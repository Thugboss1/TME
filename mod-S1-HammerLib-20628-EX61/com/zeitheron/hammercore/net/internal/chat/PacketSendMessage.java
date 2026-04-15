// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal.chat;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import com.zeitheron.hammercore.utils.UTF8Strings;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import com.zeitheron.hammercore.internal.Chat;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketSendMessage implements IPacket
{
    public Chat.ChatFingerprint print;
    public ITextComponent text;
    
    public PacketSendMessage withText(final ITextComponent text) {
        this.text = text;
        return this;
    }
    
    public PacketSendMessage withPrint(final Chat.ChatFingerprint print) {
        this.print = print;
        return this;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_179237_a(this.print.serializeNBT());
        nbt.func_74773_a("Text", UTF8Strings.utf8Bytes(ITextComponent.Serializer.func_150696_a(this.text)));
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.print = new Chat.ChatFingerprint(nbt);
        this.text = ITextComponent.Serializer.func_150699_a(UTF8Strings.utf8Str(nbt.func_74770_j("Text")));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        new Chat.FingerprintedChatLine(Minecraft.func_71410_x().field_71456_v.func_73834_c(), this.text, this.print).add();
    }
    
    static {
        IPacket.handle(PacketSendMessage.class, PacketSendMessage::new);
    }
}
