// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.ic2;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.quest.task.TaskType;

public class IC2Integration
{
    public static TaskType EU_TASK;
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)IC2Integration.class);
        GameRegistry.registerTileEntity((Class)TileTaskScreenCoreIC2.class, new ResourceLocation("ftbquests", "screen_core_ic2"));
        GameRegistry.registerTileEntity((Class)TileTaskScreenPartIC2.class, new ResourceLocation("ftbquests", "screen_part_ic2"));
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(IC2Integration.EU_TASK = ((TaskType)new TaskType(IC2EnergyTask::new).setRegistryName("ic2_energy")).setIcon(Icon.getIcon(IC2EnergyTask.FULL_TEXTURE.toString()).combineWith(Icon.getIcon(IC2EnergyTask.EMPTY_TEXTURE.toString())))));
    }
}
