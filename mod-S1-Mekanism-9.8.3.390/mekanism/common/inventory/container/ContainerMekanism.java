// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import mekanism.common.tile.prefab.TileEntityContainerBlock;

public abstract class ContainerMekanism<TILE extends TileEntityContainerBlock> extends Container
{
    protected TILE tileEntity;
    
    protected ContainerMekanism(final TILE tile, final InventoryPlayer inventory) {
        this.tileEntity = tile;
        if (this.shouldAddSlots()) {
            this.addSlots();
            if (inventory != null) {
                this.addInventorySlots(inventory);
                this.openInventory(inventory);
            }
        }
    }
    
    protected int getInventoryOffset() {
        return 84;
    }
    
    protected void addInventorySlots(final InventoryPlayer inventory) {
        int offset = this.getInventoryOffset();
        for (int slotY = 0; slotY < 3; ++slotY) {
            for (int slotX = 0; slotX < 9; ++slotX) {
                this.func_75146_a(new Slot((IInventory)inventory, slotX + slotY * 9 + 9, 8 + slotX * 18, offset + slotY * 18));
            }
        }
        offset += 58;
        for (int slotY = 0; slotY < 9; ++slotY) {
            this.func_75146_a(new Slot((IInventory)inventory, slotY, 8 + slotY * 18, offset));
        }
    }
    
    protected boolean shouldAddSlots() {
        return true;
    }
    
    protected abstract void addSlots();
    
    protected void openInventory(final InventoryPlayer inventory) {
        if (this.tileEntity != null) {
            this.tileEntity.open(inventory.field_70458_d);
            this.tileEntity.func_174889_b(inventory.field_70458_d);
        }
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        super.func_75134_a(entityplayer);
        this.closeInventory(entityplayer);
    }
    
    protected void closeInventory(final EntityPlayer entityplayer) {
        if (this.tileEntity != null) {
            this.tileEntity.close(entityplayer);
            this.tileEntity.func_174886_c(entityplayer);
        }
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer entityplayer) {
        return this.tileEntity == null || this.tileEntity.func_70300_a(entityplayer);
    }
}
