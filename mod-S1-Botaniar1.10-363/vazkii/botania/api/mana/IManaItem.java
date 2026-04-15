// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;

public interface IManaItem
{
    int getMana(final ItemStack p0);
    
    int getMaxMana(final ItemStack p0);
    
    void addMana(final ItemStack p0, final int p1);
    
    boolean canReceiveManaFromPool(final ItemStack p0, final TileEntity p1);
    
    boolean canReceiveManaFromItem(final ItemStack p0, final ItemStack p1);
    
    boolean canExportManaToPool(final ItemStack p0, final TileEntity p1);
    
    boolean canExportManaToItem(final ItemStack p0, final ItemStack p1);
    
    boolean isNoExport(final ItemStack p0);
}
