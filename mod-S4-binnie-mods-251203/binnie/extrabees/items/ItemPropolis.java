// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extrabees.items;

import net.minecraft.item.ItemStack;
import forestry.api.core.Tabs;
import forestry.core.items.IColoredItem;
import binnie.extrabees.items.types.EnumPropolis;

public class ItemPropolis extends ItemProduct<EnumPropolis> implements IColoredItem
{
    public ItemPropolis() {
        super(EnumPropolis.values());
        this.func_77637_a(Tabs.tabApiculture);
        this.func_77655_b("propolis");
        this.setRegistryName("propolis");
    }
    
    public int getColorFromItemstack(final ItemStack itemStack, final int tintIndex) {
        final EnumPropolis type = EnumPropolis.get(itemStack);
        return type.getSpriteColour(tintIndex);
    }
}
