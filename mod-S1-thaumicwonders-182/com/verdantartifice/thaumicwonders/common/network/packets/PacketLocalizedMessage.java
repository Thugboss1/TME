// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.network.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketLocalizedMessage implements IMessage
{
    protected String translationKey;
    
    public PacketLocalizedMessage() {
        this.translationKey = "";
    }
    
    public PacketLocalizedMessage(final String key) {
        this.translationKey = key;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.translationKey = ByteBufUtils.readUTF8String(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeUTF8String(buf, this.translationKey);
    }
    
    public static class Handler implements IMessageHandler<PacketLocalizedMessage, IMessage>
    {
        public IMessage onMessage(final PacketLocalizedMessage message, final MessageContext ctx) {
            FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> this.handle(message, ctx));
            return null;
        }
        
        @SideOnly(Side.CLIENT)
        private void handle(final PacketLocalizedMessage message, final MessageContext ctx) {
            final EntityPlayer entityPlayer = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
            entityPlayer.func_146105_b((ITextComponent)new TextComponentString(TextFormatting.DARK_PURPLE + I18n.func_135052_a(message.translationKey, new Object[0])), true);
        }
    }
}
