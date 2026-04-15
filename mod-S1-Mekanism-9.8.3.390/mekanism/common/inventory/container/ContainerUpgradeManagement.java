// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.inventory.container;

import mekanism.common.base.IUpgradeItem;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import mekanism.common.inventory.slot.SlotMachineUpgrade;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.inventory.InventoryList;
import net.minecraft.tileentity.TileEntity;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import net.minecraft.entity.player.InventoryPlayer;
import mekanism.common.base.IUpgradeTile;
import net.minecraft.inventory.Container;

public class ContainerUpgradeManagement extends Container
{
    private IUpgradeTile tileEntity;
    
    public ContainerUpgradeManagement(final InventoryPlayer inventory, final IUpgradeTile tile) {
        this.tileEntity = tile;
        IInventory upgradeInv;
        if (this.tileEntity instanceof TileEntityQuantumEntangloporter) {
            upgradeInv = (IInventory)new InventoryList(((TileEntityQuantumEntangloporter)this.tileEntity).inventory, (TileEntity)this.tileEntity);
        }
        else {
            upgradeInv = (IInventory)tile;
        }
        this.func_75146_a((Slot)new SlotMachineUpgrade(upgradeInv, this.tileEntity.getComponent().getUpgradeSlot(), 154, 7));
        for (int slotY = 0; slotY < 3; ++slotY) {
            for (int slotX = 0; slotX < 9; ++slotX) {
                this.func_75146_a(new Slot((IInventory)inventory, slotX + slotY * 9 + 9, 8 + slotX * 18, 84 + slotY * 18));
            }
        }
        for (int slotY = 0; slotY < 9; ++slotY) {
            this.func_75146_a(new Slot((IInventory)inventory, slotY, 8 + slotY * 18, 142));
        }
        ((TileEntityContainerBlock)this.tileEntity).open(inventory.field_70458_d);
        ((TileEntityContainerBlock)this.tileEntity).func_174889_b(inventory.field_70458_d);
    }
    
    public void func_75134_a(final EntityPlayer entityplayer) {
        super.func_75134_a(entityplayer);
        ((TileEntityContainerBlock)this.tileEntity).close(entityplayer);
        ((TileEntityContainerBlock)this.tileEntity).func_174886_c(entityplayer);
    }
    
    public boolean func_75145_c(@Nonnull final EntityPlayer entityplayer) {
        return ((TileEntityContainerBlock)this.tileEntity).func_70300_a(entityplayer);
    }
    
    @Nonnull
    public ItemStack func_82846_b(final EntityPlayer player, final int slotID) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot currentSlot = this.field_75151_b.get(slotID);
        if (currentSlot != null && currentSlot.func_75216_d()) {
            final ItemStack slotStack = currentSlot.func_75211_c();
            stack = slotStack.func_77946_l();
            if (slotStack.func_77973_b() instanceof IUpgradeItem) {
                if (slotID != 0) {
                    if (!this.func_75135_a(slotStack, 0, 1, false)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else if (!this.func_75135_a(slotStack, 1, this.field_75151_b.size(), true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID >= 1 && slotID <= 27) {
                if (!this.func_75135_a(slotStack, 28, this.field_75151_b.size(), false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (slotID > 27) {
                if (!this.func_75135_a(slotStack, 1, 27, false)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!this.func_75135_a(slotStack, 1, this.field_75151_b.size(), true)) {
                return ItemStack.field_190927_a;
            }
            if (slotStack.func_190916_E() == 0) {
                currentSlot.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                currentSlot.func_75218_e();
            }
            if (slotStack.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            currentSlot.func_190901_a(player, slotStack);
        }
        return stack;
    }
}
