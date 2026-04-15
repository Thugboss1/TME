// 
// Decompiled by Procyon v0.6.0
// 

package appeng.loot;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.item.Item;
import appeng.api.definitions.IMaterials;
import net.minecraft.world.storage.loot.conditions.RandomChance;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.RandomValueRange;
import net.minecraft.world.storage.loot.functions.SetMetadata;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootPool;
import appeng.api.AEApi;
import net.minecraft.world.storage.loot.LootTableList;
import net.minecraftforge.event.LootTableLoadEvent;

public class ChestLoot
{
    @SubscribeEvent
    public void loadLootTable(final LootTableLoadEvent event) {
        if (event.getName() == LootTableList.field_186424_f) {
            final IMaterials materials = AEApi.instance().definitions().materials();
            materials.certusQuartzCrystal().maybeStack(1).ifPresent(is -> {
                event.getTable();
                new(net.minecraft.world.storage.loot.LootPool.class)();
                final LootEntry[] array = { null };
                new(net.minecraft.world.storage.loot.LootEntryItem.class)();
                is.func_77973_b();
                final LootFunction[] array2 = { null };
                new SetMetadata((LootCondition[])null, new RandomValueRange((float)is.func_77952_i()));
                final SetMetadata setMetadata;
                final Object o;
                array2[o] = (LootFunction)setMetadata;
                final Item item;
                final int n;
                final int n2;
                new LootEntryItem(item, n, n2, array2, new LootCondition[] { (LootCondition)new RandomChance(1.0f) }, "AE2 Crystal_" + is.func_77952_i());
                final LootEntry lootEntry;
                final int n3;
                array[n3] = lootEntry;
                new LootPool(array, new LootCondition[0], new RandomValueRange(1.0f, 4.0f), new RandomValueRange(0.0f, 2.0f), "AE2 Crystals");
                final LootPool lootPool;
                final LootTable lootTable;
                lootTable.addPool(lootPool);
                return;
            });
            materials.certusQuartzDust().maybeStack(1).ifPresent(is -> {
                event.getTable();
                new(net.minecraft.world.storage.loot.LootPool.class)();
                final LootEntryItem[] array3 = { null };
                new(net.minecraft.world.storage.loot.LootEntryItem.class)();
                is.func_77973_b();
                final LootFunction[] array4 = { null };
                new SetMetadata((LootCondition[])null, new RandomValueRange((float)is.func_77952_i()));
                final SetMetadata setMetadata2;
                final Object o2;
                array4[o2] = (LootFunction)setMetadata2;
                final Item item2;
                final int n4;
                final int n5;
                new LootEntryItem(item2, n4, n5, array4, new LootCondition[] { (LootCondition)new RandomChance(1.0f) }, "AE2 Dust_" + is.func_77952_i());
                final LootEntryItem lootEntryItem;
                final int n6;
                array3[n6] = lootEntryItem;
                new LootPool((LootEntry[])array3, new LootCondition[0], new RandomValueRange(1.0f, 4.0f), new RandomValueRange(0.0f, 2.0f), "AE2 DUSTS");
                final LootPool lootPool2;
                final LootTable lootTable2;
                lootTable2.addPool(lootPool2);
            });
        }
    }
}
