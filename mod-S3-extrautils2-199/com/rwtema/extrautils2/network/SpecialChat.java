// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.ExtraUtils2;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;

@NetworkHandler.XUPacket
public class SpecialChat extends XUPacketServerToClient
{
    static final int BASE_LINE_ID = -357962104;
    ITextComponent chat;
    int id;
    
    public SpecialChat() {
    }
    
    public SpecialChat(final ITextComponent chat, final int id) {
        this.chat = chat;
        this.id = id;
    }
    
    public static void sendChat(final EntityPlayer player, final ITextComponent chat) {
        sendChat(player, chat, -357962104);
    }
    
    public static void sendChat(final EntityPlayer player, final ITextComponent chat, final int id) {
        if (player.field_70170_p.field_72995_K) {
            ExtraUtils2.proxy.run(new ClientRunnable() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    final GuiNewChat chatGUI = Minecraft.func_71410_x().field_71456_v.func_146158_b();
                    if (chat == null) {
                        chatGUI.func_146242_c(id);
                    }
                    else {
                        chatGUI.func_146234_a(chat, id);
                    }
                }
            });
        }
        else {
            NetworkHandler.sendPacketToPlayer(new SpecialChat(chat, id), player);
        }
    }
    
    @Override
    public void writeData() throws Exception {
        this.writeInt(this.id);
        if (this.chat != null) {
            this.writeBoolean(false);
            this.writeChatComponent(this.chat);
        }
        else {
            this.writeBoolean(true);
        }
    }
    
    @Override
    public void readData(final EntityPlayer player) {
        this.id = this.readInt();
        if (this.readBoolean()) {
            this.chat = null;
        }
        else {
            this.chat = this.readChatComponent();
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Runnable doStuffClient() {
        return new Runnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                final GuiNewChat chatGUI = Minecraft.func_71410_x().field_71456_v.func_146158_b();
                if (SpecialChat.this.chat == null) {
                    chatGUI.func_146242_c(SpecialChat.this.id);
                }
                else {
                    chatGUI.func_146234_a(SpecialChat.this.chat, SpecialChat.this.id);
                }
            }
        };
    }
}
