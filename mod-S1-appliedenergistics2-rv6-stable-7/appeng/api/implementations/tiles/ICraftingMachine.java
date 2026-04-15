// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.tiles;

import net.minecraft.util.EnumFacing;
import net.minecraft.inventory.InventoryCrafting;
import appeng.api.networking.crafting.ICraftingPatternDetails;

public interface ICraftingMachine
{
    boolean pushPattern(final ICraftingPatternDetails p0, final InventoryCrafting p1, final EnumFacing p2);
    
    boolean acceptsPlans();
}
