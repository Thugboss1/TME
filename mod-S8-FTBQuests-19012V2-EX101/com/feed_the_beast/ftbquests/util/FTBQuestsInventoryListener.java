// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.util;

import net.minecraft.inventory.IInventory;
import net.minecraft.util.NonNullList;
import net.minecraft.inventory.Container;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.entity.Entity;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IContainerListener;

public class FTBQuestsInventoryListener implements IContainerListener
{
    public final EntityPlayerMP player;
    
    public FTBQuestsInventoryListener(final EntityPlayerMP p) {
        this.player = p;
    }
    
    public static void detect(final EntityPlayerMP player, final ItemStack item, final int sourceTask) {
        if (ServerQuestFile.INSTANCE == null) {
            return;
        }
        final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)player);
        if (data == null) {
            return;
        }
        for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
            for (final Quest quest : chapter.quests) {
                if (hasSubmitTasks(quest) && quest.canStartTasks(data)) {
                    for (final Task task : quest.tasks) {
                        if (task.id != sourceTask && task.submitItemsOnInventoryChange()) {
                            data.getTaskData(task).submitTask(player, item);
                        }
                    }
                }
            }
        }
    }
    
    private static boolean hasSubmitTasks(final Quest quest) {
        for (final Task task : quest.tasks) {
            if (task.submitItemsOnInventoryChange()) {
                return true;
            }
        }
        return false;
    }
    
    public void func_71110_a(final Container container, final NonNullList<ItemStack> itemsList) {
        detect(this.player, ItemStack.field_190927_a, 0);
    }
    
    public void func_71111_a(final Container container, final int index, final ItemStack stack) {
        if (!stack.func_190926_b() && container.func_75139_a(index).field_75224_c == this.player.field_71071_by) {
            detect(this.player, ItemStack.field_190927_a, 0);
        }
    }
    
    public void func_71112_a(final Container container, final int id, final int value) {
    }
    
    public void func_175173_a(final Container container, final IInventory inventory) {
    }
}
