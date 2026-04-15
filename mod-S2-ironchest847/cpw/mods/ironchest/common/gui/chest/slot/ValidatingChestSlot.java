// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest.common.gui.chest.slot;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import cpw.mods.ironchest.common.blocks.chest.IronChestType;
import net.minecraft.inventory.Slot;

public class ValidatingChestSlot extends Slot
{
    private IronChestType type;
    
    public ValidatingChestSlot(final IInventory inventoryIn, final int slotIndex, final int xPosition, final int yPosition, final IronChestType type) {
        super(inventoryIn, slotIndex, xPosition, yPosition);
        this.type = type;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return this.type.acceptsStack(stack);
    }
}
