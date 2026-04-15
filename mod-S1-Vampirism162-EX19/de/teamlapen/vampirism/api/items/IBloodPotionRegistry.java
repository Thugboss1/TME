// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.items;

import net.minecraft.util.WeightedRandom;
import net.minecraft.potion.Potion;
import java.util.Random;
import java.util.List;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;

public interface IBloodPotionRegistry
{
    public static final String CATEGORY_OTHERS = "o";
    public static final String CATEGORY_SPECIAL_OTHERS = "so";
    public static final String CATEGORY_NORMAL_BODY_BOOSTS = "nbb";
    public static final String CATEGORY_SPECIAL_BODY_BOOSTS = "sbb";
    public static final String CATEGORY_NORMAL_VAMPIRE_SKILLS = "nvs";
    public static final String CATEGORY_SPECIAL_VAMPIRE_SKILL = "svs";
    
    @Nullable
    IBloodPotionEffect getEffectFromId(@Nonnull final String p0);
    
    @Nonnull
    List<String> getLocCategoryDescForItem(@Nonnull final ItemStack p0);
    
    IBloodPotionCategory getOrCreateCategory(@Nonnull final String p0, final boolean p1, @Nullable final String p2);
    
    @Nonnull
    IBloodPotionEffect getRandomEffect(@Nonnull final ItemStack p0, final boolean p1, final Random p2);
    
    IBloodPotionEffect registerPotionEffect(final String p0, final IBloodPotionCategory p1, final boolean p2, final Potion p3, final int p4, final IBloodPotionPropertyRandomizer p5);
    
    public static class WeightedEffect extends WeightedRandom.Item
    {
        public final IBloodPotionEffect effect;
        
        public WeightedEffect(final IBloodPotionEffect effect, final int itemWeightIn) {
            super(itemWeightIn);
            this.effect = effect;
        }
        
        public WeightedEffect copy() {
            return new WeightedEffect(this.effect, this.field_76292_a);
        }
    }
}
