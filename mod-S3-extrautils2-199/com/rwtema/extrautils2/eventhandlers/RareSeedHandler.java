// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.eventhandlers;

import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraftforge.common.ForgeHooks;
import gnu.trove.procedure.TObjectDoubleProcedure;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Iterator;
import net.minecraftforge.common.MinecraftForge;
import com.rwtema.extrautils2.utils.XURandom;
import net.minecraft.item.ItemStack;
import gnu.trove.map.hash.TObjectDoubleHashMap;
import net.minecraft.util.WeightedRandom;
import java.util.List;

public class RareSeedHandler
{
    private static final List<WeightedRandom.Item> seedEntries;
    private static final TObjectDoubleHashMap<WeightedRandom.Item> probabilities;
    
    public static void register(final ItemStack seed, final double probability) {
        final int p = -Math.abs(XURandom.rand.nextInt() | 0x57EF);
        MinecraftForge.addGrassSeed(seed, p);
        WeightedRandom.Item item = null;
        for (final WeightedRandom.Item seedEntry : RareSeedHandler.seedEntries) {
            if (seedEntry.field_76292_a == p) {
                if (item != null) {
                    throw new RuntimeException("Unable to register seed entry");
                }
                item = seedEntry;
            }
        }
        if (item == null) {
            throw new RuntimeException("Unable to register seed entry");
        }
        item.field_76292_a = 0;
        RareSeedHandler.probabilities.put((Object)item, probability);
    }
    
    @SubscribeEvent
    public void tick(final TickEvent.ServerTickEvent event) {
        this.recalcProb();
    }
    
    @SubscribeEvent
    public void onDrops(final BlockEvent.HarvestDropsEvent event) {
        this.recalcProb();
    }
    
    public void recalcProb() {
        RareSeedHandler.probabilities.forEachEntry((TObjectDoubleProcedure)new TObjectDoubleProcedure<WeightedRandom.Item>() {
            public boolean execute(final WeightedRandom.Item a, final double b) {
                a.field_76292_a = 0;
                return true;
            }
        });
        int i = 0;
        for (int i2 = 0; i2 < RareSeedHandler.seedEntries.size(); ++i2) {
            final WeightedRandom.Item entry = RareSeedHandler.seedEntries.get(i2);
            i += entry.field_76292_a;
        }
        final int totalWeight = i;
        RareSeedHandler.probabilities.forEachEntry((TObjectDoubleProcedure)new TObjectDoubleProcedure<WeightedRandom.Item>() {
            public boolean execute(final WeightedRandom.Item a, final double b) {
                final double k = b * totalWeight;
                int w = (int)Math.floor(k);
                final double p = k - w;
                if (XURandom.rand.nextDouble() < p) {
                    ++w;
                }
                a.field_76292_a = w;
                return true;
            }
        });
    }
    
    static {
        seedEntries = (List)ObfuscationReflectionHelper.getPrivateValue((Class)ForgeHooks.class, (Object)null, new String[] { "seedList" });
        probabilities = new TObjectDoubleHashMap();
        MinecraftForge.EVENT_BUS.register((Object)new RareSeedHandler());
    }
}
