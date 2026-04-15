// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest;

import java.util.Iterator;
import java.util.Collection;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.task.Task;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;
import net.minecraft.util.text.ITextComponent;
import java.util.HashMap;
import it.unimi.dsi.fastutil.ints.Int2ByteOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.UUID;
import java.util.Map;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

public abstract class QuestData
{
    public final Int2ObjectOpenHashMap<TaskData> taskData;
    public final Map<UUID, IntOpenHashSet> claimedPlayerRewards;
    public final IntOpenHashSet claimedTeamRewards;
    public Int2ByteOpenHashMap progressCache;
    public Int2ByteOpenHashMap areDependenciesCompleteCache;
    
    protected QuestData() {
        this.taskData = (Int2ObjectOpenHashMap<TaskData>)new Int2ObjectOpenHashMap();
        this.claimedPlayerRewards = new HashMap<UUID, IntOpenHashSet>();
        this.claimedTeamRewards = new IntOpenHashSet();
        this.progressCache = null;
        this.areDependenciesCompleteCache = null;
    }
    
    public abstract short getTeamUID();
    
    public abstract String getTeamID();
    
    public abstract ITextComponent getDisplayName();
    
    public abstract QuestFile getFile();
    
    public abstract List<? extends EntityPlayer> getOnlineMembers();
    
    public void markDirty() {
    }
    
    public TaskData getTaskData(final Task task) {
        final TaskData data = (TaskData)this.taskData.get(task.id);
        if (data == null) {
            return task.createData(this);
        }
        return data;
    }
    
    @Override
    public String toString() {
        return this.getTeamID();
    }
    
    public void removeTask(final Task task) {
        this.taskData.remove(task.id);
    }
    
    public void createTaskData(final Task task) {
        this.taskData.put(task.id, (Object)task.createData(this));
    }
    
    public boolean isRewardClaimed(final UUID player, final Reward reward) {
        if (reward.isTeamReward()) {
            return this.claimedTeamRewards.contains(reward.id);
        }
        final IntOpenHashSet rewards = this.claimedPlayerRewards.get(player);
        return rewards != null && rewards.contains(reward.id);
    }
    
    public void unclaimRewards(final Collection<Reward> rewards) {
        for (final Reward reward : rewards) {
            if (reward.isTeamReward()) {
                this.claimedTeamRewards.rem(reward.id);
            }
            else {
                final Iterator<IntOpenHashSet> iterator = this.claimedPlayerRewards.values().iterator();
                while (iterator.hasNext()) {
                    final IntOpenHashSet set = iterator.next();
                    if (set != null && set.rem(reward.id) && set.isEmpty()) {
                        iterator.remove();
                    }
                }
            }
        }
        this.markDirty();
    }
    
    public boolean setRewardClaimed(final UUID player, final Reward reward) {
        if (reward.isTeamReward()) {
            if (this.claimedTeamRewards.add(reward.id)) {
                reward.quest.checkRepeatableQuests(this, player);
                return true;
            }
        }
        else {
            IntOpenHashSet set = this.claimedPlayerRewards.get(player);
            if (set == null) {
                set = new IntOpenHashSet();
            }
            if (set.add(reward.id)) {
                if (set.size() == 1) {
                    this.claimedPlayerRewards.put(player, set);
                }
                reward.quest.checkRepeatableQuests(this, player);
                return true;
            }
        }
        return false;
    }
    
    public void checkAutoCompletion(final Quest quest) {
    }
}
