// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.events.team.ForgeTeamConfigSavedEvent;
import net.minecraft.command.ICommandSender;
import java.io.File;
import com.feed_the_beast.ftblib.events.team.ForgeTeamConfigEvent;
import net.minecraft.util.text.TextFormatting;
import com.feed_the_beast.ftblib.events.team.ForgeTeamPlayerLeftEvent;
import com.feed_the_beast.ftblib.events.team.ForgeTeamPlayerJoinedEvent;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import com.feed_the_beast.ftblib.events.team.ForgeTeamOwnerChangedEvent;
import com.feed_the_beast.ftblib.lib.icon.PlayerHeadIcon;
import net.minecraft.util.text.event.ClickEvent;
import net.minecraft.util.text.event.HoverEvent;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.TextComponentTranslation;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import java.util.Objects;
import java.util.function.Consumer;
import com.feed_the_beast.ftblib.events.team.ForgeTeamDataEvent;
import java.util.HashMap;
import java.util.HashSet;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import java.util.Map;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import com.feed_the_beast.ftblib.lib.EnumTeamColor;
import java.util.regex.Pattern;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.common.util.INBTSerializable;
import com.feed_the_beast.ftblib.lib.util.FinalIDObject;

public class ForgeTeam extends FinalIDObject implements INBTSerializable<NBTTagCompound>, IConfigCallback
{
    public static final int MAX_TEAM_ID_LENGTH = 35;
    public static final Pattern TEAM_ID_PATTERN;
    private final short uid;
    public final Universe universe;
    public final TeamType type;
    public ForgePlayer owner;
    private final NBTDataStorage dataStorage;
    private String title;
    private String desc;
    private EnumTeamColor color;
    private String icon;
    private boolean freeToJoin;
    private EnumTeamStatus fakePlayerStatus;
    private final Collection<ForgePlayer> requestingInvite;
    public final Map<ForgePlayer, EnumTeamStatus> players;
    private ConfigGroup cachedConfig;
    private ITextComponent cachedTitle;
    private Icon cachedIcon;
    public boolean needsSaving;
    
    public ForgeTeam(final Universe u, final short id, final String n, final TeamType t) {
        super(n, t.isNone ? 0 : 15);
        this.uid = id;
        this.universe = u;
        this.type = t;
        this.title = "";
        this.desc = "";
        this.color = EnumTeamColor.BLUE;
        this.icon = "";
        this.freeToJoin = false;
        this.fakePlayerStatus = EnumTeamStatus.ALLY;
        this.requestingInvite = new HashSet<ForgePlayer>();
        this.players = new HashMap<ForgePlayer, EnumTeamStatus>();
        this.dataStorage = new NBTDataStorage();
        new ForgeTeamDataEvent(this, this.dataStorage).post();
        this.clearCache();
        this.cachedIcon = null;
        this.needsSaving = false;
    }
    
    public final short getUID() {
        return this.uid;
    }
    
    @Override
    public final int hashCode() {
        return this.uid;
    }
    
    @Override
    public final boolean equals(final Object o) {
        return o == this || this.uid == Objects.hashCode(o);
    }
    
    public final String getUIDCode() {
        return String.format("%04X", this.uid);
    }
    
    public NBTTagCompound serializeNBT() {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (this.owner != null) {
            nbt.func_74778_a("Owner", this.owner.getName());
        }
        nbt.func_74778_a("Title", this.title);
        nbt.func_74778_a("Desc", this.desc);
        nbt.func_74778_a("Color", EnumTeamColor.NAME_MAP.getName(this.color));
        nbt.func_74778_a("Icon", this.icon);
        nbt.func_74757_a("FreeToJoin", this.freeToJoin);
        nbt.func_74778_a("FakePlayerStatus", EnumTeamStatus.NAME_MAP_PERMS.getName(this.fakePlayerStatus));
        final NBTTagCompound nbt2 = new NBTTagCompound();
        if (!this.players.isEmpty()) {
            for (final Map.Entry<ForgePlayer, EnumTeamStatus> entry : this.players.entrySet()) {
                nbt2.func_74778_a(entry.getKey().getName(), entry.getValue().func_176610_l());
            }
        }
        nbt.func_74782_a("Players", (NBTBase)nbt2);
        final NBTTagList list = new NBTTagList();
        for (final ForgePlayer player : this.requestingInvite) {
            list.func_74742_a((NBTBase)new NBTTagString(player.getName()));
        }
        nbt.func_74782_a("RequestingInvite", (NBTBase)list);
        nbt.func_74782_a("Data", (NBTBase)this.dataStorage.serializeNBT());
        return nbt;
    }
    
