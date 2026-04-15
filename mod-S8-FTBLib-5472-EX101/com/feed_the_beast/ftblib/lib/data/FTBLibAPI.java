// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import java.util.UUID;
import com.feed_the_beast.ftblib.net.MessageCloseGui;
import java.util.Objects;
import com.feed_the_beast.ftblib.lib.config.ConfigValueProvider;
import com.feed_the_beast.ftblib.lib.config.ConfigNull;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import com.feed_the_beast.ftblib.net.MessageEditConfig;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentString;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.lib.util.text_components.Notification;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.FTBLibNotifications;
import com.feed_the_beast.ftblib.net.MessageSyncData;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.FTBLibConfig;
import com.feed_the_beast.ftblib.events.IReloadHandler;
import java.util.Map;
import com.feed_the_beast.ftblib.FTBLibCommon;
import java.util.Collection;
import com.feed_the_beast.ftblib.events.ServerReloadEvent;
import java.util.HashSet;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.EnumReloadType;
import net.minecraft.command.ICommandSender;

public class FTBLibAPI
{
    public static void reloadServer(final Universe universe, final ICommandSender sender, final EnumReloadType type, final ResourceLocation id) {
        final long ms = System.currentTimeMillis();
        universe.clearCache();
        final HashSet<ResourceLocation> failed = new HashSet<ResourceLocation>();
        final ServerReloadEvent event = new ServerReloadEvent(universe, sender, type, id, failed);
        for (final Map.Entry<ResourceLocation, IReloadHandler> entry : FTBLibCommon.RELOAD_IDS.entrySet()) {
            try {
                if (!event.reload(entry.getKey()) || entry.getValue().onReload(event)) {
                    continue;
                }
                event.failedToReload(entry.getKey());
            }
            catch (final Exception ex) {
                event.failedToReload(entry.getKey());
                if (!FTBLibConfig.debugging.print_more_errors) {
                    continue;
                }
                ex.printStackTrace();
            }
        }
        event.post();
        for (final EntityPlayerMP player : universe.server.func_184103_al().func_181057_v()) {
            final ForgePlayer p = universe.getPlayer((ICommandSender)player);
            new MessageSyncData(false, player, p).sendTo(player);
        }
        final String millis = System.currentTimeMillis() - ms + "ms";
        if (type == EnumReloadType.RELOAD_COMMAND) {
            for (final EntityPlayerMP player2 : universe.server.func_184103_al().func_181057_v()) {
                final Notification notification = Notification.of(FTBLibNotifications.RELOAD_SERVER, new ITextComponent[0]);
                notification.addLine(FTBLib.lang((ICommandSender)player2, "ftblib.lang.reload_server", millis));
                if (event.isClientReloadRequired()) {
                    notification.addLine(FTBLib.lang((ICommandSender)player2, "ftblib.lang.reload_client", StringUtils.color((ITextComponent)new TextComponentString("F3 + T"), TextFormatting.GOLD)));
                }
                if (!failed.isEmpty()) {
                    notification.addLine(StringUtils.color(FTBLib.lang((ICommandSender)player2, "ftblib.lang.reload_failed", new Object[0]), TextFormatting.RED));
                    FTBLib.LOGGER.warn("These IDs failed to reload:");
                    for (final ResourceLocation f : failed) {
                        notification.addLine(StringUtils.color((ITextComponent)new TextComponentString(f.toString()), TextFormatting.RED));
                        FTBLib.LOGGER.warn("- " + f);
                    }
                }
                notification.setImportant(true);
                notification.setTimer(Ticks.SECOND.x(7L));
                notification.send(universe.server, (EntityPlayer)player2);
            }
        }
        universe.server.func_193031_aM();
        FTBLib.LOGGER.info("Reloaded server in " + millis);
    }
    
    public static void editServerConfig(final EntityPlayerMP player, final ConfigGroup group, final IConfigCallback callback) {
        FTBLibCommon.TEMP_SERVER_CONFIG.put(player.func_146103_bH().getId(), new FTBLibCommon.EditingConfig(group, callback));
        new MessageEditConfig(group).sendTo(player);
    }
    
    public static ConfigValue createConfigValueFromId(final String id) {
        if (id.isEmpty()) {
            return ConfigNull.INSTANCE;
        }
        final ConfigValueProvider provider = FTBLibCommon.CONFIG_VALUE_PROVIDERS.get(id);
        Objects.requireNonNull(provider, "Unknown Config ID: " + id);
        final ConfigValue value = provider.get();
        return (value == null || value.isNull()) ? ConfigNull.INSTANCE : value;
    }
    
    public static void sendCloseGuiPacket(final EntityPlayerMP player) {
        new MessageCloseGui().sendTo(player);
    }
    
    public static boolean arePlayersInSameTeam(final UUID player1, final UUID player2) {
        if (!Universe.loaded()) {
            return false;
        }
        if (player1 == player2 || player1.equals(player2)) {
            return true;
        }
        final ForgePlayer p1 = Universe.get().getPlayer(player1);
        if (p1 == null || !p1.hasTeam()) {
            return false;
        }
        final ForgePlayer p2 = Universe.get().getPlayer(player2);
        return p2 != null && p2.hasTeam() && p1.team.equalsTeam(p2.team);
    }
    
    public static boolean isPlayerInTeam(final UUID player, final String team) {
        if (!Universe.loaded()) {
            return false;
        }
        final ForgePlayer p = Universe.get().getPlayer(player);
        return p != null && (p.hasTeam() ? p.team.getId().equals(team) : team.isEmpty());
    }
    
    public static boolean isPlayerInTeam(final UUID player, final int team) {
        if (!Universe.loaded()) {
            return false;
        }
        final ForgePlayer p = Universe.get().getPlayer(player);
        return p != null && (p.hasTeam() ? (p.team.getUID() == team) : (team == 0));
    }
    
    public static String getTeam(final UUID player) {
        if (!Universe.loaded()) {
            return "";
        }
        final ForgePlayer p = Universe.get().getPlayer(player);
        return (p == null) ? "" : p.team.getId();
    }
    
    public static short getTeamID(final UUID player) {
        if (!Universe.loaded()) {
            return 0;
        }
        final ForgePlayer p = Universe.get().getPlayer(player);
        return (short)((p == null) ? 0 : p.team.getUID());
    }
}
