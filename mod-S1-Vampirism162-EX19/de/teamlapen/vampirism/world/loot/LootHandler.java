// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world.loot;

import com.google.common.collect.Lists;
import com.google.common.collect.ImmutableList;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootEntryTable;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.LootTableLoadEvent;
import java.util.Iterator;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.conditions.LootConditionManager;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.functions.LootFunctionManager;
import net.minecraft.world.storage.loot.LootTableList;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public class LootHandler
{
    public static final ResourceLocation STRUCTURE_VAMPIRE_DUNGEON;
    public static final ResourceLocation STRUCTURE_VILLAGE_TRAINER;
    public static final ResourceLocation BASIC_VAMPIRE;
    public static final ResourceLocation BASIC_HUNTER;
    public static final ResourceLocation ADVANCED_VAMPIRE;
    public static final ResourceLocation ADVANCED_HUNTER;
    public static final ResourceLocation VAMPIRE_BARON;
    public static final ResourceLocation GHOST;
    private static final List<String> INJECTION_TABLES;
    private static final List<String> STRUCTURE_TABLES;
    private static final LootHandler instance;
    private int injected;
    
    public static LootHandler getInstance() {
        return LootHandler.instance;
    }
    
    private static ResourceLocation register(final String s) {
        final ResourceLocation loc = new ResourceLocation("vampirism", s);
        LootTableList.func_186375_a(loc);
        return loc;
    }
    
    public static ResourceLocation addStructureLootTable(final String name) {
        final String rs_id = "structure/" + name;
        LootHandler.STRUCTURE_TABLES.add(rs_id);
        final ResourceLocation id = new ResourceLocation(rs_id);
        LootTableList.func_186375_a(id);
        return id;
    }
    
    private LootHandler() {
        this.injected = 0;
        for (final String s : LootHandler.INJECTION_TABLES) {
            LootTableList.func_186375_a(new ResourceLocation("vampirism", s));
        }
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new AddBookNbt.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new SetItemTier.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new SetItemBloodCharge.Serializer());
        LootFunctionManager.func_186582_a((LootFunction.Serializer)new SetMetaBasedOnLevel.Serializer());
        LootConditionManager.func_186639_a((LootCondition.Serializer)new StakeCondition.Serializer());
    }
    
    public boolean checkAndResetInsertedAll() {
        final int i = this.injected;
        this.injected = 0;
        return i >= LootHandler.INJECTION_TABLES.size();
    }
    
    @SubscribeEvent
    public void onLootLoad(final LootTableLoadEvent event) {
        final String prefix = "minecraft:chests/";
        final String name = event.getName().toString();
        if (name.startsWith(prefix)) {
            final String substring;
            final String file = substring = name.substring(name.indexOf(prefix) + prefix.length());
            switch (substring) {
                case "abandoned_mineshaft":
                case "desert_pyramid":
                case "jungle_temple":
                case "stronghold_corridor":
                case "stronghold_library": {
                    event.getTable().addPool(this.getInjectPool(file));
                    ++this.injected;
                    break;
                }
            }
        }
    }
    
    private LootEntryTable getInjectEntry(final String name, final int weight) {
        return new LootEntryTable(new ResourceLocation("vampirism", "inject/" + name), weight, 0, new LootCondition[0], "vampirism_inject_entry");
    }
    
    private LootPool getInjectPool(final String entryName) {
        return new LootPool(new LootEntry[] { (LootEntry)this.getInjectEntry(entryName, 1) }, new LootCondition[0], new RandomValueRange(1.0f), new RandomValueRange(0.0f, 1.0f), "vampirism_inject_pool");
    }
    
    static {
        STRUCTURE_VAMPIRE_DUNGEON = register("vampire_dungeon");
        STRUCTURE_VILLAGE_TRAINER = register("village_trainer");
        BASIC_VAMPIRE = register("entities/basic_vampire");
        BASIC_HUNTER = register("entities/basic_hunter");
        ADVANCED_VAMPIRE = register("entities/advanced_vampire");
        ADVANCED_HUNTER = register("entities/advanced_hunter");
        VAMPIRE_BARON = register("entities/baron");
        GHOST = register("entities/ghost");
        INJECTION_TABLES = (List)ImmutableList.of((Object)"inject/abandoned_mineshaft", (Object)"inject/jungle_temple", (Object)"inject/stronghold_corridor", (Object)"inject/desert_pyramid", (Object)"inject/stronghold_library");
        STRUCTURE_TABLES = Lists.newArrayList();
        instance = new LootHandler();
    }
}
