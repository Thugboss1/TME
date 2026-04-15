// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.data;

import com.feed_the_beast.ftblib.lib.math.MathUtils;
import com.feed_the_beast.ftblib.events.team.ForgeTeamDeletedEvent;
import com.feed_the_beast.ftblib.events.universe.UniverseClearCacheEvent;
import java.util.Collections;
import javax.annotation.Nullable;
import com.mojang.authlib.GameProfile;
import com.feed_the_beast.ftblib.events.team.ForgeTeamSavedEvent;
import com.feed_the_beast.ftblib.events.player.ForgePlayerSavedEvent;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftblib.events.universe.UniverseSavedEvent;
import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.FTBLibConfig;
import net.minecraft.nbt.NBTTagList;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.events.ServerReloadEvent;
import com.feed_the_beast.ftblib.lib.EnumReloadType;
import com.feed_the_beast.ftblib.events.team.ForgeTeamLoadedEvent;
import com.feed_the_beast.ftblib.events.player.ForgePlayerLoadedEvent;
import com.feed_the_beast.ftblib.lib.EnumTeamColor;
import com.feed_the_beast.ftblib.lib.util.FileUtils;
import com.feed_the_beast.ftblib.events.universe.UniverseLoadedEvent;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import com.feed_the_beast.ftblib.lib.io.DataReader;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import java.io.File;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.util.misc.IScheduledTask;
import java.util.ArrayList;
import java.util.HashMap;
import com.feed_the_beast.ftblib.lib.ATHelper;
import com.feed_the_beast.ftblib.events.universe.PersistentScheduledTaskEvent;
import com.feed_the_beast.ftblib.lib.util.misc.TimeType;
import java.util.Collection;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import com.feed_the_beast.ftblib.lib.util.ServerUtils;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.world.WorldEvent;
import java.util.Iterator;
import com.feed_the_beast.ftblib.events.universe.UniverseClosedEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import com.feed_the_beast.ftblib.lib.math.Ticks;
import java.util.List;
import it.unimi.dsi.fastutil.shorts.Short2ObjectOpenHashMap;
import java.util.Map;
import net.minecraft.world.WorldServer;
import javax.annotation.Nonnull;
import net.minecraft.server.MinecraftServer;
import java.util.UUID;
import java.util.HashSet;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "ftblib")
public class Universe
{
    private static final HashSet<UUID> LOGGED_IN_PLAYERS;
    private static Universe INSTANCE;
    @Nonnull
    public final MinecraftServer server;
    public WorldServer world;
    public final Map<UUID, ForgePlayer> players;
    private final Map<String, ForgeTeam> teams;
    private final Short2ObjectOpenHashMap<ForgeTeam> teamMap;
    private final ForgeTeam noneTeam;
    private UUID uuid;
    private boolean needsSaving;
    boolean checkSaving;
    public ForgeTeam fakePlayerTeam;
    public FakeForgePlayer fakePlayer;
    private final List<ScheduledTask> scheduledTasks;
    private final List<PersistentScheduledTask> persistentScheduledTasks;
    private final List<ScheduledTask> scheduledTaskQueue;
    private final List<PersistentScheduledTask> persistentScheduledTaskQueue;
    public Ticks ticks;
    private boolean prevCheats;
    
    public static boolean loaded() {
        return Universe.INSTANCE != null;
    }
    
    public static Universe get() {
        if (Universe.INSTANCE == null) {
            throw new NullPointerException("FTBLib Universe == null!");
        }
        return Universe.INSTANCE;
    }
    
    public static void onServerAboutToStart(final FMLServerAboutToStartEvent event) {
        Universe.INSTANCE = new Universe(event.getServer());
    }
    
    public static void onServerStarted(final FMLServerStartedEvent event) {
        Universe.INSTANCE.world = Universe.INSTANCE.server.func_71218_a(0);
        Universe.INSTANCE.ticks = Ticks.get(Universe.INSTANCE.world.func_82737_E());
        Universe.INSTANCE.load();
    }
    
