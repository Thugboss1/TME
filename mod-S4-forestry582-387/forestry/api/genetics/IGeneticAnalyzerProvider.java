// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.item.ItemStack;

public interface IGeneticAnalyzerProvider
{
    ItemStack getSpecimen(final int p0);
    
    boolean onUpdateSelected();
    
    void onSelection(final int p0, final boolean p1);
    
    int getSelectedSlot(final int p0);
    
    int getSlotCount();
    
    int getFirstSlot();
}
