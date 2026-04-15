// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.items;

import net.minecraft.item.ItemStack;
import forestry.core.items.ItemRegistry;

public class ItemRegistryCrates extends ItemRegistry
{
    public final ItemCrated crate;
    
    public ItemRegistryCrates() {
        this.crate = ItemRegistry.registerItem(new ItemCrated(ItemStack.field_190927_a, null), "crate");
    }
}
