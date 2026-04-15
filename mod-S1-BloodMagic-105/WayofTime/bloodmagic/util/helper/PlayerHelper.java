// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.helper;

import com.google.common.collect.Lists;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.UsernameCache;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayer;
import java.util.UUID;
import java.util.ArrayList;

public class PlayerHelper
{
    private static final ArrayList<String> knownFakePlayers;
    
    public static EntityPlayer getPlayerFromId(final UUID uuid) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT) {
            return null;
        }
        return (EntityPlayer)FMLCommonHandler.instance().getMinecraftServerInstance().func_184103_al().func_177451_a(uuid);
    }
    
    public static EntityPlayer getPlayerFromUUID(final UUID uuid) {
        return getPlayerFromId(uuid);
    }
    
    public static UUID getUUIDFromPlayer(final EntityPlayer player) {
        return player.func_146103_bH().getId();
    }
    
    public static String getUsernameFromUUID(final UUID uuid) {
        return UsernameCache.getLastKnownUsername(uuid);
    }
    
    public static boolean isFakePlayer(final EntityPlayer player) {
        return player instanceof FakePlayer || (player != null && PlayerHelper.knownFakePlayers.contains(player.getClass().getCanonicalName()));
    }
    
    static {
        knownFakePlayers = Lists.newArrayList();
    }
}
