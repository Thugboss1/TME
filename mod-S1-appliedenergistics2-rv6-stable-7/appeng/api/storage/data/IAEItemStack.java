// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage.data;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public interface IAEItemStack extends IAEStack<IAEItemStack>
{
    ItemStack createItemStack();
    
    boolean hasTagCompound();
    
    void add(final IAEItemStack p0);
    
    IAEItemStack copy();
    
    Item getItem();
    
    int getItemDamage();
    
    boolean sameOre(final IAEItemStack p0);
    
    boolean isSameType(final IAEItemStack p0);
    
    boolean isSameType(final ItemStack p0);
    
    ItemStack getDefinition();
}
