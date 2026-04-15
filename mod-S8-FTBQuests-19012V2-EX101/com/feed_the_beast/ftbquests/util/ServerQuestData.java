// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import com.feed_the_beast.ftbquests.quest.reward.RewardAutoClaim;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import net.minecraft.nbt.NBTBase;
import com.feed_the_beast.ftbquests.quest.QuestObjectBase;
import com.feed_the_beast.ftbquests.net.MessageClaimRewardResponse;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import java.util.List;
import com.feed_the_beast.ftbquests.quest.QuestFile;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.events.team.ForgeTeamChangedEvent;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import com.feed_the_beast.ftbquests.quest.task.DimensionTask;
import net.minecraft.entity.Entity;
import net.minecraftforge.event.entity.player.PlayerEvent;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftbquests.FTBQuests;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.UUID;
import java.util.Map;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import java.util.ArrayList;
import com.feed_the_beast.ftbquests.net.MessageSyncQuests;
import com.feed_the_beast.ftblib.events.player.ForgePlayerLoggedInEvent;
import com.feed_the_beast.ftblib.events.team.ForgeTeamPlayerJoinedEvent;
import com.feed_the_beast.ftbquests.net.MessageChangedTeam;
import com.feed_the_beast.ftblib.events.team.ForgeTeamPlayerLeftEvent;
import com.feed_the_beast.ftbquests.net.MessageDeleteTeamData;
import com.feed_the_beast.ftblib.events.team.ForgeTeamDeletedEvent;
import com.feed_the_beast.ftbquests.net.MessageCreateTeamData;
import com.feed_the_beast.ftblib.events.team.ForgeTeamCreatedEvent;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftblib.events.team.ForgeTeamLoadedEvent;
import java.io.File;
import com.feed_the_beast.ftblib.lib.util.NBTUtils;
import com.feed_the_beast.ftblib.lib.util.FileUtils;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.events.team.ForgeTeamSavedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.feed_the_beast.ftblib.events.team.ForgeTeamDataEvent;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import net.minecraftforge.fml.common.Mod;
import com.feed_the_beast.ftblib.lib.data.NBTDataStorage;
import com.feed_the_beast.ftbquests.quest.QuestData;

@Mod.EventBusSubscriber(modid = "ftbquests")
public class ServerQuestData extends QuestData implements NBTDataStorage.Data
{
    public final ForgeTeam team;
    
    public static ServerQuestData get(final ForgeTeam team) {
        return (ServerQuestData)team.getData().get("ftbquests");
    }
    
    @SubscribeEvent
    public static void registerTeamData(final ForgeTeamDataEvent event) {
        event.register((NBTDataStorage.Data)new ServerQuestData(event.getTeam()));
    }
    
    @SubscribeEvent
    public static void onTeamSaved(final ForgeTeamSavedEvent event) {
        final NBTTagCompound nbt = new NBTTagCompound();
        final ServerQuestData data = get(event.getTeam());
        data.writeData(nbt);
        final File file = event.getTeam().getDataFile("ftbquests");
        if (nbt.func_82582_d()) {
            FileUtils.deleteSafe(file);
        }
        else {
            NBTUtils.writeNBTSafe(file, nbt);
        }
    }
    
