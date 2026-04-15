// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.villagers;

import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.compatibility.VillagerTradeCompat;

public class EmeraldTrades implements VillagerTradeCompat
{
    final ItemStack base;
    final float cost;
    
    public EmeraldTrades(final ItemStack base, final float cost) {
        this.base = base;
        this.cost = cost;
    }
    
    @Override
    public void addMerchantRecipeBase(final MerchantRecipeList recipeList, final Random random) {
        if (this.cost < 1.0f) {
            final float dCost = 1.0f / this.cost;
            if (Math.ceil(dCost) > this.base.func_77976_d()) {
                return;
            }
            final int emeraldNo = 1;
            final int baseNo = (int)Math.ceil(dCost);
        }
        else {
            final int maxEmerald = new ItemStack(Items.field_151166_bC).func_77976_d();
            final int baseNo = 1;
            final int emeraldNo = (int)Math.ceil(this.cost);
            if (emeraldNo > maxEmerald) {
                return;
            }
        }
    }
    
    public float randMult(final Random rand) {
        return 1.0f / (1.0f + rand.nextFloat());
    }
}
