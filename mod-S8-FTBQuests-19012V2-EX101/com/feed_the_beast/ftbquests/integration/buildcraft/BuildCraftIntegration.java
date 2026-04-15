// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.buildcraft;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.quest.task.TaskType;

public class BuildCraftIntegration
{
    public static TaskType MJ_TASK;
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)BuildCraftIntegration.class);
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(BuildCraftIntegration.MJ_TASK = ((TaskType)new TaskType(MJTask::new).setRegistryName("buildcraft_mj")).setIcon(Icon.getIcon(MJTask.EMPTY_TEXTURE.toString()).combineWith(Icon.getIcon(MJTask.FULL_TEXTURE.toString())))));
    }
}
