// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.customnpcs;

import noppes.npcs.api.event.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import noppes.npcs.api.event.DialogEvent;
import com.feed_the_beast.ftbquests.quest.task.TaskData;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.task.Task;
import net.minecraft.entity.Entity;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import noppes.npcs.api.event.QuestEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.task.TaskType;

public class CustomNPCsIntegration
{
    public static TaskType QUEST_TASK;
    public static TaskType DIALOG_TASK;
    public static TaskType FACTION_TASK;
    public static RewardType QUEST_REWARD;
    public static RewardType MAIL_REWARD;
    public static RewardType FACTION_REWARD;
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)CustomNPCsIntegration.class);
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(CustomNPCsIntegration.QUEST_TASK = ((TaskType)new TaskType(NPCQuestTask::new).setRegistryName("npc_quest")).setIcon(GuiIcons.PLAYER)));
        event.getRegistry().register((IForgeRegistryEntry)(CustomNPCsIntegration.DIALOG_TASK = ((TaskType)new TaskType(NPCDialogTask::new).setRegistryName("npc_dialog")).setIcon(GuiIcons.PLAYER)));
        event.getRegistry().register((IForgeRegistryEntry)(CustomNPCsIntegration.FACTION_TASK = ((TaskType)new TaskType(NPCFactionTask::new).setRegistryName("npc_faction")).setIcon(GuiIcons.PLAYER)));
    }
    
    @SubscribeEvent
    public static void registerRewards(final RegistryEvent.Register<RewardType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(CustomNPCsIntegration.QUEST_REWARD = ((RewardType)new RewardType(NPCQuestReward::new).setRegistryName("npc_quest")).setIcon(GuiIcons.PLAYER)));
        event.getRegistry().register((IForgeRegistryEntry)(CustomNPCsIntegration.MAIL_REWARD = ((RewardType)new RewardType(NPCMailReward::new).setRegistryName("npc_mail")).setIcon(GuiIcons.PLAYER)));
        event.getRegistry().register((IForgeRegistryEntry)(CustomNPCsIntegration.FACTION_REWARD = ((RewardType)new RewardType(NPCFactionReward::new).setRegistryName("npc_faction")).setIcon(GuiIcons.PLAYER)));
    }
    
    @SubscribeEvent
    public static void onQuestEvent(final QuestEvent event) {
        final EntityPlayerMP player = event.player.getMCEntity();
        final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)player);
        if (data == null) {
            return;
        }
        for (final NPCQuestTask task : ServerQuestFile.INSTANCE.collect(NPCQuestTask.class)) {
            final TaskData taskData = data.getTaskData(task);
            if (!taskData.isComplete() && task.npcQuest == event.quest.getId() && task.quest.canStartTasks(data)) {
                taskData.submitTask(player);
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onDialogEvent(final DialogEvent.OpenEvent event) {
        final EntityPlayerMP player = event.player.getMCEntity();
        final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)player);
        if (data == null) {
            return;
        }
        for (final NPCDialogTask task : ServerQuestFile.INSTANCE.collect(NPCDialogTask.class)) {
            final TaskData taskData = data.getTaskData(task);
            if (!taskData.isComplete() && task.npcDialog == event.dialog.getId() && task.quest.canStartTasks(data)) {
                taskData.submitTask(player);
            }
        }
    }
    
    @SubscribeEvent
    public static void onFactionEvent(final PlayerEvent.FactionUpdateEvent event) {
        final EntityPlayerMP player = event.player.getMCEntity();
        final QuestData data = ServerQuestFile.INSTANCE.getData((Entity)player);
        if (data == null) {
            return;
        }
        for (final NPCFactionTask task : ServerQuestFile.INSTANCE.collect(NPCFactionTask.class)) {
            final TaskData taskData = data.getTaskData(task);
            if (!taskData.isComplete() && task.npcFaction == event.faction.getId() && task.quest.canStartTasks(data)) {
                taskData.submitTask(player);
            }
        }
    }
}
