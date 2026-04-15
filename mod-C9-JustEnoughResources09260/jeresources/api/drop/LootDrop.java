// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.drop;

import javax.annotation.Nonnull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.LinkedList;
import java.util.List;
import jeresources.util.LootFunctionHelper;
import jeresources.util.LootConditionHelper;
import java.util.function.Consumer;
import java.util.Arrays;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraft.world.storage.loot.functions.LootFunction;
import net.minecraft.item.Item;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import jeresources.api.conditionals.Conditional;
import java.util.Set;
import net.minecraft.item.ItemStack;

public class LootDrop implements Comparable<LootDrop>
{
    public int minDrop;
    public int maxDrop;
    public ItemStack item;
    public ItemStack smeltedItem;
    public float chance;
    private Set<Conditional> conditionals;
    public int fortuneLevel;
    public boolean enchanted;
    private float sortIndex;
    
    public LootDrop(final ItemStack item) {
        this(item, (float)item.func_190916_E());
    }
    
    public LootDrop(final ItemStack item, final float chance) {
        this(item, chance, 0);
    }
    
    public LootDrop(final ItemStack item, final float chance, final int fortuneLevel) {
        this(item, (int)Math.floor(chance), (int)Math.ceil(chance), chance, fortuneLevel, new Conditional[0]);
    }
    
    public LootDrop(final ItemStack item, final int minDrop, final int maxDrop, final Conditional... conditionals) {
        this(item, minDrop, maxDrop, 1.0f, 0, conditionals);
    }
    
    public LootDrop(final ItemStack item, final int minDrop, final int maxDrop, final float chance, final int fortuneLevel, final Conditional... conditionals) {
        this.item = item;
        this.smeltedItem = null;
        this.minDrop = minDrop;
        this.maxDrop = maxDrop;
        this.chance = chance;
        this.sortIndex = Math.min(chance, 1.0f) * (minDrop + maxDrop);
        Collections.addAll(this.conditionals = new HashSet<Conditional>(), conditionals);
        this.fortuneLevel = fortuneLevel;
    }
    
    public LootDrop(final Item item, final int minDrop, final int maxDrop, final Conditional... conditionals) {
        this(new ItemStack(item), minDrop, maxDrop, 1.0f, 0, conditionals);
    }
    
    public LootDrop(final Item item, final int itemDamage, final int minDrop, final int maxDrop, final Conditional... conditionals) {
        this(new ItemStack(item, 1, itemDamage), minDrop, maxDrop, 1.0f, 0, conditionals);
    }
    
    public LootDrop(final Item item, final int minDrop, final int maxDrop, final float chance, final Conditional... conditionals) {
        this(new ItemStack(item), minDrop, maxDrop, chance, 0, conditionals);
    }
    
    public LootDrop(final Item item, final int itemDamage, final int minDrop, final int maxDrop, final float chance, final Conditional... conditionals) {
        this(new ItemStack(item, 1, itemDamage), minDrop, maxDrop, chance, 0, conditionals);
    }
    
    public LootDrop(final ItemStack item, final int minDrop, final int maxDrop, final float chance, final Conditional... conditionals) {
        this(item, minDrop, maxDrop, chance, 0, conditionals);
    }
    
    public LootDrop(final Item item, final float chance, final LootFunction... lootFunctions) {
        this(new ItemStack(item), chance);
        this.enchanted = false;
        this.addLootFunctions(lootFunctions);
    }
    
    public LootDrop(final Item item, final float chance, final LootCondition[] lootConditions, final LootFunction... lootFunctions) {
        this(item, chance, lootFunctions);
        this.addLootConditions(lootConditions);
    }
    
    public LootDrop addLootConditions(final LootCondition[] lootFunctions) {
        return this.addLootConditions(Arrays.asList(lootFunctions));
    }
    
    public LootDrop addLootConditions(final Collection<LootCondition> lootFunctions) {
        lootFunctions.forEach(this::addLootCondition);
        return this;
    }
    
    public LootDrop addLootCondition(final LootCondition condition) {
        LootConditionHelper.applyCondition(condition, this);
        return this;
    }
    
    public LootDrop addLootFunctions(final LootFunction[] lootFunctions) {
        return this.addLootFunctions(Arrays.asList(lootFunctions));
    }
    
    public LootDrop addLootFunctions(final Collection<LootFunction> lootFunctions) {
        lootFunctions.forEach(this::addLootFunction);
        return this;
    }
    
    public LootDrop addLootFunction(final LootFunction lootFunction) {
        LootFunctionHelper.applyFunction(lootFunction, this);
        return this;
    }
    
    public boolean canBeCooked() {
        return this.smeltedItem != null;
    }
    
    public List<ItemStack> getDrops() {
        final List<ItemStack> list = new LinkedList<ItemStack>();
        if (this.item != null) {
            list.add(this.item);
        }
        if (this.smeltedItem != null) {
            list.add(this.smeltedItem);
        }
        return list;
    }
    
    @Override
    public String toString() {
        if (this.minDrop == this.maxDrop) {
            return this.minDrop + this.getDropChance();
        }
        return this.minDrop + "-" + this.maxDrop + this.getDropChance();
    }
    
    private String getDropChance() {
        return (this.chance < 1.0f) ? (" (" + this.formatChance() + "%)") : "";
    }
    
    private String formatChance() {
        final float chance = this.chance * 100.0f;
        if (chance < 10.0f) {
            return String.format("%.1f", chance);
        }
        return String.format("%2d", (int)chance);
    }
    
    public String chanceString() {
        if (this.chance >= 0.995f) {
            return String.format("%.2G", this.chance);
        }
        return String.format("%.2G%%", this.chance * 100.0f);
    }
    
    public List<String> getTooltipText() {
        return this.getTooltipText(false);
    }
    
    public List<String> getTooltipText(final boolean smelted) {
        final List<String> list = this.conditionals.stream().map((Function<? super Object, ?>)Conditional::toString).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        if (smelted) {
            list.add(Conditional.burning.toString());
        }
        return list;
    }
    
    public void addConditional(final Conditional conditional) {
        this.conditionals.add(conditional);
    }
    
    public void addConditionals(final List<Conditional> conditionals) {
        this.conditionals.addAll(conditionals);
    }
    
    public float getSortIndex() {
        return this.sortIndex;
    }
    
    @Override
    public int compareTo(@Nonnull final LootDrop o) {
        if (ItemStack.func_77989_b(this.item, o.item)) {
            return Integer.compare(o.fortuneLevel, this.fortuneLevel);
        }
        final int cmp = Float.compare(o.getSortIndex(), this.getSortIndex());
        return (cmp != 0) ? cmp : this.item.func_82833_r().compareTo(o.item.func_82833_r());
    }
}
