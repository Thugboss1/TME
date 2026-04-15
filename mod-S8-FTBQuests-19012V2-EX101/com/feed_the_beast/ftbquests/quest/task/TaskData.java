// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.task;

import net.minecraft.entity.player.EntityPlayer;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Iterator;
import java.util.List;
import com.feed_the_beast.ftbquests.util.FTBQuestsInventoryListener;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Collections;
import com.feed_the_beast.ftbquests.FTBQuests;
import com.feed_the_beast.ftblib.FTBLibConfig;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.feed_the_beast.ftbquests.events.TaskStartedEvent;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.net.MessageUpdateTaskProgress;
import com.feed_the_beast.ftbquests.quest.ChangeProgress;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public class TaskData<T extends Task> implements ICapabilityProvider, IItemHandler
{
    public final T task;
    public final QuestData data;
    public long progress;
    private boolean taskCompleted;
    
    public TaskData(final T q, final QuestData d) {
        this.progress = 0L;
        this.taskCompleted = false;
        this.task = q;
        this.data = d;
    }
    
    public final void readProgress(final long p) {
        this.progress = Math.max(0L, Math.min(p, this.task.getMaxProgress()));
        this.taskCompleted = this.isComplete();
    }
    
    public final void setProgress(long p) {
        p = Math.max(0L, Math.min(p, this.task.getMaxProgress()));
        if (this.progress != p) {
            final long prevProgress = this.progress;
            this.progress = p;
            this.taskCompleted = false;
            this.task.quest.chapter.file.clearCachedProgress();
            if (this.data instanceof ServerQuestData) {
                if (ChangeProgress.sendUpdates) {
                    new MessageUpdateTaskProgress(this.data.getTeamUID(), this.task.id, this.progress).sendToAll();
                }
                if (p == 0L) {
                    MinecraftForge.EVENT_BUS.post((Event)new TaskStartedEvent(this));
                }
                if (FTBLibConfig.debugging.print_more_info) {
                    FTBQuests.LOGGER.info("Changed progress for " + this.data.getTeamID() + ":" + this.task + " (" + this.task.getType().getRegistryName() + ") from " + prevProgress + " to " + this.progress + "/" + this.task.getMaxProgress());
                }
                if (!this.taskCompleted && this.isComplete()) {
                    this.taskCompleted = true;
                    final List<EntityPlayerMP> onlineMembers = ((ServerQuestData)this.data).team.getOnlineMembers();
                    List<EntityPlayerMP> notifiedPlayers;
                    if (!this.task.quest.chapter.alwaysInvisible && !this.task.quest.canRepeat && ChangeProgress.sendNotifications.get(ChangeProgress.sendUpdates)) {
                        notifiedPlayers = onlineMembers;
                    }
                    else {
                        notifiedPlayers = Collections.emptyList();
                    }
                    this.task.onCompleted(this.data, onlineMembers, notifiedPlayers);
                    if (this.progress > prevProgress) {
                        for (final EntityPlayerMP player : onlineMembers) {
                            FTBQuestsInventoryListener.detect(player, ItemStack.field_190927_a, this.task.id);
                        }
                    }
                }
            }
            this.data.markDirty();
        }
    }
    
    public final void addProgress(final long p) {
        this.setProgress(this.progress + p);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return false;
    }
    
    @Nullable
    public <C> C getCapability(final Capability<C> capability, @Nullable final EnumFacing facing) {
        return null;
    }
    
    public final int getRelativeProgress() {
        final long max = this.task.getMaxProgress();
        if (max <= 0L) {
            return 0;
        }
        if (this.progress <= 0L) {
            return 0;
        }
        if (this.progress >= max) {
            return 100;
        }
        return (int)Math.max(1.0, this.progress * 100.0 / max);
    }
    
    public final boolean isComplete() {
        final long max = this.task.getMaxProgress();
        return max > 0L && this.progress >= max;
    }
    
    public final boolean isStarted() {
        return this.progress > 0L && this.task.getMaxProgress() > 0L;
    }
    
    public String getProgressString() {
        return StringUtils.formatDouble((double)this.progress, true);
    }
    
    @Override
    public String toString() {
        return this.data.toString() + "#" + this.task;
    }
    
    public ItemStack insertItem(final ItemStack stack, final boolean singleItem, final boolean simulate, @Nullable final EntityPlayer player) {
        return stack;
    }
    
    public final int getSlots() {
        return 1;
    }
    
    public final ItemStack getStackInSlot(final int slot) {
        return ItemStack.field_190927_a;
    }
    
    public final ItemStack insertItem(final int slot, final ItemStack stack, final boolean simulate) {
        if (this.task.canInsertItem() && this.task.getMaxProgress() > 0L && this.progress < this.task.getMaxProgress() && !stack.func_190926_b()) {
            return this.insertItem(stack, false, simulate, null);
        }
        return stack;
    }
    
    public final ItemStack extractItem(final int slot, final int amount, final boolean simulate) {
        return ItemStack.field_190927_a;
    }
    
    public int getSlotLimit(final int slot) {
        return 64;
    }
    
    public void submitTask(final EntityPlayerMP player, final ItemStack item) {
        if (!this.task.canInsertItem() || !item.func_190926_b()) {
            return;
        }
        boolean changed = false;
        for (int i = 0; i < player.field_71071_by.field_70462_a.size(); ++i) {
            final ItemStack stack = (ItemStack)player.field_71071_by.field_70462_a.get(i);
            final ItemStack stack2 = this.insertItem(stack, false, false, (EntityPlayer)player);
            if (!ItemStack.func_77989_b(stack, stack2)) {
                changed = true;
                player.field_71071_by.field_70462_a.set(i, (Object)stack2);
            }
        }
        if (changed) {
            player.field_71071_by.func_70296_d();
            player.field_71070_bA.func_75142_b();
        }
    }
    
    public final void submitTask(final EntityPlayerMP player) {
        this.submitTask(player, ItemStack.field_190927_a);
    }
}