    public static void onServerStopping(final FMLServerStoppingEvent event) {
        if (loaded()) {
            for (final ForgePlayer player : Universe.INSTANCE.getPlayers()) {
                if (player.isOnline()) {
                    player.onLoggedOut(player.getPlayer());
                }
            }
            Universe.LOGGED_IN_PLAYERS.clear();
            Universe.INSTANCE.save();
            new UniverseClosedEvent(Universe.INSTANCE).post();
            Universe.INSTANCE = null;
        }
    }
    
    @SubscribeEvent
    public static void onWorldSaved(final WorldEvent.Save event) {
        if (loaded()) {
            Universe.INSTANCE.save();
        }
    }
    
    @SubscribeEvent
    public static void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (loaded() && event.player instanceof EntityPlayerMP && !ServerUtils.isFake((EntityPlayerMP)event.player)) {
            Universe.LOGGED_IN_PLAYERS.add(event.player.func_110124_au());
            Universe.INSTANCE.onPlayerLoggedIn((EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public static void onPlayerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent event) {
        if (loaded() && event.player instanceof EntityPlayerMP && Universe.LOGGED_IN_PLAYERS.remove(event.player.func_110124_au())) {
            final ForgePlayer p = Universe.INSTANCE.getPlayer(event.player.func_146103_bH());
            if (p != null) {
                p.onLoggedOut((EntityPlayerMP)event.player);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void onPlayerClone(final net.minecraftforge.event.entity.player.PlayerEvent.Clone event) {
        if (event.getEntity() instanceof EntityPlayerMP) {
            final ForgePlayer p = Universe.INSTANCE.getPlayer(event.getEntityPlayer().func_146103_bH());
            if (p != null) {
                p.tempPlayer = (EntityPlayerMP)event.getEntity();
            }
            Universe.INSTANCE.clearCache();
            if (p != null) {
                p.tempPlayer = null;
            }
        }
    }
    
    @SubscribeEvent
    public static void onTickEvent(final TickEvent.WorldTickEvent event) {
        if (!loaded()) {
            return;
        }
        final Universe universe = get();
        if (event.phase == TickEvent.Phase.START) {
            universe.ticks = Ticks.get(event.world.func_82737_E());
        }
        else if (!event.world.field_72995_K && event.world.field_73011_w.getDimension() == 0) {
            universe.scheduledTasks.addAll(universe.scheduledTaskQueue);
            universe.scheduledTaskQueue.clear();
            universe.persistentScheduledTasks.addAll(universe.persistentScheduledTaskQueue);
            universe.persistentScheduledTaskQueue.clear();
            final Iterator<ScheduledTask> iterator = universe.scheduledTasks.iterator();
            while (iterator.hasNext()) {
                final ScheduledTask task = iterator.next();
                if (task.task.isComplete(universe, task.type, task.time)) {
                    task.task.execute(universe);
                    iterator.remove();
                }
            }
            final Iterator<PersistentScheduledTask> piterator = universe.persistentScheduledTasks.iterator();
            while (piterator.hasNext()) {
                final PersistentScheduledTask task2 = piterator.next();
                if (((task2.type == TimeType.TICKS) ? universe.ticks.ticks() : System.currentTimeMillis()) >= task2.time) {
                    new PersistentScheduledTaskEvent(universe, task2.id, task2.data).post();
                    piterator.remove();
                }
            }
            if (universe.server.func_71264_H()) {
                final boolean cheats = ATHelper.areCommandsAllowedForAll(universe.server.func_184103_al());
                if (universe.prevCheats != cheats) {
                    universe.prevCheats = cheats;
                    universe.clearCache();
                }
            }
        }
    }
    
    public Universe(final MinecraftServer s) {
        this.prevCheats = false;
        this.server = s;
        this.ticks = Ticks.NO_TICKS;
        this.players = new HashMap<UUID, ForgePlayer>();
        this.teams = new HashMap<String, ForgeTeam>();
        this.teamMap = (Short2ObjectOpenHashMap<ForgeTeam>)new Short2ObjectOpenHashMap();
        this.noneTeam = new ForgeTeam(this, (short)0, "", TeamType.NONE);
        this.uuid = null;
        this.needsSaving = false;
        this.checkSaving = true;
        this.scheduledTasks = new ArrayList<ScheduledTask>();
        this.persistentScheduledTasks = new ArrayList<PersistentScheduledTask>();
        this.scheduledTaskQueue = new ArrayList<ScheduledTask>();
        this.persistentScheduledTaskQueue = new ArrayList<PersistentScheduledTask>();
    }
    
    public void markDirty() {
        this.needsSaving = true;
        this.checkSaving = true;
    }
    
    public UUID getUUID() {
        if (this.uuid == null) {
            this.uuid = UUID.randomUUID();
            this.markDirty();
        }
        return this.uuid;
    }
    
    public void scheduleTask(final TimeType type, final long time, final IScheduledTask task) {
        this.scheduledTaskQueue.add(new ScheduledTask(type, time, task));
    }
    
    public void scheduleTask(final ResourceLocation id, final TimeType type, final long time, final NBTTagCompound data) {
        this.persistentScheduledTaskQueue.add(new PersistentScheduledTask(id, type, time, data));
        this.markDirty();
    }
    
    private void load() {
        final File folder = new File(this.getWorldDirectory(), "data/ftb_lib/");
        NBTTagCompound universeData = NBTUtils.readNBT(new File(folder, "universe.dat"));
        if (universeData == null) {
            universeData = new NBTTagCompound();
        }
        final File worldDataJsonFile = new File(this.getWorldDirectory(), "world_data.json");
        final JsonElement worldData = DataReader.get(worldDataJsonFile).safeJson();
        if (worldData.isJsonObject()) {
            final JsonObject jsonWorldData = worldData.getAsJsonObject();
            if (jsonWorldData.has("world_id")) {
                universeData.func_74778_a("UUID", jsonWorldData.get("world_id").getAsString());
            }
            worldDataJsonFile.delete();
        }
        this.uuid = StringUtils.fromString(universeData.func_74779_i("UUID"));
        if (this.uuid != null && this.uuid.getLeastSignificantBits() == 0L && this.uuid.getMostSignificantBits() == 0L) {
            this.uuid = null;
        }
        final NBTTagList taskTag = universeData.func_150295_c("PersistentScheduledTasks", 10);
        for (int i = 0; i < taskTag.func_74745_c(); ++i) {
            final NBTTagCompound taskData = taskTag.func_150305_b(i);
            this.persistentScheduledTasks.add(new PersistentScheduledTask(new ResourceLocation(taskData.func_74779_i("ID")), TimeType.NAME_MAP.get(taskData.func_74779_i("Type")), taskData.func_74763_f("Time"), taskData.func_74775_l("Data")));
        }
        final NBTTagCompound data = universeData.func_74775_l("Data");
        new UniverseLoadedEvent.Pre(this, data).post();
        final Map<UUID, NBTTagCompound> playerNBT = new HashMap<UUID, NBTTagCompound>();
        final Map<String, NBTTagCompound> teamNBT = new HashMap<String, NBTTagCompound>();
        try {
            final File[] files = new File(folder, "players").listFiles();
            if (files != null && files.length > 0) {
                for (final File file : files) {
                    if (file.isFile() && file.getName().endsWith(".dat") && file.getName().indexOf(46) == file.getName().lastIndexOf(46)) {
                        final NBTTagCompound nbt = NBTUtils.readNBT(file);
                        if (nbt != null) {
                            String uuidString = nbt.func_74779_i("UUID");
                            if (uuidString.isEmpty()) {
                                uuidString = FileUtils.getBaseName(file);
                                FileUtils.deleteSafe(file);
                            }
                            final UUID uuid = StringUtils.fromString(uuidString);
                            if (uuid != null) {
                                playerNBT.put(uuid, nbt);
                                final ForgePlayer player = new ForgePlayer(this, uuid, nbt.func_74779_i("Name"));
                                this.players.put(uuid, player);
                            }
                        }
                    }
                }
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        try {
            final File[] files = new File(folder, "teams").listFiles();
            if (files != null && files.length > 0) {
                for (final File file : files) {
                    if (file.isFile() && file.getName().endsWith(".dat") && file.getName().indexOf(46) == file.getName().lastIndexOf(46)) {
                        final NBTTagCompound nbt = NBTUtils.readNBT(file);
                        if (nbt != null) {
                            String s = nbt.func_74779_i("ID");
                            if (s.isEmpty()) {
                                s = FileUtils.getBaseName(file);
                            }
                            teamNBT.put(s, nbt);
                            final short uid = nbt.func_74765_d("UID");
                            final ForgeTeam team = new ForgeTeam(this, this.generateTeamUID(uid), s, TeamType.NAME_MAP.get(nbt.func_74779_i("Type")));
                            this.addTeam(team);
                            if (uid == 0) {
                                team.markDirty();
                            }
                        }
                    }
                }
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        this.fakePlayerTeam = new ForgeTeam(this, 1, "fakeplayer", TeamType.SERVER_NO_SAVE) {
            @Override
            public void markDirty() {
                Universe.this.markDirty();
            }
        };
        this.fakePlayer = new FakeForgePlayer(this);
        this.fakePlayer.team = this.fakePlayerTeam;
        this.fakePlayerTeam.setColor(EnumTeamColor.GRAY);
        new UniverseLoadedEvent.CreateServerTeams(this).post();
        for (final ForgePlayer player2 : this.players.values()) {
            final NBTTagCompound nbt2 = playerNBT.get(player2.getId());
            if (nbt2 != null && !nbt2.func_82582_d()) {
                player2.team = this.getTeam(nbt2.func_74779_i("TeamID"));
                player2.deserializeNBT(nbt2);
            }
            new ForgePlayerLoadedEvent(player2).post();
        }
        for (final ForgeTeam team2 : this.getTeams()) {
            if (!team2.type.save) {
                continue;
            }
            final NBTTagCompound nbt2 = teamNBT.get(team2.getId());
            if (nbt2 != null && !nbt2.func_82582_d()) {
                team2.deserializeNBT(nbt2);
            }
            new ForgeTeamLoadedEvent(team2).post();
        }
        if (universeData.func_74764_b("FakePlayer")) {
            this.fakePlayer.deserializeNBT(universeData.func_74775_l("FakePlayer"));
        }
        if (universeData.func_74764_b("FakeTeam")) {
            this.fakePlayerTeam.deserializeNBT(universeData.func_74775_l("FakeTeam"));
        }
        this.fakePlayerTeam.owner = this.fakePlayer;
        new UniverseLoadedEvent.Post(this, data).post();
        new UniverseLoadedEvent.Finished(this).post();
        FTBLibAPI.reloadServer(this, (ICommandSender)this.server, EnumReloadType.CREATED, ServerReloadEvent.ALL);
    }
    
    private void save() {
        if (!this.checkSaving) {
            return;
        }
        if (this.needsSaving) {
            if (FTBLibConfig.debugging.print_more_info) {
                FTBLib.LOGGER.info("Saving universe data");
            }
            final NBTTagCompound universeData = new NBTTagCompound();
            final NBTTagCompound data = new NBTTagCompound();
            new UniverseSavedEvent(this, data).post();
            universeData.func_74782_a("Data", (NBTBase)data);
            universeData.func_74778_a("UUID", StringUtils.fromUUID(this.getUUID()));
            final NBTTagList taskTag = new NBTTagList();
            for (final PersistentScheduledTask task : this.persistentScheduledTasks) {
                final NBTTagCompound taskData = new NBTTagCompound();
                taskData.func_74778_a("ID", task.id.toString());
                taskData.func_74778_a("Type", TimeType.NAME_MAP.getName(task.type));
                taskData.func_74772_a("Time", task.time);
                taskData.func_74782_a("Data", (NBTBase)task.data);
                taskTag.func_74742_a((NBTBase)taskData);
            }
            universeData.func_74782_a("PersistentScheduledTasks", (NBTBase)taskTag);
            universeData.func_74782_a("FakePlayer", (NBTBase)this.fakePlayer.serializeNBT());
            universeData.func_74782_a("FakeTeam", (NBTBase)this.fakePlayerTeam.serializeNBT());
            NBTUtils.writeNBTSafe(new File(this.getWorldDirectory(), "data/ftb_lib/universe.dat"), universeData);
            this.needsSaving = false;
        }
        for (final ForgePlayer player : this.players.values()) {
            if (player.needsSaving) {
                if (FTBLibConfig.debugging.print_more_info) {
                    FTBLib.LOGGER.info("Saved player data for " + player.getName());
                }
                final NBTTagCompound nbt = player.serializeNBT();
                nbt.func_74778_a("Name", player.getName());
                nbt.func_74778_a("UUID", StringUtils.fromUUID(player.getId()));
                nbt.func_74778_a("TeamID", player.team.getId());
                NBTUtils.writeNBTSafe(player.getDataFile(""), nbt);
                new ForgePlayerSavedEvent(player).post();
                player.needsSaving = false;
            }
        }
        for (final ForgeTeam team : this.getTeams()) {
            if (team.needsSaving) {
                if (FTBLibConfig.debugging.print_more_info) {
                    FTBLib.LOGGER.info("Saved team data for " + team.getId());
                }
                final File file = team.getDataFile("");
                if (team.type.save && team.isValid()) {
                    final NBTTagCompound nbt2 = team.serializeNBT();
                    nbt2.func_74778_a("ID", team.getId());
                    nbt2.func_74777_a("UID", team.getUID());
                    nbt2.func_74778_a("Type", team.type.func_176610_l());
                    NBTUtils.writeNBTSafe(file, nbt2);
                    new ForgeTeamSavedEvent(team).post();
                    team.needsSaving = false;
                }
                else if (file.exists()) {
                    file.delete();
                }
                team.needsSaving = false;
            }
        }
        this.checkSaving = false;
    }
    
    public File getWorldDirectory() {
        return this.server.func_71218_a(0).func_72860_G().func_75765_b();
    }
    
    private void onPlayerLoggedIn(final EntityPlayerMP player) {
        if (!player.field_71133_b.func_184103_al().func_152607_e(player.func_146103_bH())) {
            return;
        }
        ForgePlayer p = this.getPlayer(player.func_146103_bH());
        if (p == null) {
            p = new ForgePlayer(this, player.func_110124_au(), player.func_70005_c_());
            this.players.put(p.getId(), p);
            p.onLoggedIn(player, this, true);
        }
        else {
            if (!p.getId().equals(player.func_110124_au()) || !p.getName().equals(player.func_70005_c_())) {
                final File old = p.getDataFile("");
                this.players.remove(p.getId());
                p.profile = new GameProfile(player.func_110124_au(), player.func_70005_c_());
                this.players.put(p.getId(), p);
                old.renameTo(p.getDataFile(""));
                p.markDirty();
                p.team.markDirty();
                this.markDirty();
            }
            p.onLoggedIn(player, this, false);
        }
    }
    
    public Collection<ForgePlayer> getPlayers() {
        return this.players.values();
    }
    
    @Nullable
    public ForgePlayer getPlayer(@Nullable final UUID id) {
        if (id == null) {
            return null;
        }
        if (id.equals(ServerUtils.FAKE_PLAYER_PROFILE.getId())) {
            return this.fakePlayer;
        }
        return this.players.get(id);
    }
    
    @Nullable
    public ForgePlayer getPlayer(final CharSequence nameOrId) {
        final String s = nameOrId.toString().toLowerCase();
        if (s.isEmpty()) {
            return null;
        }
        final UUID id = StringUtils.fromString(s);
        if (id != null) {
            return this.getPlayer(id);
        }
        if (s.equals(ServerUtils.FAKE_PLAYER_PROFILE.getName().toLowerCase())) {
            return this.fakePlayer;
        }
        for (final ForgePlayer p : this.players.values()) {
            if (p.getName().toLowerCase().equals(s)) {
                return p;
            }
        }
        for (final ForgePlayer p : this.players.values()) {
            if (p.getName().toLowerCase().contains(s)) {
                return p;
            }
        }
        return null;
    }
    
    public ForgePlayer getPlayer(@Nullable final ICommandSender sender) {
        if (!(sender instanceof EntityPlayerMP)) {
            throw new IllegalArgumentException("Sender is not a player!");
        }
        final EntityPlayerMP player = (EntityPlayerMP)sender;
        if (ServerUtils.isFake(player)) {
            this.fakePlayer.tempPlayer = player;
            this.fakePlayer.clearCache();
            return this.fakePlayer;
        }
        final ForgePlayer p = this.getPlayer(player.func_146103_bH());
        if (p == null) {
            throw new NullPointerException("Player can't be found for " + player.func_70005_c_() + ":" + StringUtils.fromUUID(player.func_110124_au()) + ":" + player.getClass().getName());
        }
        return p;
    }
    
    public ForgePlayer getPlayer(final ForgePlayer player) {
        final ForgePlayer p = this.getPlayer(player.getId());
        return (p == null) ? player : p;
    }
    
    @Nullable
    public ForgePlayer getPlayer(final GameProfile profile) {
        ForgePlayer player = this.getPlayer(profile.getId());
        if (player == null && FTBLibConfig.general.merge_offline_mode_players.get(!this.server.func_71262_S())) {
            player = this.getPlayer(profile.getName());
            if (player != null) {
                this.players.put(profile.getId(), player);
                player.markDirty();
            }
        }
        return player;
    }
    
    public Collection<ForgeTeam> getTeams() {
        return this.teams.values();
    }
    
    public ForgeTeam getTeam(final String id) {
        if (id.isEmpty()) {
            return this.noneTeam;
        }
        if (id.length() == 4) {
            try {
                final ForgeTeam team = this.getTeam(Integer.valueOf(id, 16).shortValue());
                if (team.isValid()) {
                    return team;
                }
            }
            catch (final Exception ex) {}
        }
        if (id.equals("fakeplayer")) {
            return this.fakePlayerTeam;
        }
        final ForgeTeam team = this.teams.get(id);
        if (team != null) {
            return team;
        }
        final ForgePlayer player = this.getPlayer(id);
        if (player != null) {
            return player.team;
        }
        return this.noneTeam;
    }
    
    public ForgeTeam getTeam(final short uid) {
        if (uid == 0) {
            return this.noneTeam;
        }
        if (uid == 1) {
            return this.fakePlayerTeam;
        }
        final ForgeTeam team = (ForgeTeam)this.teamMap.get(uid);
        return (team == null) ? this.noneTeam : team;
    }
    
    public Collection<ForgePlayer> getOnlinePlayers() {
        Collection<ForgePlayer> set = (Collection<ForgePlayer>)Collections.emptySet();
        for (final ForgePlayer player : this.getPlayers()) {
            if (player.isOnline()) {
                if (set.isEmpty()) {
                    set = new HashSet<ForgePlayer>();
                }
                set.add(player);
            }
        }
        return set;
    }
    
    public void clearCache() {
        new UniverseClearCacheEvent(this).post();
        this.getTeams().forEach(ForgeTeam::clearCache);
        this.getPlayers().forEach(ForgePlayer::clearCache);
        this.fakePlayer.clearCache();
    }
    
    public void addTeam(final ForgeTeam team) {
        this.teamMap.put(team.getUID(), (Object)team);
        this.teams.put(team.getId(), team);
    }
    
    public void removeTeam(final ForgeTeam team) {
        final File folder = new File(this.getWorldDirectory(), "data/ftb_lib/teams/");
        new ForgeTeamDeletedEvent(team, folder).post();
        this.teamMap.remove(team.getUID());
        this.teams.remove(team.getId());
        FileUtils.deleteSafe(new File(folder, team.getId() + ".dat"));
        this.markDirty();
        this.clearCache();
    }
    
    public short generateTeamUID(short id) {
        while (id == 0 || id == 1 || id == 2 || this.teamMap.containsKey(id)) {
            id = (short)MathUtils.RAND.nextInt();
        }
        return id;
    }
    
    static {
        LOGGED_IN_PLAYERS = new HashSet<UUID>();
        Universe.INSTANCE = null;
    }
    
    private static class ScheduledTask
    {
        private final TimeType type;
        private final long time;
        private final IScheduledTask task;
        
        public ScheduledTask(final TimeType tt, final long t, final IScheduledTask tk) {
            this.type = tt;
            this.time = t;
            this.task = tk;
        }
    }
    
    private static class PersistentScheduledTask
    {
        private final ResourceLocation id;
        private final TimeType type;
        private final long time;
        private final NBTTagCompound data;
        
        public PersistentScheduledTask(final ResourceLocation i, final TimeType tt, final long t, final NBTTagCompound d) {
            this.id = i;
            this.type = tt;
            this.time = t;
            this.data = d;
        }
    }
}
