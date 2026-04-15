// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.api.item;

import net.minecraft.item.ItemStack;

public class WeightCategory
{
    private ItemStack category;
    private Integer weight;
    
    public WeightCategory() {
    }
    
    public WeightCategory(final ItemStack category, final Integer weight) {
        this.setCategory(category);
        this.setWeight(weight);
    }
    
    public Integer getWeight() {
        return this.weight;
    }
    
    public void setWeight(final Integer weight) {
        this.weight = weight;
    }
    
    public ItemStack getCategory() {
        return this.category;
    }
    
    public void setCategory(final ItemStack category) {
        this.category = category;
    }
}
