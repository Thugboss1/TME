// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import com.feed_the_beast.ftbquests.events.TaskStartedEvent;
import java.util.Iterator;
import com.feed_the_beast.ftbquests.events.ObjectCompletedEvent;
import com.feed_the_beast.ftbquests.events.CustomRewardEvent;
import dev.latvian.kubejs.event.EventJS;
import dev.latvian.kubejs.event.EventsJS;
import com.feed_the_beast.ftbquests.events.CustomTaskEvent;
import dev.latvian.kubejs.player.PlayerDataJS;
import dev.latvian.kubejs.player.AttachPlayerDataEvent;
import dev.latvian.kubejs.script.BindingsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import dev.latvian.kubejs.script.DataType;
import dev.latvian.kubejs.documentation.DocumentationEvent;
import net.minecraftforge.common.MinecraftForge;

public class KubeJSIntegration
{
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)KubeJSIntegration.class);
    }
    
    @SubscribeEvent
    public static void registerDocumentation(final DocumentationEvent event) {
        event.registerAttachedData(DataType.PLAYER, "ftbquests", (Class)FTBQuestsKubeJSPlayerData.class);
        event.registerEvent("ftbquests.custom_task", (Class)CustomTaskEventJS.class).doubleParam("id").canCancel();
        event.registerEvent("ftbquests.custom_reward", (Class)CustomRewardEventJS.class).doubleParam("id").canCancel();
        event.registerEvent("ftbquests.completed", (Class)QuestObjectCompletedEventJS.class).doubleParam("id|tag");
        event.registerEvent("ftbquests.started", (Class)TaskStartedEventJS.class).doubleParam("id|tag");
    }
    
    @SubscribeEvent
    public static void registerBindings(final BindingsEvent event) {
        event.add("ftbquests", (Object)new FTBQuestsKubeJSWrapper());
    }
    
    @SubscribeEvent
    public static void attachPlayerData(final AttachPlayerDataEvent event) {
        event.add("ftbquests", (Object)new FTBQuestsKubeJSPlayerData((PlayerDataJS)event.getParent()));
    }
    
    @SubscribeEvent
    public static void onCustomTask(final CustomTaskEvent event) {
        if (EventsJS.postDouble("ftbquests.custom_task", event.getTask().toString(), (EventJS)new CustomTaskEventJS(event))) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onCustomReward(final CustomRewardEvent event) {
        if (EventsJS.postDouble("ftbquests.custom_reward", event.getReward().toString(), (EventJS)new CustomRewardEventJS(event))) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onCompleted(final ObjectCompletedEvent event) {
        final QuestObjectCompletedEventJS e = new QuestObjectCompletedEventJS(event);
        EventsJS.postDouble("ftbquests.completed", event.getObject().toString(), (EventJS)e);
        for (final String tag : event.getObject().getTags()) {
            EventsJS.post("ftbquests.completed." + tag, (EventJS)e);
        }
    }
    
    @SubscribeEvent
    public static void onTaskStarted(final TaskStartedEvent event) {
        final TaskStartedEventJS e = new TaskStartedEventJS(event);
        EventsJS.postDouble("ftbquests.started", event.getTaskData().task.toString(), (EventJS)e);
        for (final String tag : event.getTaskData().task.getTags()) {
            EventsJS.post("ftbquests.started." + tag, (EventJS)e);
        }
    }
}
