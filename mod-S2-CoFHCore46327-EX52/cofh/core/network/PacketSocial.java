// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.entity.player.EntityPlayerMP;
import cofh.CoFHCore;
import java.util.Collections;
import cofh.core.util.RegistrySocial;
import java.util.LinkedList;
import net.minecraft.entity.player.EntityPlayer;

public class PacketSocial extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket(PacketSocial.class);
    }
    
    @Override
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        switch (PacketTypes.values()[this.getByte()]) {
            case FRIEND_LIST: {
                final int size = this.getInt();
                RegistrySocial.clientPlayerFriends = new LinkedList<String>();
                for (int i = 0; i < size; ++i) {
                    RegistrySocial.clientPlayerFriends.add(this.getString());
                }
                Collections.sort(RegistrySocial.clientPlayerFriends);
                CoFHCore.proxy.updateFriendListGui();
                return;
            }
            case ADD_FRIEND: {
                RegistrySocial.addFriend(((EntityPlayerMP)player).func_146103_bH(), this.getString());
                RegistrySocial.sendFriendsToPlayer((EntityPlayerMP)player);
                return;
            }
            case REMOVE_FRIEND: {
                RegistrySocial.removeFriend(((EntityPlayerMP)player).func_146103_bH(), this.getString());
                RegistrySocial.sendFriendsToPlayer((EntityPlayerMP)player);
                break;
            }
        }
    }
    
    public enum PacketTypes
    {
        FRIEND_LIST, 
        ADD_FRIEND, 
        REMOVE_FRIEND;
    }
}