    @SubscribeEvent
    public static void onTeamLoaded(final ForgeTeamLoadedEvent event) {
        final ServerQuestData data = get(event.getTeam());
        for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
            for (final Quest quest : chapter.quests) {
                for (final Task task : quest.tasks) {
                    data.createTaskData(task);
                }
            }
        }
        final NBTTagCompound nbt = NBTUtils.readNBT(event.getTeam().getDataFile("ftbquests"));
        data.readData((nbt == null) ? new NBTTagCompound() : nbt);
    }
    
    @SubscribeEvent
    public static void onTeamCreated(final ForgeTeamCreatedEvent event) {
        final ServerQuestData data = get(event.getTeam());
        for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
            for (final Quest quest : chapter.quests) {
                for (final Task task : quest.tasks) {
                    data.createTaskData(task);
                }
            }
        }
        new MessageCreateTeamData(event.getTeam()).sendToAll();
    }
    
    @SubscribeEvent
    public static void onTeamDeleted(final ForgeTeamDeletedEvent event) {
        FileUtils.deleteSafe(event.getTeam().getDataFile("ftbquests"));
        new MessageDeleteTeamData(event.getTeam().getUID()).sendToAll();
    }
    
    @SubscribeEvent
    public static void onPlayerLeftTeam(final ForgeTeamPlayerLeftEvent event) {
        if (event.getPlayer().isOnline()) {
            new MessageChangedTeam(event.getPlayer().getId(), (short)0).sendTo(event.getPlayer().getPlayer());
        }
    }
    
    @SubscribeEvent
    public static void onPlayerJoinedTeam(final ForgeTeamPlayerJoinedEvent event) {
        if (event.getPlayer().isOnline()) {
            new MessageChangedTeam(event.getPlayer().getId(), event.getTeam().getUID()).sendTo(event.getPlayer().getPlayer());
        }
    }
    
    @SubscribeEvent
    public static void onPlayerLoggedIn(final ForgePlayerLoggedInEvent event) {
        final ServerQuestData teamData = get(event.getTeam());
        final EntityPlayerMP player = event.getPlayer().getPlayer();
        final MessageSyncQuests m = new MessageSyncQuests();
        m.file = ServerQuestFile.INSTANCE;
        m.team = teamData.getTeamUID();
        m.teamData = new ArrayList<MessageSyncQuests.TeamInst>();
        for (final ForgeTeam team : event.getUniverse().getTeams()) {
            final ServerQuestData data = get(team);
            final MessageSyncQuests.TeamInst t = new MessageSyncQuests.TeamInst();
            t.uid = team.getUID();
            t.id = team.getId();
            t.name = team.getTitle();
            int size = 0;
            for (final TaskData taskData : data.taskData.values()) {
                if (taskData.isStarted()) {
                    ++size;
                }
            }
            t.taskKeys = new int[size];
            t.taskValues = new long[size];
            int i = 0;
            for (final TaskData taskData2 : data.taskData.values()) {
                if (taskData2.isStarted()) {
                    t.taskKeys[i] = taskData2.task.id;
                    t.taskValues[i] = taskData2.progress;
                    ++i;
                }
            }
            size = 0;
            for (final Map.Entry<UUID, IntOpenHashSet> entry : data.claimedPlayerRewards.entrySet()) {
                if (!entry.getValue().isEmpty()) {
                    ++size;
                }
            }
            t.playerRewardUUIDs = new UUID[size];
            t.playerRewardIDs = new int[size][];
            i = 0;
            for (final Map.Entry<UUID, IntOpenHashSet> entry : data.claimedPlayerRewards.entrySet()) {
                if (!entry.getValue().isEmpty()) {
                    t.playerRewardUUIDs[i] = entry.getKey();
                    t.playerRewardIDs[i] = entry.getValue().toIntArray();
                    ++i;
                }
            }
            t.teamRewards = data.claimedTeamRewards.toIntArray();
            m.teamData.add(t);
        }
        m.editingMode = FTBQuests.canEdit((EntityPlayer)player);
        m.playerIDs = new UUID[event.getUniverse().getPlayers().size()];
        m.playerTeams = new short[m.playerIDs.length];
        int j = 0;
        for (final ForgePlayer p : event.getUniverse().getPlayers()) {
            m.playerIDs[j] = p.getId();
            m.playerTeams[j] = p.team.getUID();
            ++j;
        }
        m.favorites = NBTUtils.getPersistedData((EntityPlayer)player, false).func_74759_k("ftbquests_pinned");
        m.sendTo(player);
        event.getPlayer().getPlayer().field_71069_bz.func_75132_a((IContainerListener)new FTBQuestsInventoryListener(event.getPlayer().getPlayer()));
        for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
            for (final Quest quest : chapter.quests) {
                teamData.checkAutoCompletion(quest);
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerClone(final PlayerEvent.Clone event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP) {
            event.getEntityPlayer().field_71069_bz.func_75132_a((IContainerListener)new FTBQuestsInventoryListener((EntityPlayerMP)event.getEntityPlayer()));
        }
    }
    
    @SubscribeEvent
    public static void onPlayerChangedDimension(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerChangedDimensionEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)event.player);
            if (data != null) {
                for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
                    for (final Quest quest : chapter.quests) {
                        for (final Task task : quest.tasks) {
                            if (task instanceof DimensionTask) {
                                data.getTaskData(task).submitTask((EntityPlayerMP)event.player);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onContainerOpened(final PlayerContainerEvent.Open event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP && !(event.getContainer() instanceof ContainerPlayer)) {
            event.getContainer().func_75132_a((IContainerListener)new FTBQuestsInventoryListener((EntityPlayerMP)event.getEntityPlayer()));
        }
    }
    
    @SubscribeEvent
    public static void onTeamChanged(final ForgeTeamChangedEvent event) {
        final ServerQuestData oldData = get(event.getOldTeam());
        final ServerQuestData newData = get(event.getTeam());
        newData.progressCache = null;
        newData.areDependenciesCompleteCache = null;
        for (final TaskData oldTaskData : oldData.taskData.values()) {
            final TaskData newTaskData = newData.getTaskData(oldTaskData.task);
            newTaskData.setProgress(Math.max(oldTaskData.progress, newTaskData.progress));
        }
    }
    
    private ServerQuestData(final ForgeTeam t) {
        this.team = t;
    }
    
    public String getId() {
        return "ftbquests";
    }
    
    @Override
    public short getTeamUID() {
        return this.team.getUID();
    }
    
    @Override
    public String getTeamID() {
        return this.team.getId();
    }
    
    @Override
    public ITextComponent getDisplayName() {
        return this.team.getTitle();
    }
    
    @Override
    public QuestFile getFile() {
        return ServerQuestFile.INSTANCE;
    }
    
    @Override
    public List<EntityPlayerMP> getOnlineMembers() {
        return this.team.getOnlineMembers();
    }
    
    @Override
    public void markDirty() {
        this.team.markDirty();
    }
    
    @Override
    public boolean setRewardClaimed(final UUID player, final Reward reward) {
        if (super.setRewardClaimed(player, reward)) {
            this.markDirty();
            new MessageClaimRewardResponse(this.getTeamUID(), player, reward.id).sendToAll();
            return true;
        }
        return false;
    }
    
    public void claimReward(final EntityPlayerMP player, final Reward reward, final boolean notify) {
        if (this.setRewardClaimed(player.func_110124_au(), reward)) {
            reward.claim(player, notify);
        }
    }
    
    private void writeData(final NBTTagCompound nbt) {
        NBTTagCompound nbt2 = new NBTTagCompound();
        for (final TaskData data : this.taskData.values()) {
            if (data.isStarted()) {
                final String key = QuestObjectBase.getCodeString(data.task);
                if (data.progress <= 127L) {
                    nbt2.func_74774_a(key, (byte)data.progress);
                }
                else if (data.progress <= 32767L) {
                    nbt2.func_74777_a(key, (short)data.progress);
                }
                else if (data.progress <= 2147483647L) {
                    nbt2.func_74768_a(key, (int)data.progress);
                }
                else {
                    nbt2.func_74772_a(key, data.progress);
                }
            }
        }
        nbt.func_74782_a("Tasks", (NBTBase)nbt2);
        if (!this.claimedTeamRewards.isEmpty()) {
            nbt.func_74783_a("ClaimedTeamRewards", this.claimedTeamRewards.toIntArray());
        }
        if (!this.claimedPlayerRewards.isEmpty()) {
            nbt2 = new NBTTagCompound();
            for (final Map.Entry<UUID, IntOpenHashSet> entry : this.claimedPlayerRewards.entrySet()) {
                if (!entry.getValue().isEmpty()) {
                    nbt2.func_74783_a(StringUtils.fromUUID((UUID)entry.getKey()), entry.getValue().toIntArray());
                }
            }
            if (!nbt2.func_82582_d()) {
                nbt.func_74782_a("ClaimedPlayerRewards", (NBTBase)nbt2);
            }
        }
    }
    
    private void readData(final NBTTagCompound nbt) {
        NBTTagCompound nbt2 = nbt.func_74775_l("Tasks");
        for (final String s : nbt2.func_150296_c()) {
            final Task task = ServerQuestFile.INSTANCE.getTask(ServerQuestFile.INSTANCE.getID(s));
            if (task != null) {
                ((TaskData)this.taskData.get(task.id)).readProgress(nbt2.func_74763_f(s));
            }
        }
        this.claimedTeamRewards.clear();
        for (final int r : nbt.func_74759_k("ClaimedTeamRewards")) {
            this.claimedTeamRewards.add(r);
        }
        this.claimedPlayerRewards.clear();
        nbt2 = nbt.func_74775_l("ClaimedPlayerRewards");
        for (final String s : nbt2.func_150296_c()) {
            final UUID id = StringUtils.fromString(s);
            if (id != null) {
                final int[] ar = nbt2.func_74759_k(s);
                if (ar.length <= 0) {
                    continue;
                }
                final IntOpenHashSet set = new IntOpenHashSet(ar.length);
                for (final int r2 : ar) {
                    set.add(r2);
                }
                this.claimedPlayerRewards.put(id, set);
            }
        }
    }
    
    @Override
    public void checkAutoCompletion(final Quest quest) {
        if (quest.rewards.isEmpty() || !quest.isComplete(this)) {
            return;
        }
        List<EntityPlayerMP> online = null;
        for (final Reward reward : quest.rewards) {
            final RewardAutoClaim auto = reward.getAutoClaimType();
            if (auto != RewardAutoClaim.DISABLED) {
                if (online == null) {
                    online = new ArrayList<EntityPlayerMP>();
                    for (final ForgePlayer player : this.team.getMembers()) {
                        if (player.isOnline()) {
                            online.add(player.getPlayer());
                        }
                    }
                    if (online.isEmpty()) {
                        return;
                    }
                }
                for (final EntityPlayerMP player2 : online) {
                    this.claimReward(player2, reward, auto == RewardAutoClaim.ENABLED);
                }
            }
        }
    }
}
