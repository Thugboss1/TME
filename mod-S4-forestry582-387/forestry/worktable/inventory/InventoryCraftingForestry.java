// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.inventory;

import forestry.core.gui.ContainerDummy;
import forestry.worktable.gui.ContainerWorktable;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryCrafting;

public class InventoryCraftingForestry extends InventoryCrafting
{
    private final Container eventHandlerIn;
    
    public InventoryCraftingForestry(final ContainerWorktable containerWorktable) {
        this(containerWorktable, 3, 3);
    }
    
    public InventoryCraftingForestry() {
        this(ContainerDummy.instance, 3, 3);
    }
    
    private InventoryCraftingForestry(final Container eventHandlerIn, final int width, final int height) {
        super(eventHandlerIn, width, height);
        this.eventHandlerIn = eventHandlerIn;
    }
    
    public InventoryCraftingForestry copy() {
        final InventoryCraftingForestry copy = new InventoryCraftingForestry(this.eventHandlerIn, this.func_174922_i(), this.func_174923_h());
        for (int slot = 0; slot < this.func_70302_i_(); ++slot) {
            copy.func_70299_a(slot, this.func_70301_a(slot).func_77946_l());
        }
        return copy;
    }
}
