// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import javax.annotation.Nonnull;
import net.minecraft.entity.IMerchant;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.entity.passive.EntityVillager;

public interface VillagerTradeCompat extends EntityVillager.ITradeList
{
    default void invokeAddMerchantRecipeBase(final EntityVillager.ITradeList tradeList, final MerchantRecipeList recipeList, final Random random) {
        tradeList.func_190888_a((IMerchant)null, recipeList, random);
    }
    
    void addMerchantRecipeBase(final MerchantRecipeList p0, final Random p1);
    
    default void func_190888_a(@Nonnull final IMerchant merchant, @Nonnull final MerchantRecipeList recipeList, @Nonnull final Random random) {
        this.addMerchantRecipeBase(recipeList, random);
    }
}
