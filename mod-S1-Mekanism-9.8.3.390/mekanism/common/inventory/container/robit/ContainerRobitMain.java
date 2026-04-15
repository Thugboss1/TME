// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container.robit;

import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import mekanism.common.inventory.slot.SlotEnergy;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import mekanism.common.entity.EntityRobit;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerRobitMain extends ContainerRobit
{
    public ContainerRobitMain(final InventoryPlayer inventory, final EntityRobit entity) {
        super(entity, inventory);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    protected void addSlots() {
        this.func_75146_a((Slot)new SlotEnergy.SlotDischarge((IInventory)this.robit, 27, 153, 17));
    }
}
