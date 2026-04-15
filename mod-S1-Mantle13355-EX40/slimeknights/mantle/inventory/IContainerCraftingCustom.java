// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.inventory;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IContainerCraftingCustom
{
    void onCrafting(final EntityPlayer p0, final ItemStack p1, final IInventory p2);
}
