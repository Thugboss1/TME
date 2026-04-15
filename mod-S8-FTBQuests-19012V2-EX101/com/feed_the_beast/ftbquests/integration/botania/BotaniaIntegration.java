// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.botania;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import com.feed_the_beast.ftbquests.quest.task.TaskType;

public class BotaniaIntegration
{
    public static TaskType MANA_TASK;
    
    public static void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)BotaniaIntegration.class);
        GameRegistry.registerTileEntity((Class)TileTaskScreenCoreBotania.class, new ResourceLocation("ftbquests", "screen_core_botania"));
        GameRegistry.registerTileEntity((Class)TileTaskScreenPartBotania.class, new ResourceLocation("ftbquests", "screen_part_botania"));
    }
    
    @SubscribeEvent
    public static void registerTasks(final RegistryEvent.Register<TaskType> event) {
        event.getRegistry().register((IForgeRegistryEntry)(BotaniaIntegration.MANA_TASK = ((TaskType)new TaskType(ManaTask::new).setRegistryName("botania_mana")).setIcon(Icon.getIcon(ManaTask.FULL_TEXTURE.toString()).combineWith(Icon.getIcon(ManaTask.EMPTY_TEXTURE.toString())))));
    }
}
