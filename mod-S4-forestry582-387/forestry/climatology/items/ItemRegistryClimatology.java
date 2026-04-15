// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.items;

import forestry.core.items.ItemRegistry;

public class ItemRegistryClimatology extends ItemRegistry
{
    public final ItemHabitatScreen habitatScreen;
    
    public ItemRegistryClimatology() {
        this.habitatScreen = ItemRegistry.registerItem(new ItemHabitatScreen(), "habitat_screen");
    }
}
