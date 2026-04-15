// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import net.minecraft.inventory.IInventory;
import forestry.core.gui.IContainerCrafting;

public class SlotCraftMatrix extends SlotForestry
{
    private final IContainerCrafting eventHandler;
    private final int slot;
    
    public SlotCraftMatrix(final IContainerCrafting container, final IInventory iinventory, final int i, final int j, final int k) {
        super(iinventory, i, j, k);
        this.setPhantom();
        this.eventHandler = container;
        this.slot = i;
        this.setStackLimit(1);
    }
    
    public void func_75218_e() {
        super.func_75218_e();
        this.eventHandler.onCraftMatrixChanged(this.field_75224_c, this.slot);
    }
}
