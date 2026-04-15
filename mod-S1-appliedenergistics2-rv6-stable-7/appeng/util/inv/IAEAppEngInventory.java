// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public interface IAEAppEngInventory
{
    void saveChanges();
    
    void onChangeInventory(final IItemHandler p0, final int p1, final InvOperation p2, final ItemStack p3, final ItemStack p4);
}
