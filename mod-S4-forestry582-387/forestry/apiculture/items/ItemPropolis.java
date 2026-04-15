// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.core.items.ItemOverlay;

public class ItemPropolis extends ItemOverlay
{
    public ItemPropolis() {
        super(Tabs.tabApiculture, EnumPropolis.VALUES);
    }
    
    public ItemStack get(final EnumPropolis propolis, final int amount) {
        return new ItemStack((Item)this, amount, propolis.ordinal());
    }
}
