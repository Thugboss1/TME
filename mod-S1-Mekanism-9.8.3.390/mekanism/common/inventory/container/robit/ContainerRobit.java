// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container.robit;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.entity.EntityRobit;
import net.minecraft.inventory.Container;

public abstract class ContainerRobit extends Container
{
    public EntityRobit robit;
    
    protected ContainerRobit(final EntityRobit robit, final InventoryPlayer inventory) {
        (this.robit = robit).func_174889_b(inventory.field_70458_d);
        this.addSlots();
        this.addInventorySlots(inventory);
    }
    
    protected abstract void addSlots();
    
    protected void addInventorySlots(final InventoryPlayer inventory) {
        for (int slotY = 0; slotY < 3; ++slotY) {
            for (int slotX = 0; slotX < 9; ++slotX) {
                this.func_75146_a(new Slot((IInventory)inventory, slotX + slotY * 9 + 9, 8 + slotX * 18, 84 + slotY * 18));
            }
        }
        for (int slotY = 0; slotY < 9; ++slotY) {
            this.func_75146_a(new Slot((IInventory)inventory, slotY, 8 + slotY * 18, 142));
        }
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        super.func_75134_a(entityplayer);
        this.robit.func_174886_c(entityplayer);
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer entityplayer) {
        return !this.robit.field_70128_L;
    }
}
