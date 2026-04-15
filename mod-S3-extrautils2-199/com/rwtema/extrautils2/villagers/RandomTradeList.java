// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.villagers;

import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import java.util.Collection;
import java.util.Collections;
import org.apache.commons.lang3.Validate;
import java.util.ArrayList;
import net.minecraft.entity.passive.EntityVillager;
import java.util.List;
import com.rwtema.extrautils2.compatibility.VillagerTradeCompat;

public class RandomTradeList implements VillagerTradeCompat
{
    List<EntityVillager.ITradeList> tradeList;
    
    public RandomTradeList(final EntityVillager.ITradeList... trades) {
        this.tradeList = new ArrayList<EntityVillager.ITradeList>();
        Validate.noNullElements((Object[])trades);
        Collections.addAll(this.tradeList, trades);
    }
    
    public RandomTradeList(final Collection<EntityVillager.ITradeList> trades) {
        this.tradeList = new ArrayList<EntityVillager.ITradeList>();
        Validate.noNullElements((Iterable)trades);
        this.tradeList.addAll(trades);
    }
    
    @Override
    public void addMerchantRecipeBase(final MerchantRecipeList recipeList, final Random random) {
        if (this.tradeList.isEmpty()) {
            return;
        }
        final int i = random.nextInt(this.tradeList.size());
        VillagerTradeCompat.invokeAddMerchantRecipeBase(this.tradeList.get(i), recipeList, random);
    }
}
