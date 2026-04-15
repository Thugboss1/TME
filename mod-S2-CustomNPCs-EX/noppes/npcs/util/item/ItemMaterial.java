// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.util.item;

import noppes.npcs.util.item.matcher.ItemMatcher;
import net.minecraft.item.ItemStack;

public interface ItemMaterial
{
    default ItemMaterial of(final ItemStack stack, final ItemMatcher matcher) {
        return new ItemMaterial() {
            @Override
            public ItemStack getIcon() {
                return stack;
            }
            
            @Override
            public ItemMatcher getMatcher() {
                return matcher;
            }
        };
    }
    
    ItemStack getIcon();
    
    ItemMatcher getMatcher();
}
