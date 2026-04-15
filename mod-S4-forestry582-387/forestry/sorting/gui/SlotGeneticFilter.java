// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotGeneticFilter extends Slot
{
    private boolean enabled;
    
    public SlotGeneticFilter(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
        super(inventoryIn, index, xPosition, yPosition);
        this.enabled = true;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    public boolean func_111238_b() {
        return this.enabled;
    }
}
