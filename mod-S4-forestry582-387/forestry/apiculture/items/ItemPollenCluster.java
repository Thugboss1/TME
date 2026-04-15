// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.items;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.core.items.ItemOverlay;

public class ItemPollenCluster extends ItemOverlay
{
    public ItemPollenCluster() {
        super(Tabs.tabApiculture, EnumPollenCluster.VALUES);
    }
    
    public ItemStack get(final EnumPollenCluster pollenCluster, final int amount) {
        return new ItemStack((Item)this, amount, pollenCluster.ordinal());
    }
}
