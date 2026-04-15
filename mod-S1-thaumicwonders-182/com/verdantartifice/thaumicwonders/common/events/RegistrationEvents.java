// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.events;

import com.verdantartifice.thaumicwonders.common.init.InitEntities;
import net.minecraftforge.fml.common.registry.EntityEntry;
import com.verdantartifice.thaumicwonders.common.init.InitRecipes;
import net.minecraft.item.crafting.IRecipe;
import com.verdantartifice.thaumicwonders.common.init.InitItems;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.verdantartifice.thaumicwonders.proxy.ProxyBlock;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import com.verdantartifice.thaumicwonders.common.init.InitBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "thaumicwonders")
public class RegistrationEvents
{
    @SubscribeEvent
    public static void regsiterBlocks(final RegistryEvent.Register<Block> event) {
        InitBlocks.initBlocks((IForgeRegistry<Block>)event.getRegistry());
        InitBlocks.initTileEntities();
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void registerBlockClient(final RegistryEvent.Register<Block> event) {
        ProxyBlock.setupBlocksClient((IForgeRegistry<Block>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        InitBlocks.initItemBlocks((IForgeRegistry<Item>)event.getRegistry());
        InitItems.initItems((IForgeRegistry<Item>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        InitRecipes.initRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        InitEntities.initEntities((IForgeRegistry<EntityEntry>)event.getRegistry());
    }
}
