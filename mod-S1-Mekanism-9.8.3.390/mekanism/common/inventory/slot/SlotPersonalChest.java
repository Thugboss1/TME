// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.slot;

import net.minecraft.item.ItemStack;
import mekanism.common.block.states.BlockStateMachine;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotPersonalChest extends Slot
{
    public SlotPersonalChest(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        return !this.field_75224_c.func_70301_a(this.getSlotIndex()).func_190926_b() && BlockStateMachine.MachineType.get(this.field_75224_c.func_70301_a(this.getSlotIndex())) != BlockStateMachine.MachineType.PERSONAL_CHEST;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return BlockStateMachine.MachineType.get(stack) != BlockStateMachine.MachineType.PERSONAL_CHEST && super.func_75214_a(stack);
    }
}
