// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import com.feed_the_beast.ftblib.events.player.ForgePlayerConfigSavedEvent;
import com.feed_the_beast.ftblib.lib.config.RankConfigAPI;
import com.feed_the_beast.ftblib.lib.config.ConfigValue;
import net.minecraftforge.server.permission.context.WorldContext;
import net.minecraftforge.server.permission.context.PlayerContext;
import net.minecraftforge.server.permission.PermissionAPI;
import net.minecraftforge.server.permission.context.IContext;
import java.io.OutputStream;
import java.io.FileOutputStream;
import net.minecraft.entity.Entity;
import java.io.InputStream;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.FileInputStream;
import java.io.File;
import com.feed_the_beast.ftblib.events.player.ForgePlayerConfigEvent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.stats.StatisticsManagerServer;
import com.feed_the_beast.ftblib.events.player.ForgePlayerLoggedOutEvent;
import net.minecraft.util.text.event.HoverEvent;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.events.team.ForgeTeamPlayerJoinedEvent;
import com.feed_the_beast.ftblib.events.team.ForgeTeamCreatedEvent;
import com.feed_the_beast.ftblib.events.player.ForgePlayerLoggedInEvent;
import com.feed_the_beast.ftblib.net.MessageSyncData;
import com.feed_the_beast.ftblib.lib.EnumTeamColor;
import com.feed_the_beast.ftblib.lib.icon.PlayerHeadIcon;
import com.feed_the_beast.ftblib.FTBLibConfig;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import com.feed_the_beast.ftblib.lib.util.misc.EnumPrivacyLevel;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import javax.annotation.Nullable;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.FTBLib;
import net.minecraft.command.ICommandSender;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTBase;
import java.util.UUID;
import java.util.function.Consumer;
import com.feed_the_beast.ftblib.events.player.ForgePlayerDataEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.common.util.FakePlayer;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;

public class ForgePlayer implements INBTSerializable<NBTTagCompound>, Comparable<ForgePlayer>, IConfigCallback
{
    private static FakePlayer playerForStats;
    public GameProfile profile;
    private final NBTDataStorage dataStorage;
    public ForgeTeam team;
    private boolean hideTeamNotification;
    public NBTTagCompound cachedPlayerNBT;
    private ConfigGroup cachedConfig;
    public long lastTimeSeen;
    public boolean needsSaving;
    public EntityPlayerMP tempPlayer;
    
    public ForgePlayer(final Universe u, final GameProfile p) {
        this.profile = p;
        this.dataStorage = new NBTDataStorage();
        this.team = u.getTeam("");
        this.hideTeamNotification = false;
        new ForgePlayerDataEvent(this, this.dataStorage).post();
        this.needsSaving = false;
    }
    
    public ForgePlayer(final Universe u, final UUID id, final String name) {
        this(u, new GameProfile(id, name));
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        nbt.func_74757_a("HideTeamNotification", this.hideTeamNotification);
        nbt.func_74772_a("LastTimeSeen", this.lastTimeSeen);
        nbt.func_74782_a("Data", (NBTBase)this.dataStorage.serializeNBT());
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.hideTeamNotification = nbt.func_74767_n("HideTeamNotification");
        this.lastTimeSeen = nbt.func_74763_f("LastTimeSeen");
        this.dataStorage.deserializeNBT(nbt.func_74775_l("Data"));
    }
    
    public void clearCache() {
        this.cachedPlayerNBT = null;
        this.cachedConfig = null;
        this.dataStorage.clearCache();
    }
    
    public void markDirty() {
        this.needsSaving = true;
        this.team.universe.checkSaving = true;
    }
    
    public boolean hasTeam() {
        return this.team.isValid();
    }
    
    public GameProfile getProfile() {
        return this.profile;
    }
    
    public final UUID getId() {
        return this.profile.getId();
    }
    
    public final String getName() {
        return this.profile.getName();
    }
    
    public final String getDisplayNameString() {
        if (this.isOnline()) {
            try {
                return this.getPlayer().getDisplayNameString();
            }
            catch (final Exception ex) {}
        }
        return this.getName();
    }
    
    public final ITextComponent getDisplayName() {
        if (this.isOnline()) {
            try {
                return this.getPlayer().func_145748_c_();
            }
            catch (final Exception ex) {}
        }
        return (ITextComponent)new TextComponentString(this.getName());
    }
    
    public EntityPlayerMP getCommandPlayer(final ICommandSender sender) throws CommandException {
        if (!this.isOnline()) {
            throw FTBLib.error(sender, "player_must_be_online", new Object[0]);
        }
        return this.getPlayer();
    }
    
    public NBTDataStorage getData() {
        return this.dataStorage;
    }
    
    public boolean equalsPlayer(@Nullable final ForgePlayer player) {
        return player == this || (player != null && this.getId().equals(player.getId()));
    }
    
    public boolean equalsPlayer(@Nullable final ICommandSender player) {
        return player instanceof EntityPlayerMP && ((EntityPlayerMP)player).func_110124_au().equals(this.getId());
    }
    
