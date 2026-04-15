// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.gamestages;

import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.task.Task;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import net.minecraft.entity.Entity;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.darkhax.gamestages.event.GameStageEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.quest.reward.RewardType;
import com.feed_the_beast.ftbquests.quest.task.TaskType;

public class GameStagesIntegration
{
    public static TaskType GAMESTAGE_TASK;
    public static RewardType GAMESTAGE_REWARD;
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)GameStagesIntegration.class);
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(GameStagesIntegration.GAMESTAGE_TASK = ((TaskType)new TaskType(GameStageTask::new).setRegistryName("gamestage")).setIcon(GuiIcons.CONTROLLER)));
    }
    
    @SubscribeEvent
    public static void registerRewards(final RegistryEvent.Register<RewardType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(GameStagesIntegration.GAMESTAGE_REWARD = ((RewardType)new RewardType(GameStageReward::new).setRegistryName("gamestage")).setIcon(GuiIcons.CONTROLLER)));
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        if (event.player instanceof EntityPlayerMP) {
            checkStages((EntityPlayerMP)event.player);
        }
    }
    
    @SubscribeEvent
    public static void onGameStageAdded(final GameStageEvent.Added event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP) {
            checkStages((EntityPlayerMP)event.getEntityPlayer());
        }
    }
    
    @SubscribeEvent
    public static void onGameStageRemoved(final GameStageEvent.Removed event) {
        if (event.getEntityPlayer() instanceof EntityPlayerMP) {
            checkStages((EntityPlayerMP)event.getEntityPlayer());
        }
    }
    
    private static void checkStages(final EntityPlayerMP player) {
        final QuestData data = (ServerQuestFile.INSTANCE == null) ? null : ServerQuestFile.INSTANCE.getData((Entity)player);
        if (data != null) {
            for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
                for (final Quest quest : chapter.quests) {
                    if (quest.canStartTasks(data)) {
                        for (final Task task : quest.tasks) {
                            if (task instanceof GameStageTask) {
                                data.getTaskData(task).submitTask(player);
                            }
                        }
                    }
                }
            }
        }
    }
}