    public void deserializeNBT(final NBTTagCompound nbt) {
        this.owner = this.universe.getPlayer(nbt.func_74779_i("Owner"));
        if (!this.isValid()) {
            return;
        }
        this.title = nbt.func_74779_i("Title");
        this.desc = nbt.func_74779_i("Desc");
        this.color = EnumTeamColor.NAME_MAP.get(nbt.func_74779_i("Color"));
        this.icon = nbt.func_74779_i("Icon");
        this.freeToJoin = nbt.func_74767_n("FreeToJoin");
        this.fakePlayerStatus = EnumTeamStatus.NAME_MAP_PERMS.get(nbt.func_74779_i("FakePlayerStatus"));
        this.players.clear();
        if (nbt.func_74764_b("Players")) {
            final NBTTagCompound nbt2 = nbt.func_74775_l("Players");
            for (final String s : nbt2.func_150296_c()) {
                final ForgePlayer player = this.universe.getPlayer(s);
                if (player != null) {
                    final EnumTeamStatus status = EnumTeamStatus.NAME_MAP.get(nbt2.func_74779_i(s));
                    if (!status.canBeSet()) {
                        continue;
                    }
                    this.setStatus(player, status);
                }
            }
        }
        NBTTagList list = nbt.func_150295_c("RequestingInvite", 8);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ForgePlayer player2 = this.universe.getPlayer(list.func_150307_f(i));
            if (player2 != null && !this.isMember(player2)) {
                this.setRequestingInvite(player2, true);
            }
        }
        list = nbt.func_150295_c("Invited", 8);
        for (int i = 0; i < list.func_74745_c(); ++i) {
            final ForgePlayer player2 = this.universe.getPlayer(list.func_150307_f(i));
            if (player2 != null && !this.isMember(player2)) {
                this.setStatus(player2, EnumTeamStatus.INVITED);
            }
        }
        this.dataStorage.deserializeNBT(nbt.func_74775_l("Data"));
    }
    
    public void clearCache() {
        this.cachedTitle = null;
        this.cachedIcon = null;
        this.cachedConfig = null;
        this.dataStorage.clearCache();
    }
    
    public void markDirty() {
        this.needsSaving = true;
        this.universe.checkSaving = true;
    }
    
    public NBTDataStorage getData() {
        return this.dataStorage;
    }
    
    @Nullable
    public ForgePlayer getOwner() {
        return this.type.isPlayer ? this.owner : null;
    }
    
    public ITextComponent getTitle() {
        if (this.cachedTitle != null) {
            return this.cachedTitle;
        }
        if (this.title.isEmpty()) {
            this.cachedTitle = (ITextComponent)((this.getOwner() != null) ? this.getOwner().getDisplayName().func_150258_a("'s Team") : new TextComponentTranslation("ftblib.lang.team.no_team", new Object[0]));
        }
        else {
            this.cachedTitle = (ITextComponent)new TextComponentString(this.title);
        }
        return this.cachedTitle = StringUtils.color(this.cachedTitle, this.getColor().getTextFormatting());
    }
    
    public ITextComponent getCommandTitle() {
        final ITextComponent component = this.getTitle().func_150259_f();
        if (!this.isValid()) {
            return component;
        }
        component.func_150256_b().func_150209_a(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (ITextComponent)new TextComponentString("/team info " + this.getId())));
        component.func_150256_b().func_150241_a(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/team info " + this.getId()));
        component.func_150256_b().func_150238_a(this.getColor().getTextFormatting());
        return component;
    }
    
    public void setTitle(final String s) {
        if (!this.title.equals(s)) {
            this.title = s;
            this.markDirty();
        }
    }
    
    public String getDesc() {
        return this.desc;
    }
    
    public void setDesc(final String s) {
        if (!this.desc.equals(s)) {
            this.desc = s;
            this.markDirty();
        }
    }
    
    public EnumTeamColor getColor() {
        return this.color;
    }
    
    public void setColor(final EnumTeamColor col) {
        if (this.color != col) {
            this.color = col;
            this.markDirty();
        }
    }
    
    public Icon getIcon() {
        if (this.cachedIcon == null) {
            if (this.icon.isEmpty()) {
                if (this.getOwner() != null) {
                    this.cachedIcon = new PlayerHeadIcon(this.getOwner().getProfile().getId());
                }
                else {
                    this.cachedIcon = this.getColor().getColor();
                }
            }
            else {
                this.cachedIcon = Icon.getIcon(this.icon);
            }
        }
        return this.cachedIcon;
    }
    
    public void setIcon(final String s) {
        if (!this.icon.equals(s)) {
            this.icon = s;
            this.markDirty();
        }
    }
    
    public boolean isFreeToJoin() {
        return this.freeToJoin;
    }
    
    public void setFreeToJoin(final boolean b) {
        if (this.freeToJoin != b) {
            this.freeToJoin = b;
            this.markDirty();
        }
    }
    
    public EnumTeamStatus getFakePlayerStatus(final ForgePlayer player) {
        return this.fakePlayerStatus;
    }
    
    public EnumTeamStatus getHighestStatus(@Nullable final ForgePlayer player) {
        if (player == null) {
            return EnumTeamStatus.NONE;
        }
        if (player.isFake()) {
            return this.fakePlayerStatus;
        }
        if (this.isOwner(player)) {
            return EnumTeamStatus.OWNER;
        }
        if (this.isModerator(player)) {
            return EnumTeamStatus.MOD;
        }
        if (this.isMember(player)) {
            return EnumTeamStatus.MEMBER;
        }
        if (this.isEnemy(player)) {
            return EnumTeamStatus.ENEMY;
        }
        if (this.isAlly(player)) {
            return EnumTeamStatus.ALLY;
        }
        if (this.isInvited(player)) {
            return EnumTeamStatus.INVITED;
        }
        return EnumTeamStatus.NONE;
    }
    
    private EnumTeamStatus getSetStatus(@Nullable final ForgePlayer player) {
        if (player == null || !this.isValid()) {
            return EnumTeamStatus.NONE;
        }
        if (player.isFake()) {
            return this.fakePlayerStatus;
        }
        if (this.type == TeamType.SERVER && this.getId().equals("singleplayer")) {
            return EnumTeamStatus.MOD;
        }
        final EnumTeamStatus status = this.players.get(player);
        return (status == null) ? EnumTeamStatus.NONE : status;
    }
    
    public boolean hasStatus(@Nullable final ForgePlayer player, final EnumTeamStatus status) {
        if (player == null || !this.isValid()) {
            return false;
        }
        if (player.isFake()) {
            return this.getFakePlayerStatus(player).isEqualOrGreaterThan(status);
        }
        switch (status) {
            case NONE: {
                return true;
            }
            case ENEMY: {
                return this.isEnemy(player);
            }
            case ALLY: {
                return this.isAlly(player);
            }
            case INVITED: {
                return this.isInvited(player);
            }
            case MEMBER: {
                return this.isMember(player);
            }
            case MOD: {
                return this.isModerator(player);
            }
            case OWNER: {
                return this.isOwner(player);
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean setStatus(@Nullable final ForgePlayer player, final EnumTeamStatus status) {
        if (player == null || !this.isValid() || player.isFake()) {
            return false;
        }
        if (status != EnumTeamStatus.OWNER) {
            if (!status.isNone() && status.canBeSet()) {
                if (this.players.put(player, status) != status) {
                    this.universe.clearCache();
                    player.markDirty();
                    this.markDirty();
                    return true;
                }
            }
            else if (this.players.remove(player) != status) {
                this.universe.clearCache();
                player.markDirty();
                this.markDirty();
                return true;
            }
            return false;
        }
        if (!this.isMember(player)) {
            return false;
        }
        if (!player.equalsPlayer(this.getOwner())) {
            this.universe.clearCache();
            final ForgePlayer oldOwner = this.getOwner();
            this.owner = player;
            this.players.remove(player);
            new ForgeTeamOwnerChangedEvent(this, oldOwner).post();
            if (oldOwner != null) {
                oldOwner.markDirty();
            }
            this.owner.markDirty();
            this.markDirty();
            return true;
        }
        return false;
    }
    
    public <C extends Collection<ForgePlayer>> C getPlayersWithStatus(final C collection, final EnumTeamStatus status) {
        if (!this.isValid()) {
            return collection;
        }
        for (final ForgePlayer player : this.universe.getPlayers()) {
            if (!player.isFake() && this.hasStatus(player, status)) {
                collection.add(player);
            }
        }
        return collection;
    }
    
    public List<ForgePlayer> getPlayersWithStatus(final EnumTeamStatus status) {
        return this.isValid() ? this.getPlayersWithStatus(new ArrayList(), status) : Collections.emptyList();
    }
    
    public boolean addMember(final ForgePlayer player, final boolean simulate) {
        if (this.isValid() && (this.isOwner(player) || this.isInvited(player)) && !this.isMember(player)) {
            if (!simulate) {
                this.universe.clearCache();
                player.team = this;
                this.players.remove(player);
                this.requestingInvite.remove(player);
                final ForgeTeamPlayerJoinedEvent event = new ForgeTeamPlayerJoinedEvent(player);
                event.post();
                if (event.getDisplayGui() != null) {
                    event.getDisplayGui().run();
                }
                player.markDirty();
                this.markDirty();
            }
            return true;
        }
        return false;
    }
    
    public boolean removeMember(final ForgePlayer player) {
        if (!this.isValid() || !this.isMember(player)) {
            return false;
        }
        if (this.getMembers().size() == 1) {
            this.universe.clearCache();
            new ForgeTeamPlayerLeftEvent(player).post();
            if (this.type.isPlayer) {
                this.delete();
            }
            else {
                this.setStatus(player, EnumTeamStatus.NONE);
            }
            player.team = this.universe.getTeam("");
            player.markDirty();
            this.markDirty();
        }
        else if (this.isOwner(player)) {
            return false;
        }
        this.universe.clearCache();
        new ForgeTeamPlayerLeftEvent(player).post();
        player.team = this.universe.getTeam("");
        this.setStatus(player, EnumTeamStatus.NONE);
        player.markDirty();
        this.markDirty();
        return true;
    }
    
    public void delete() {
        this.universe.removeTeam(this);
    }
    
    public List<ForgePlayer> getMembers() {
        return this.getPlayersWithStatus(EnumTeamStatus.MEMBER);
    }
    
    public boolean isMember(@Nullable final ForgePlayer player) {
        if (player == null) {
            return false;
        }
        if (player.isFake()) {
            return this.fakePlayerStatus.isEqualOrGreaterThan(EnumTeamStatus.MEMBER);
        }
        return this.isValid() && this.equalsTeam(player.team);
    }
    
    public boolean isAlly(@Nullable final ForgePlayer player) {
        return this.isValid() && (this.isMember(player) || this.getSetStatus(player).isEqualOrGreaterThan(EnumTeamStatus.ALLY));
    }
    
    public boolean isInvited(@Nullable final ForgePlayer player) {
        return this.isValid() && (this.isMember(player) || ((this.isFreeToJoin() || this.getSetStatus(player).isEqualOrGreaterThan(EnumTeamStatus.INVITED)) && !this.isEnemy(player)));
    }
    
    public boolean setRequestingInvite(@Nullable final ForgePlayer player, final boolean value) {
        if (player != null && this.isValid()) {
            if (value) {
                if (this.requestingInvite.add(player)) {
                    player.markDirty();
                    this.markDirty();
                    return true;
                }
            }
            else if (this.requestingInvite.remove(player)) {
                player.markDirty();
                this.markDirty();
                return true;
            }
            return false;
        }
        return false;
    }
    
    public boolean isRequestingInvite(@Nullable final ForgePlayer player) {
        return player != null && this.isValid() && !this.isMember(player) && this.requestingInvite.contains(player) && !this.isEnemy(player);
    }
    
    public boolean isEnemy(@Nullable final ForgePlayer player) {
        return this.getSetStatus(player) == EnumTeamStatus.ENEMY;
    }
    
    public boolean isModerator(@Nullable final ForgePlayer player) {
        return this.isOwner(player) || (this.isMember(player) && this.getSetStatus(player).isEqualOrGreaterThan(EnumTeamStatus.MOD));
    }
    
    public boolean isOwner(@Nullable final ForgePlayer player) {
        return player != null && player.equalsPlayer(this.getOwner());
    }
    
    public ConfigGroup getSettings() {
        if (this.cachedConfig == null) {
            (this.cachedConfig = ConfigGroup.newGroup("team_config")).setDisplayName(new TextComponentTranslation("gui.settings", new Object[0]).func_150257_a(StringUtils.bold(StringUtils.color((ITextComponent)new TextComponentString(" #" + this.toString()), TextFormatting.DARK_GRAY), false)));
            final ForgeTeamConfigEvent event = new ForgeTeamConfigEvent(this, this.cachedConfig);
            event.post();
            final ConfigGroup main = this.cachedConfig.getGroup("ftblib");
            main.setDisplayName((ITextComponent)new TextComponentString("FTB Library"));
            main.addBool("free_to_join", () -> this.freeToJoin, v -> this.freeToJoin = v, false);
            final ConfigGroup display = main.getGroup("display");
            display.addEnum("color", () -> this.color, v -> this.color = v, EnumTeamColor.NAME_MAP);
            display.addEnum("fake_player_status", () -> this.fakePlayerStatus, v -> this.fakePlayerStatus = v, EnumTeamStatus.NAME_MAP_PERMS);
            display.addString("title", () -> this.title, v -> this.title = v, "");
            display.addString("desc", () -> this.desc, v -> this.desc = v, "");
        }
        return this.cachedConfig;
    }
    
    public boolean isValid() {
        return !this.type.isNone && (this.type.isServer || this.getOwner() != null);
    }
    
    public boolean equalsTeam(@Nullable final ForgeTeam team) {
        return team == this || this.uid == Objects.hashCode(team);
    }
    
    public boolean anyPlayerHasPermission(final String permission, final EnumTeamStatus status) {
        for (final ForgePlayer player : this.getPlayersWithStatus(status)) {
            if (player.hasPermission(permission)) {
                return true;
            }
        }
        return false;
    }
    
    public File getDataFile(final String ext) {
        final File dir = new File(this.universe.getWorldDirectory(), "data/ftb_lib/teams/");
        if (ext.isEmpty()) {
            return new File(dir, this.getId() + ".dat");
        }
        final File extFolder = new File(dir, ext);
        if (!extFolder.exists()) {
            extFolder.mkdirs();
        }
        final File extFile = new File(extFolder, this.getId() + ".dat");
        if (!extFile.exists()) {
            final File oldExtFile = new File(dir, this.getId() + "." + ext + ".dat");
            if (oldExtFile.exists()) {
                oldExtFile.renameTo(extFile);
                oldExtFile.deleteOnExit();
            }
        }
        return extFile;
    }
    
    public void onConfigSaved(final ConfigGroup group, final ICommandSender sender) {
        this.clearCache();
        this.markDirty();
        new ForgeTeamConfigSavedEvent(this, group, sender).post();
    }
    
    public List<EntityPlayerMP> getOnlineMembers() {
        final List<EntityPlayerMP> list = new ArrayList<EntityPlayerMP>();
        for (final ForgePlayer player : this.getMembers()) {
            final EntityPlayerMP p = player.getNullablePlayer();
            if (p != null) {
                list.add(p);
            }
        }
        return list;
    }
    
    static {
        TEAM_ID_PATTERN = Pattern.compile("^[a-z0-9_]{1,35}$");
    }
}
