// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.Set;
import com.rwtema.extrautils2.utils.XURandom;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.HashMultimap;

public class DropsHandler
{
    public static HashMultimap<IBlockState, Pair<ItemStack, Double>> drops2add;
    public static HashMultimap<ResourceLocation, LootPool> lootDrops;
    
    public static void registerDrops(final IBlockState state, final ItemStack stack, final double propability) {
        DropsHandler.drops2add.put((Object)state, (Object)Pair.of((Object)stack, (Object)propability));
    }
    
    @SubscribeEvent
    public void onDrop(final BlockEvent.HarvestDropsEvent event) {
        if (event.isSilkTouching()) {
            return;
        }
        final Set<Pair<ItemStack, Double>> pairs = DropsHandler.drops2add.get((Object)event.getState());
        if (pairs != null) {
            for (final Pair<ItemStack, Double> pair : pairs) {
                final double probability = (double)pair.getRight() * event.getDropChance();
                while (XURandom.rand.nextDouble() < probability) {
                    event.getDrops().add(((ItemStack)pair.getLeft()).func_77946_l());
                }
            }
        }
    }
    
    @SubscribeEvent
    public void registerLoot(final LootTableLoadEvent event) {
        final Set<LootPool> stacks = DropsHandler.lootDrops.get((Object)event.getName());
        if (stacks.isEmpty()) {
            return;
        }
        for (final LootPool pool : stacks) {
            event.getTable().addPool(pool);
        }
    }
    
    static {
        DropsHandler.drops2add = (HashMultimap<IBlockState, Pair<ItemStack, Double>>)HashMultimap.create();
        DropsHandler.lootDrops = (HashMultimap<ResourceLocation, LootPool>)HashMultimap.create();
        MinecraftForge.EVENT_BUS.register((Object)new DropsHandler());
    }
}
