// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion.blood;

import java.util.Iterator;
import de.teamlapen.vampirism.VampirismMod;
import javax.annotation.Nonnull;
import net.minecraft.block.Block;
import de.teamlapen.vampirism.api.items.IBloodPotionEffect;
import com.google.common.collect.Lists;
import net.minecraft.util.NonNullList;
import de.teamlapen.vampirism.api.items.IBloodPotionRegistry;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import java.util.List;
import javax.annotation.Nullable;
import de.teamlapen.vampirism.api.items.IBloodPotionCategory;

class BloodPotionCategory implements IBloodPotionCategory
{
    @Nullable
    private final String unlocDesc;
    private final String id;
    private final List<ItemStack> exactItems;
    private final List<Item> items;
    private final List<IBloodPotionRegistry.WeightedEffect> effects;
    
    BloodPotionCategory(final String id, @Nullable final String unlocDesc) {
        this.exactItems = (List<ItemStack>)NonNullList.func_191196_a();
        this.items = Lists.newLinkedList();
        this.effects = Lists.newArrayList();
        this.unlocDesc = unlocDesc;
        this.id = id;
    }
    
    public void addEffect(final IBloodPotionEffect effect, final int weight) {
        this.effects.add(new IBloodPotionRegistry.WeightedEffect(effect, weight));
    }
    
    @Override
    public void addItem(final Item item) {
        this.items.add(item);
    }
    
    @Override
    public void addItem(final Block block) {
        this.items.add(Item.func_150898_a(block));
    }
    
    @Override
    public void addItemExact(@Nonnull final ItemStack stack) {
        this.exactItems.add(stack);
    }
    
    @Override
    public void addItems(final Object... items) {
        for (final Object item : items) {
            if (item instanceof Item) {
                this.addItem((Item)item);
            }
            else if (item instanceof Block) {
                this.addItem((Block)item);
            }
            else if (item instanceof ItemStack) {
                this.addItemExact((ItemStack)item);
            }
            else {
                VampirismMod.log.w("BloodPotionCategory", "Failed to add item '%s' of unkown type", item);
            }
        }
    }
    
    @Override
    public boolean containsItem(@Nonnull final ItemStack stack) {
        final Item item = stack.func_77973_b();
        if (this.items.contains(item)) {
            return true;
        }
        for (final ItemStack next : this.exactItems) {
            if (stack.func_77973_b() != next.func_77973_b()) {
                continue;
            }
            if (stack.func_77952_i() != next.func_77952_i()) {
                continue;
            }
            if (!ItemStack.func_77970_a(stack, next)) {
                continue;
            }
            return true;
        }
        return false;
    }
    
    @Override
    public List<IBloodPotionRegistry.WeightedEffect> getEffectsCopy() {
        final List<IBloodPotionRegistry.WeightedEffect> copied = Lists.newArrayList();
        for (final IBloodPotionRegistry.WeightedEffect effect : this.effects) {
            copied.add(effect.copy());
        }
        return copied;
    }
    
    public String getId() {
        return this.id;
    }
    
    @Override
    public String getUnlocDescription() {
        return (this.unlocDesc == null) ? "" : this.unlocDesc;
    }
    
    @Override
    public String toString() {
        return "BloodPotionCategory{items=" + this.items + ", unlocDesc='" + this.unlocDesc + '\'' + ", exactItems=" + this.exactItems + '}';
    }
}
