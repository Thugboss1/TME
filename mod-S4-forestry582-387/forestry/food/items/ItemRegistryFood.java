// 
// Decompiled by Procyon v0.6.0
// 

package forestry.food.items;

import forestry.core.items.ItemForestryFood;
import forestry.core.items.ItemRegistry;

public class ItemRegistryFood extends ItemRegistry
{
    public final ItemForestryFood honeyedSlice;
    public final ItemForestryFood ambrosia;
    public final ItemForestryFood honeyPot;
    
    public ItemRegistryFood() {
        this.honeyedSlice = ItemRegistry.registerItem(new ItemForestryFood(8, 0.6f), "honeyed_slice");
        this.ambrosia = ItemRegistry.registerItem(new ItemAmbrosia().setIsDrink(), "ambrosia");
        this.honeyPot = ItemRegistry.registerItem(new ItemForestryFood(2, 0.2f).setIsDrink(), "honey_pot");
    }
}
