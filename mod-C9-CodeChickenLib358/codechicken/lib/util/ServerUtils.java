// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.inventory.IContainerListener;
import java.util.function.BiConsumer;
import net.minecraft.inventory.Container;
import net.minecraft.util.text.ITextComponent;
import java.util.UUID;
import net.minecraft.server.management.PlayerProfileCache;
import java.util.Locale;
import com.mojang.authlib.GameProfile;
import net.minecraft.util.math.ChunkPos;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.server.MinecraftServer;

public class ServerUtils
{
    public static MinecraftServer mc() {
        return FMLCommonHandler.instance().getMinecraftServerInstance();
    }
    
    public static EntityPlayerMP getPlayer(final String playername) {
        return mc().func_184103_al().func_152612_a(playername);
    }
    
    public static List<EntityPlayerMP> getPlayers() {
        return mc().func_184103_al().func_181057_v();
    }
    
    public static ArrayList<EntityPlayer> getPlayersInDimension(final int dimension) {
        final ArrayList<EntityPlayer> players = new ArrayList<EntityPlayer>();
        for (final EntityPlayer p : getPlayers()) {
            if (p.field_71093_bK == dimension) {
                players.add(p);
            }
        }
        return players;
    }
    
    public static boolean isPlayerLoadingChunk(final EntityPlayerMP player, final ChunkPos chunk) {
        return player.func_71121_q().func_184164_w().func_152621_a(chunk.field_77276_a, chunk.field_77275_b);
    }
    
    public static GameProfile getGameProfile(String username) {
        final EntityPlayer player = (EntityPlayer)getPlayer(username);
        if (player != null) {
            return player.func_146103_bH();
        }
        username = username.toLowerCase(Locale.ROOT);
        final PlayerProfileCache.ProfileEntry cachedEntry = mc().func_152358_ax().field_152661_c.get(username);
        if (cachedEntry != null) {
            return cachedEntry.func_152668_a();
        }
        return mc().func_152358_ax().func_152655_a(username);
    }
    
    public static boolean isPlayerOP(final UUID uuid) {
        final GameProfile profile = mc().func_152358_ax().func_152652_a(uuid);
        return profile != null && mc().func_184103_al().func_152596_g(profile);
    }
    
    public static boolean isPlayerOP(final String username) {
        final GameProfile prof = getGameProfile(username);
        return prof != null && mc().func_184103_al().func_152596_g(prof);
    }
    
    public static boolean isPlayerOwner(final String username) {
        return mc().func_71264_H() && mc().func_71214_G().equalsIgnoreCase(username);
    }
    
    public static void sendChatToAll(final ITextComponent msg) {
        for (final EntityPlayer p : getPlayers()) {
            p.func_145747_a(msg);
        }
    }
    
    public static void openSMPContainer(final EntityPlayerMP player, final Container container, final BiConsumer<EntityPlayerMP, Integer> packetSender) {
        player.func_71117_bO();
        player.func_71128_l();
        packetSender.accept(player, player.field_71139_cq);
        player.field_71070_bA = container;
        player.field_71070_bA.field_75152_c = player.field_71139_cq;
        player.field_71070_bA.func_75132_a((IContainerListener)player);
    }
}
