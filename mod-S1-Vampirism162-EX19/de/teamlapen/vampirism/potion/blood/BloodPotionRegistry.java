// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.potion.blood;

import de.teamlapen.vampirism.api.items.IBloodPotionPropertyRandomizer;
import net.minecraft.potion.Potion;
import net.minecraft.util.WeightedRandom;
import java.util.Random;
import java.util.Iterator;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.items.IBloodPotionCategory;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.google.common.collect.Maps;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.api.items.IBloodPotionEffect;
import java.util.Map;
import java.util.List;
import de.teamlapen.vampirism.api.items.IBloodPotionRegistry;

public class BloodPotionRegistry implements IBloodPotionRegistry
{
    private final List<BloodPotionCategory> categoriesGood;
    private final List<BloodPotionCategory> categoriesBad;
    private final Map<String, IBloodPotionEffect> allEffects;
    
    public BloodPotionRegistry() {
        this.categoriesGood = Lists.newArrayList();
        this.categoriesBad = Lists.newArrayList();
        this.allEffects = Maps.newHashMap();
    }
    
    @Nullable
    @Override
    public IBloodPotionEffect getEffectFromId(@Nonnull final String id) {
        return this.allEffects.get(id);
    }
    
    @Nonnull
    @Override
    public List<String> getLocCategoryDescForItem(@Nonnull final ItemStack item) {
        assert !item.func_190926_b();
        final List<IBloodPotionCategory> categories = Lists.newLinkedList();
        categories.addAll(this.categoriesBad);
        categories.addAll(this.categoriesGood);
        final List<String> desc = Lists.newArrayList();
        for (final IBloodPotionCategory category : categories) {
            if (category.containsItem(item)) {
                desc.add(UtilLib.translate(category.getUnlocDescription()));
            }
        }
        return desc;
    }
    
    @Override
    public IBloodPotionCategory getOrCreateCategory(@Nonnull final String id, final boolean isBad, final String unlocDesc) {
        final List<BloodPotionCategory> categories = isBad ? this.categoriesBad : this.categoriesGood;
        for (final BloodPotionCategory category : categories) {
            if (category.getId().equals(id)) {
                return category;
            }
        }
        final BloodPotionCategory category2 = new BloodPotionCategory(id, unlocDesc);
        categories.add(category2);
        return category2;
    }
    
    @Nonnull
    @Override
    public IBloodPotionEffect getRandomEffect(@Nonnull final ItemStack item, final boolean bad, final Random rnd) {
        final List<WeightedEffect> effects = Lists.newArrayList();
        final List<BloodPotionCategory> categories = bad ? this.categoriesBad : this.categoriesGood;
        for (final BloodPotionCategory category : categories) {
            if (!item.func_190926_b() && category.containsItem(item)) {
                for (final WeightedEffect weightedEffect : category.getEffectsCopy()) {
                    final WeightedEffect effect = weightedEffect;
                    weightedEffect.field_76292_a *= 5;
                    effects.add(effect);
                }
            }
            else {
                effects.addAll(category.getEffectsCopy());
            }
        }
        return ((WeightedEffect)WeightedRandom.func_76271_a(rnd, (List)effects)).effect;
    }
    
    @Override
    public IBloodPotionEffect registerPotionEffect(final String id, final IBloodPotionCategory category, final boolean isBad, final Potion potion, final int weight, final IBloodPotionPropertyRandomizer randomizer) {
        if (this.allEffects.containsKey(id)) {
            throw new IllegalArgumentException("Blood Potion Effect with id " + id + " is already registered: " + this.allEffects.get(id));
        }
        if (!this.categoriesGood.contains(category) && !this.categoriesBad.contains(category)) {
            throw new IllegalArgumentException("Category " + category + " is not registered");
        }
        final BloodPotionEffect effect = new BloodPotionEffect(id, potion, isBad, weight, randomizer);
        this.allEffects.put(id, effect);
        ((BloodPotionCategory)category).addEffect(effect, weight);
        return effect;
    }
}
