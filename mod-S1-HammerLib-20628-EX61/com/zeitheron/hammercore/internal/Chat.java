// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal;

import net.minecraft.nbt.NBTBase;
import java.util.Random;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraft.client.gui.ChatLine;
import java.util.List;
import com.zeitheron.hammercore.net.internal.chat.PacketDeleteMessage;
import com.zeitheron.hammercore.net.internal.chat.PacketEditMessage;
import net.minecraft.server.MinecraftServer;
import com.zeitheron.hammercore.net.IPacket;
import com.zeitheron.hammercore.net.internal.chat.PacketSendMessage;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.function.Predicate;
import java.util.Objects;
import net.minecraft.util.text.ITextComponent;

public class Chat
{
    public static ChatFingerprint sendMessageAll(final ITextComponent text) {
        return sendMessageTo(Objects::nonNull, text);
    }
    
    public static void sendMessageAll(final ITextComponent text, final ChatFingerprint print) {
        sendMessageTo(Objects::nonNull, text, print);
    }
    
    public static void editMessageForAll(final ITextComponent text, final ChatFingerprint print) {
        editMessageFor(Objects::nonNull, text, print);
    }
    
    public static void deleteMessageForAll(final ChatFingerprint print) {
        deleteMessageFor(Objects::nonNull, print);
    }
    
    public static ChatFingerprint sendMessageTo(final Predicate<EntityPlayerMP> player, final ITextComponent text) {
        final ChatFingerprint print = new ChatFingerprint();
        sendMessageTo(player, text, print);
        return print;
    }
    
    public static void sendMessageTo(final Predicate<EntityPlayerMP> player, final ITextComponent text, final ChatFingerprint print) {
        final MinecraftServer mcs = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (mcs != null) {
            mcs.func_184103_al().func_181057_v().stream().filter(player).forEach(mp -> HCNet.INSTANCE.sendTo(new PacketSendMessage().withPrint(print).withText(text), mp));
        }
    }
    
    public static void editMessageFor(final Predicate<EntityPlayerMP> player, final ITextComponent text, final ChatFingerprint print) {
        final MinecraftServer mcs = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (mcs != null) {
            mcs.func_184103_al().func_181057_v().stream().filter(player).forEach(mp -> HCNet.INSTANCE.sendTo(new PacketEditMessage().withPrint(print).withText(text), mp));
        }
    }
    
    public static void deleteMessageFor(final Predicate<EntityPlayerMP> player, final ChatFingerprint print) {
        final MinecraftServer mcs = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (mcs != null) {
            mcs.func_184103_al().func_181057_v().stream().filter(player).forEach(mp -> HCNet.INSTANCE.sendTo(new PacketDeleteMessage().withPrint(print), mp));
        }
    }
    
    public static ChatFingerprint sendMessageTo(final EntityPlayerMP player, final ITextComponent text) {
        final ChatFingerprint print = new ChatFingerprint();
        HCNet.INSTANCE.sendTo(new PacketSendMessage().withPrint(print).withText(text), player);
        return print;
    }
    
    public static void editMessageFor(final EntityPlayerMP player, final ITextComponent text, final ChatFingerprint print) {
        HCNet.INSTANCE.sendTo(new PacketEditMessage().withPrint(print).withText(text), player);
    }
    
    public static void deleteMessageFor(final EntityPlayerMP player, final ChatFingerprint print) {
        HCNet.INSTANCE.sendTo(new PacketDeleteMessage().withPrint(print), player);
    }
    
    @SideOnly(Side.CLIENT)
    public static void printNoSpam_client(final long id, final ITextComponent line) {
        final ChatFingerprint fp = new ChatFingerprint(id);
        final List<FingerprintedChatLine> rem = FingerprintedChatLine.getChatLines().stream().filter(l -> l instanceof FingerprintedChatLine).map(l -> l).filter(l -> l.print.equals(fp)).collect((Collector<? super Object, ?, List<FingerprintedChatLine>>)Collectors.toList());
        FingerprintedChatLine.getChatLines().removeAll(rem);
        Minecraft.func_71410_x().field_71456_v.func_146158_b().field_146253_i.removeAll(rem);
        new PacketEditMessage().withPrint(fp).withText(line).executeOnClient(null);
    }
    
    public static class ChatFingerprint implements INBTSerializable<NBTTagCompound>
    {
        private static final Random RNG;
        public long l;
        
        public ChatFingerprint(final long l) {
            this.l = l;
        }
        
        public ChatFingerprint(final NBTTagCompound nbt) {
            this.deserializeNBT(nbt);
        }
        
        public ChatFingerprint() {
            this.l = ChatFingerprint.RNG.nextLong();
        }
        
        public NBTTagCompound serializeNBT() {
            final NBTTagCompound nbt = new NBTTagCompound();
            nbt.func_74772_a("N", this.l);
            return nbt;
        }
        
        public void deserializeNBT(final NBTTagCompound nbt) {
            this.l = nbt.func_74763_f("N");
        }
        
        @Override
        public boolean equals(final Object obj) {
            return obj instanceof ChatFingerprint && ((ChatFingerprint)obj).l == this.l;
        }
        
        static {
            RNG = new Random();
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static class FingerprintedChatLine extends ChatLine
    {
        public final ChatFingerprint print;
        public ITextComponent lineComponent;
        
        public FingerprintedChatLine(final int updateCounterCreatedIn, final ITextComponent lineStringIn, final ChatFingerprint print) {
            super(updateCounterCreatedIn, lineStringIn, 0);
            this.lineComponent = lineStringIn;
            this.print = print;
        }
        
        public boolean isThisLine(final ChatFingerprint print) {
            return Objects.equals(print, this.print);
        }
        
        public ITextComponent func_151461_a() {
            return this.lineComponent;
        }
        
        public void setLineComponent(final ITextComponent lineComponent) {
            this.lineComponent = lineComponent;
        }
        
        @SideOnly(Side.CLIENT)
        public static List<ChatLine> getChatLines() {
            return Minecraft.func_71410_x().field_71456_v.func_146158_b().field_146252_h;
        }
        
        @SideOnly(Side.CLIENT)
        public static void deleteChatLine(final ChatLine line) {
            Minecraft.func_71410_x().field_71456_v.func_146158_b().field_146253_i.remove(line);
            getChatLines().remove(line);
        }
        
        @SideOnly(Side.CLIENT)
        public void add() {
            getChatLines().add(0, this);
            Minecraft.func_71410_x().field_71456_v.func_146158_b().field_146253_i.add(0, this);
        }
    }
}
