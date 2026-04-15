// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.quarry;

import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import java.util.function.Function;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import com.google.common.collect.ImmutableMap;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.world.storage.loot.LootContext;
import net.minecraft.world.WorldServer;
import java.util.Iterator;
import java.util.Random;
import java.util.Map;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.ITickable;
import com.rwtema.extrautils2.tile.TilePower;

public class TileTreasure extends TilePower implements ITickable
{
    public static final ResourceLocation CHESTS_RECORDS;
    public static final Map<String, Integer> LOCATIONS_AND_WEIGHTS;
    
    public static <T> T getRandomValueFromWeightedMap(final Random rand, final Map<T, Integer> map) {
        final int totalWeight = map.values().stream().mapToInt(Integer::intValue).sum();
        int n = rand.nextInt(totalWeight);
        T s = null;
        for (final Map.Entry<T, Integer> entry : map.entrySet()) {
            s = entry.getKey();
            n -= entry.getValue();
            if (n <= 0) {
                break;
            }
        }
        return s;
    }
    
    @Override
    public void onPowerChanged() {
    }
    
    public float getPower() {
        return 0.0f;
    }
    
    public void func_73660_a() {
        final String s = getRandomValueFromWeightedMap(this.field_145850_b.field_73012_v, TileTreasure.LOCATIONS_AND_WEIGHTS);
        final LootTable lootTable = this.field_145850_b.func_184146_ak().func_186521_a(new ResourceLocation(s));
        final LootContext.Builder lootcontext$builder = new LootContext.Builder((WorldServer)this.field_145850_b);
        lootcontext$builder.func_186469_a(0.0f);
        lootTable.func_186462_a(this.field_145850_b.field_73012_v, lootcontext$builder.func_186471_a());
    }
    
    static {
        CHESTS_RECORDS = new ResourceLocation("extrautils2", "chests/records");
        LOCATIONS_AND_WEIGHTS = (Map)ImmutableMap.builder().put((Object)"chests/simple_dungeon", (Object)20).put((Object)"chests/village_blacksmith", (Object)10).put((Object)"chests/abandoned_mineshaft", (Object)10).put((Object)"chests/spawn_bonus_chest", (Object)5).put((Object)"chests/desert_pyramid", (Object)5).put((Object)"chests/igloo_chest", (Object)5).put((Object)"chests/jungle_temple", (Object)5).put((Object)"chests/stronghold_library", (Object)2).put((Object)"chests/stronghold_crossing", (Object)2).put((Object)"chests/stronghold_corridor", (Object)2).put((Object)"chests/woodland_mansion", (Object)2).put((Object)"chests/end_city_treasure", (Object)1).put((Object)"chests/nether_bridge", (Object)1).put((Object)TileTreasure.CHESTS_RECORDS.toString(), (Object)1).build();
        MinecraftForge.EVENT_BUS.register((Object)new Object() {
            @SubscribeEvent
            public void registerLoot(final LootTableLoadEvent event) {
                if (TileTreasure.CHESTS_RECORDS.equals((Object)event.getName())) {
                    final LootEntry[] lootEntries = (LootEntry[])OreDictionary.getOres("record").stream().map(ItemStack::func_77973_b).map(i -> new LootEntryItem(i, 1, 0, new LootFunction[0], new LootCondition[0], i.func_77658_a())).toArray(LootEntry[]::new);
                    event.getTable().addPool(new LootPool(lootEntries, new LootCondition[0], new RandomValueRange(1.0f, 3.0f), new RandomValueRange(0.0f, 0.0f), "records"));
                }
            }
        });
    }
}
