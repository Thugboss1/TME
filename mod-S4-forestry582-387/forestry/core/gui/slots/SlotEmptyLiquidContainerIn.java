// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.slots;

import forestry.core.tiles.IFilterSlotDelegate;
import net.minecraft.inventory.IInventory;

public class SlotEmptyLiquidContainerIn extends SlotFiltered
{
    public <T extends IInventory & IFilterSlotDelegate> SlotEmptyLiquidContainerIn(final T inventory, final int slotIndex, final int xPos, final int yPos) {
        super(inventory, slotIndex, xPos, yPos);
        this.setBackgroundTexture("slots/container");
    }
}
