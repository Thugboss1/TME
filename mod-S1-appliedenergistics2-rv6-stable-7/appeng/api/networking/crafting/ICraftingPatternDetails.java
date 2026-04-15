// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.crafting;

import net.minecraft.inventory.InventoryCrafting;
import appeng.api.storage.data.IAEItemStack;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface ICraftingPatternDetails
{
    ItemStack getPattern();
    
    boolean isValidItemForSlot(final int p0, final ItemStack p1, final World p2);
    
    boolean isCraftable();
    
    IAEItemStack[] getInputs();
    
    IAEItemStack[] getCondensedInputs();
    
    IAEItemStack[] getCondensedOutputs();
    
    IAEItemStack[] getOutputs();
    
    boolean canSubstitute();
    
    ItemStack getOutput(final InventoryCrafting p0, final World p1);
    
    int getPriority();
    
    void setPriority(final int p0);
}
