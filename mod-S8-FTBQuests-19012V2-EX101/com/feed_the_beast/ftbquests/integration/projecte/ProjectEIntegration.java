// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.projecte;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.item.ItemStack;
import com.feed_the_beast.ftbquests.item.FTBQuestsItems;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.quest.task.TaskType;

public class ProjectEIntegration
{
    public static TaskType EMC_TASK;
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)ProjectEIntegration.class);
        FMLInterModComms.sendMessage("projecte", "nbtwhitelist", new ItemStack(FTBQuestsItems.SCREEN));
        FMLInterModComms.sendMessage("projecte", "nbtwhitelist", new ItemStack(FTBQuestsItems.PROGRESS_SCREEN));
        FMLInterModComms.sendMessage("projecte", "nbtwhitelist", new ItemStack(FTBQuestsItems.LOOTCRATE));
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(ProjectEIntegration.EMC_TASK = ((TaskType)new TaskType(EMCTask::new).setRegistryName("emc")).setIcon(Icon.getIcon("projecte:items/transmute_tablet"))));
    }
}
