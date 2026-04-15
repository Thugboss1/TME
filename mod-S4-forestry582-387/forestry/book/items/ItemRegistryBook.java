// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.items;

import forestry.core.items.ItemRegistry;

public class ItemRegistryBook extends ItemRegistry
{
    public final ItemForesterBook book;
    
    public ItemRegistryBook() {
        this.book = ItemRegistry.registerItem(new ItemForesterBook(), "book_forester");
    }
}