    public final int compareTo(final ForgePlayer o) {
        return StringUtils.IGNORE_CASE_COMPARATOR.compare(this.getDisplayNameString(), o.getDisplayNameString());
    }
    
    @Override
    public final String toString() {
        return this.getName();
    }
    
    @Override
    public final int hashCode() {
        return this.getId().hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof ForgePlayer && this.equalsPlayer((ForgePlayer)o));
    }
    
    public boolean canInteract(@Nullable final ForgePlayer owner, final EnumPrivacyLevel level) {
        return level == EnumPrivacyLevel.PUBLIC || owner == null || owner.equalsPlayer(this) || (level != EnumPrivacyLevel.PRIVATE && level == EnumPrivacyLevel.TEAM && owner.team.isAlly(this));
    }
    
    public boolean isOnline() {
        return this.getNullablePlayer() != null;
    }
    
    @Nullable
    public EntityPlayerMP getNullablePlayer() {
        if (this.tempPlayer != null) {
            return this.tempPlayer;
        }
        return this.team.universe.server.func_184103_al().func_177451_a(this.getId());
    }
    
    public EntityPlayerMP getPlayer() {
        final EntityPlayerMP p = this.getNullablePlayer();
        if (p == null) {
            throw new NullPointerException(this.getName() + " is not online!");
        }
        return p;
    }
    
    public boolean isFake() {
        return this.tempPlayer instanceof FakePlayer;
    }
    
    public boolean isOP() {
        return ServerUtils.isOP(this.team.universe.server, this.getProfile());
    }
    
    void onLoggedIn(final EntityPlayerMP player, final Universe universe, final boolean firstLogin) {
        this.tempPlayer = player;
        boolean sendTeamJoinEvent = false;
        boolean sendTeamCreatedEvent = false;
        Label_0308: {
            if (firstLogin) {
                if (!FTBLibConfig.teams.disable_teams) {
                    if (player.field_71133_b.func_71264_H()) {
                        if (!FTBLibConfig.teams.autocreate_sp) {
                            break Label_0308;
                        }
                    }
                    else if (!FTBLibConfig.teams.autocreate_mp) {
                        break Label_0308;
                    }
                }
                if (player.field_71133_b.func_71264_H()) {
                    this.team = universe.getTeam("singleplayer");
                    if (!this.team.isValid()) {
                        (this.team = new ForgeTeam(universe, (short)2, "singleplayer", TeamType.SERVER)).setFreeToJoin(true);
                        universe.addTeam(this.team);
                        this.team.setTitle(this.getName());
                        this.team.setIcon(new PlayerHeadIcon(this.getId()).toString());
                        this.team.setColor(EnumTeamColor.NAME_MAP.getRandom(universe.world.field_73012_v));
                        this.team.markDirty();
                        sendTeamCreatedEvent = true;
                    }
                    sendTeamJoinEvent = true;
                }
                else {
                    String id = this.getName().toLowerCase();
                    if (universe.getTeam(id).isValid()) {
                        id = StringUtils.fromUUID(this.getId());
                    }
                    if (!universe.getTeam(id).isValid()) {
                        this.team = new ForgeTeam(universe, universe.generateTeamUID((short)0), id, TeamType.PLAYER);
                        this.team.owner = this;
                        universe.addTeam(this.team);
                        this.team.setColor(EnumTeamColor.NAME_MAP.getRandom(universe.world.field_73012_v));
                        this.team.markDirty();
                        sendTeamCreatedEvent = true;
                        sendTeamJoinEvent = true;
                    }
                }
            }
        }
        if (!this.isFake()) {
            this.lastTimeSeen = universe.ticks.ticks();
            new MessageSyncData(true, player, this).sendTo(player);
        }
        new ForgePlayerLoggedInEvent(this).post();
        if (sendTeamCreatedEvent) {
            new ForgeTeamCreatedEvent(this.team).post();
        }
        if (sendTeamJoinEvent) {
            final ForgeTeamPlayerJoinedEvent event = new ForgeTeamPlayerJoinedEvent(this);
            event.post();
            if (event.getDisplayGui() != null) {
                event.getDisplayGui().run();
            }
        }
        if (!this.hideTeamNotification() && !this.hasTeam()) {
            final ITextComponent b1 = FTBLib.lang((ICommandSender)player, "click_here", new Object[0]);
            b1.func_150256_b().func_150238_a(TextFormatting.GOLD);
            b1.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/ftblib_simulate_button custom:ftblib:my_team_gui"));
            b1.func_150256_b().func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, FTBLib.lang((ICommandSender)player, "sidebar_button.ftblib.my_team", new Object[0])));
            final ITextComponent b2 = FTBLib.lang((ICommandSender)player, "click_here", new Object[0]);
            b2.func_150256_b().func_150238_a(TextFormatting.GOLD);
            b2.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/my_settings ftblib.hide_team_notification toggle"));
            b2.func_150256_b().func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, FTBLib.lang((ICommandSender)player, "ftblib.lang.team.notification.hide", new Object[0])));
            player.func_145747_a(FTBLib.lang((ICommandSender)player, "ftblib.lang.team.notification", b1, b2));
        }
        universe.clearCache();
        this.tempPlayer = null;
        this.markDirty();
    }
    
    void onLoggedOut(final EntityPlayerMP p) {
        this.tempPlayer = p;
        this.lastTimeSeen = p.field_70170_p.func_82737_E();
        new ForgePlayerLoggedOutEvent(this).post();
        this.clearCache();
        this.tempPlayer = null;
        this.markDirty();
    }
    
    public StatisticsManagerServer stats() {
        if (ForgePlayer.playerForStats == null) {
            ForgePlayer.playerForStats = new FakePlayer(this.team.universe.world, ServerUtils.FAKE_PLAYER_PROFILE);
        }
        ForgePlayer.playerForStats.func_70029_a((World)this.team.universe.world);
        ForgePlayer.playerForStats.func_184221_a(this.getId());
        return this.team.universe.server.func_184103_al().func_152602_a((EntityPlayer)ForgePlayer.playerForStats);
    }
    
    public ConfigGroup getSettings() {
        if (this.cachedConfig == null) {
            (this.cachedConfig = ConfigGroup.newGroup("player_config")).setDisplayName((ITextComponent)new TextComponentTranslation("player_config", new Object[0]));
            final ForgePlayerConfigEvent event = new ForgePlayerConfigEvent(this, this.cachedConfig);
            event.post();
            final ConfigGroup config = this.cachedConfig.getGroup("ftblib");
            config.setDisplayName((ITextComponent)new TextComponentString("FTB Library"));
            config.addBool("hide_team_notification", () -> this.hideTeamNotification, v -> this.hideTeamNotification = v, false);
        }
        return this.cachedConfig;
    }
    
    public NBTTagCompound getPlayerNBT() {
        if (this.isOnline()) {
            final NBTTagCompound nbt = new NBTTagCompound();
            this.getPlayer().func_189511_e(nbt);
            return nbt;
        }
        if (this.cachedPlayerNBT == null) {
            try (final InputStream stream = new FileInputStream(new File(this.team.universe.getWorldDirectory(), "playerdata/" + this.getId() + ".dat"))) {
                this.cachedPlayerNBT = CompressedStreamTools.func_74796_a(stream);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        if (this.cachedPlayerNBT == null) {
            this.cachedPlayerNBT = new NBTTagCompound();
        }
        return this.cachedPlayerNBT;
    }
    
    public void setPlayerNBT(final NBTTagCompound nbt) {
        if (this.isOnline()) {
            final EntityPlayerMP player = this.getPlayer();
            player.deserializeNBT(nbt);
            if (player.func_70089_S()) {
                player.field_70170_p.func_72866_a((Entity)player, true);
            }
        }
        else {
            try (final FileOutputStream stream = new FileOutputStream(new File(this.team.universe.getWorldDirectory(), "playerdata/" + this.getId() + ".dat"))) {
                CompressedStreamTools.func_74799_a(nbt, (OutputStream)stream);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        this.markDirty();
    }
    
    public boolean hideTeamNotification() {
        return FTBLibConfig.teams.hide_team_notification || this.hideTeamNotification || this.isFake();
    }
    
    public long getLastTimeSeen() {
        return this.isOnline() ? this.team.universe.ticks.ticks() : this.lastTimeSeen;
    }
    
    public boolean hasPermission(final String node, @Nullable final IContext context) {
        return PermissionAPI.hasPermission(this.getProfile(), node, context);
    }
    
    public IContext getContext() {
        if (this.isOnline()) {
            return (IContext)new PlayerContext((EntityPlayer)this.getPlayer());
        }
        return (IContext)new WorldContext((World)this.team.universe.world);
    }
    
    public boolean hasPermission(final String node) {
        return PermissionAPI.hasPermission(this.getProfile(), node, this.getContext());
    }
    
    public ConfigValue getRankConfig(final String node) {
        return RankConfigAPI.get(this.team.universe.server, this.getProfile(), node);
    }
    
    public File getDataFile(final String ext) {
        final File dir = new File(this.team.universe.getWorldDirectory(), "data/ftb_lib/players/");
        if (ext.isEmpty()) {
            return new File(dir, this.getName().toLowerCase() + ".dat");
        }
        final File extFolder = new File(dir, ext);
        if (!extFolder.exists()) {
            extFolder.mkdirs();
        }
        final File extFile = new File(extFolder, this.getName().toLowerCase() + ".dat");
        if (!extFile.exists()) {
            final File oldExtFile = new File(dir, this.getName().toLowerCase() + "." + ext + ".dat");
            if (oldExtFile.exists()) {
                oldExtFile.renameTo(extFile);
            }
        }
        return extFile;
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.clearCache();
        this.markDirty();
        new ForgePlayerConfigSavedEvent(this, group, sender).post();
    }
}
