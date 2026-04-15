// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.entry;

import net.minecraft.world.storage.loot.LootEntry;
import net.minecraft.world.storage.loot.LootPool;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.List;
import mezz.jei.api.recipe.IFocus;
import jeresources.registry.DungeonRegistry;
import net.minecraft.item.ItemStack;
import net.minecraft.world.storage.loot.LootEntryTable;
import java.util.function.Consumer;
import net.minecraft.world.storage.loot.LootEntryItem;
import net.minecraft.world.storage.loot.LootTableManager;
import net.minecraft.util.math.MathHelper;
import jeresources.util.LootTableHelper;
import java.util.TreeSet;
import net.minecraft.world.storage.loot.LootTable;
import jeresources.api.drop.LootDrop;
import java.util.Set;

public class DungeonEntry
{
    private Set<LootDrop> drops;
    private String name;
    private int maxStacks;
    private int minStacks;
    
    public DungeonEntry(final String name, final LootTable lootTable) {
        this.drops = new TreeSet<LootDrop>();
        this.name = name;
        final float[] tmpMinStacks = { 0.0f };
        final float[] tmpMaxStacks = { 0.0f };
        final LootTableManager manager = LootTableHelper.getManager();
        this.handleTable(lootTable, manager, tmpMinStacks, tmpMaxStacks);
        this.minStacks = MathHelper.func_76141_d(tmpMinStacks[0]);
        this.maxStacks = MathHelper.func_76141_d(tmpMaxStacks[0]);
    }
    
    private void handleTable(final LootTable lootTable, final LootTableManager manager, final float[] tmpMinStacks, final float[] tmpMaxStacks) {
        LootTableHelper.getPools(lootTable).forEach(pool -> {
            final int n;
            tmpMinStacks[n] += pool.getRolls().func_186509_a();
            final int n2;
            tmpMaxStacks[n2] += pool.getRolls().func_186512_b() + pool.getBonusRolls().func_186512_b();
            final float totalWeight = (float)LootTableHelper.getEntries(pool).stream().mapToInt(entry -> entry.func_186361_a(0.0f)).sum();
            LootTableHelper.getEntries(pool).stream().filter(entry -> entry instanceof LootEntryItem).map(entry -> (LootEntryItem)entry).map(entry -> new LootDrop(LootTableHelper.getItem(entry), entry.func_186361_a(0.0f) / totalWeight, LootTableHelper.getFunctions(entry))).forEach(this.drops::add);
            LootTableHelper.getEntries(pool).stream().filter(entry -> entry instanceof LootEntryTable).map(entry -> (LootEntryTable)entry).map(entry -> manager.func_186521_a(entry.field_186371_a)).forEach(table -> this.handleTable(table, manager, tmpMinStacks, tmpMaxStacks));
        });
    }
    
    public boolean containsItem(final ItemStack itemStack) {
        return this.drops.stream().anyMatch(drop -> drop.item.func_77969_a(itemStack));
    }
    
    public String getName() {
        final String name = DungeonRegistry.categoryToLocalKeyMap.get(this.name);
        return (name == null) ? this.name : name;
    }
    
    public List<ItemStack> getItemStacks(final IFocus<ItemStack> focus) {
        return this.drops.stream().map(drop -> drop.item).filter(stack -> focus == null || ItemStack.func_77989_b(ItemHandlerHelper.copyStackWithSize(stack, ((ItemStack)focus.getValue()).func_190916_E()), (ItemStack)focus.getValue())).collect((Collector<? super Object, ?, List<ItemStack>>)Collectors.toList());
    }
    
    public int getMaxStacks() {
        return this.maxStacks;
    }
    
    public int getMinStacks() {
        return this.minStacks;
    }
    
    public LootDrop getChestDrop(final ItemStack ingredient) {
        return this.drops.stream().filter(drop -> ItemStack.func_179545_c(drop.item, ingredient)).findFirst().orElse(null);
    }
}
