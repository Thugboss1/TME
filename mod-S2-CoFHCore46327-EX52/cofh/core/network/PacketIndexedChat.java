// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.CoFHCore;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.util.text.ITextComponent;

public class PacketIndexedChat extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket(PacketIndexedChat.class);
    }
    
    public PacketIndexedChat() {
    }
    
    public PacketIndexedChat(final ITextComponent chat) {
    }
    
    public PacketIndexedChat(final ITextComponent chat, final int index) {
        this.addString(ChatHelper.toJSON(chat));
        this.addInt(index);
    }
    
    @Override
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void handleClientSide(final EntityPlayer player) {
        final String string = this.getString();
        final int offset = this.getInt();
        CoFHCore.proxy.addIndexedChatMessage(ChatHelper.fromJSON(string), offset);
    }
}
