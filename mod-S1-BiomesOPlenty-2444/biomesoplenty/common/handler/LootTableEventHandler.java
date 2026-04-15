// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.storage.loot.LootPool;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.event.LootTableLoadEvent;

public class LootTableEventHandler
{
    @SubscribeEvent
    public void onLootTableLoad(final LootTableLoadEvent event) {
        if (event.getName().equals((Object)LootTableList.field_186420_b)) {
            final LootPool main = event.getTable().getPool("main");
            if (main != null) {
                main.addEntry((LootEntry)new LootEntryItem(BOPItems.pear, 4, 2, new LootFunction[0], new LootCondition[0], "biomesoplenty:pear"));
                main.addEntry((LootEntry)new LootEntryItem(BOPItems.peach, 4, 2, new LootFunction[0], new LootCondition[0], "biomesoplenty:peach"));
                main.addEntry((LootEntry)new LootEntryItem(BOPItems.persimmon, 4, 2, new LootFunction[0], new LootCondition[0], "biomesoplenty:persimmon"));
            }
        }
    }
}
