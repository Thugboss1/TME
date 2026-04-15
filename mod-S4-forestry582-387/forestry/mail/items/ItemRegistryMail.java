// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.items;

import java.util.Iterator;
import net.minecraft.item.ItemStack;
import forestry.core.items.ItemRegistry;

public class ItemRegistryMail extends ItemRegistry
{
    public final ItemStamps stamps;
    public final ItemLetter letters;
    public final ItemCatalogue catalogue;
    
    public ItemRegistryMail() {
        this.stamps = ItemRegistry.registerItem(new ItemStamps(), "stamps");
        this.letters = ItemRegistry.registerItem(new ItemLetter(), "letters");
        this.catalogue = ItemRegistry.registerItem(new ItemCatalogue(), "catalogue");
        for (final ItemStack itemStack : this.letters.getEmptiedLetters()) {
            ItemRegistry.registerOreDict("emptiedLetter", itemStack);
        }
    }
}
