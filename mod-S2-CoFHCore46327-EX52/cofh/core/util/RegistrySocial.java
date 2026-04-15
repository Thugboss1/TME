// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util;

import java.util.LinkedList;
import java.util.Iterator;
import cofh.core.network.PacketBase;
import cofh.core.network.PacketHandler;
import cofh.core.network.PacketSocial;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Locale;
import com.mojang.authlib.GameProfile;
import java.io.File;
import cofh.core.init.CoreProps;
import java.util.List;
import net.minecraftforge.common.config.Configuration;

public class RegistrySocial
{
    public static Configuration friendConf;
    public static List<String> clientPlayerFriends;
    
    public static void initialize() {
        (RegistrySocial.friendConf = new Configuration(new File(CoreProps.configDir, "/cofh/core/friends.cfg"))).load();
    }
    
    public static synchronized boolean addFriend(final GameProfile owner, final String friendName) {
        if (owner == null || friendName == null) {
            return false;
        }
        RegistrySocial.friendConf.get(owner.getId().toString(), friendName.toLowerCase(Locale.US), 1);
        RegistrySocial.friendConf.save();
        return true;
    }
    
    public static synchronized boolean removeFriend(final GameProfile owner, String friendName) {
        if (owner == null || friendName == null) {
            return false;
        }
        final String id = owner.getId().toString();
        friendName = friendName.toLowerCase(Locale.US);
        if (RegistrySocial.friendConf.hasCategory(id) && RegistrySocial.friendConf.getCategory(id).containsKey(friendName)) {
            RegistrySocial.friendConf.getCategory(id).remove((Object)friendName);
            RegistrySocial.friendConf.save();
            return true;
        }
        return false;
    }
    
    public static boolean playerHasAccess(final String playerName, final GameProfile owner) {
        if (owner == null || playerName == null) {
            return false;
        }
        if (playerName.equals(owner.getName())) {
            return true;
        }
        final String id = owner.getId().toString();
        return RegistrySocial.friendConf.hasCategory(id) && RegistrySocial.friendConf.getCategory(id).containsKey(playerName.toLowerCase(Locale.US));
    }
    
    public static synchronized void sendFriendsToPlayer(final EntityPlayerMP thePlayer) {
        final PacketSocial aPacket = new PacketSocial();
        aPacket.addByte(PacketSocial.PacketTypes.FRIEND_LIST.ordinal());
        final String id = thePlayer.func_146103_bH().getId().toString();
        aPacket.addInt(RegistrySocial.friendConf.getCategory(id).keySet().size());
        for (final String theName : RegistrySocial.friendConf.getCategory(id).keySet()) {
            aPacket.addString(theName);
        }
        PacketHandler.sendTo(aPacket, thePlayer);
    }
    
    static {
        RegistrySocial.clientPlayerFriends = new LinkedList<String>();
    }
}
