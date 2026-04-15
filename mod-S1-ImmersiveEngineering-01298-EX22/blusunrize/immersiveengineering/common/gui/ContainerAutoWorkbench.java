// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;

public class ContainerAutoWorkbench extends ContainerIEBase<TileEntityAutoWorkbench>
{
    public InventoryPlayer inventoryPlayer;
    
    public ContainerAutoWorkbench(final InventoryPlayer inventoryPlayer, final TileEntityAutoWorkbench tile) {
        super(inventoryPlayer, tile);
        this.inventoryPlayer = inventoryPlayer;
        this.func_75146_a((Slot)new IESlot.AutoBlueprint(this, this.inv, 0, 102, 69));
        for (int i = 0; i < 16; ++i) {
            this.func_75146_a(new Slot(this.inv, 1 + i, 7 + i % 4 * 18, 24 + i / 4 * 18));
        }
        this.slotCount = 17;
        this.bindPlayerInv(inventoryPlayer);
    }
    
    private void bindPlayerInv(final InventoryPlayer inventoryPlayer) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 103 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 161));
        }
    }
    
    @Nonnull
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        ItemStack stack = ItemStack.field_190927_a;
        final Slot slotObject = this.field_75151_b.get(slot);
        if (slotObject != null && slotObject.func_75216_d()) {
            final ItemStack stackInSlot = slotObject.func_75211_c();
            stack = stackInSlot.func_77946_l();
            if (slot < this.slotCount) {
                if (!this.func_75135_a(stackInSlot, this.slotCount, this.slotCount + 36, true)) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!stackInSlot.func_190926_b()) {
                if (stackInSlot.func_77973_b() instanceof ItemEngineersBlueprint) {
                    if (!this.func_75135_a(stackInSlot, 0, 1, true)) {
                        return ItemStack.field_190927_a;
                    }
                }
                else {
                    boolean b = true;
                    for (int i = 1; i < this.slotCount; ++i) {
                        final Slot s = this.field_75151_b.get(i);
                        if (s != null && s.func_75214_a(stackInSlot) && this.func_75135_a(stackInSlot, i, i + 1, true)) {
                            b = false;
                            break;
                        }
                    }
                    if (b) {
                        return ItemStack.field_190927_a;
                    }
                }
            }
            if (stackInSlot.func_190916_E() == 0) {
                slotObject.func_75215_d(ItemStack.field_190927_a);
            }
            else {
                slotObject.func_75218_e();
            }
            if (stackInSlot.func_190916_E() == stack.func_190916_E()) {
                return ItemStack.field_190927_a;
            }
            slotObject.func_190901_a(player, stack);
        }
        return stack;
    }
    
    public void func_75130_a(final IInventory p_75130_1_) {
        super.func_75130_a(p_75130_1_);
        ((TileEntityAutoWorkbench)this.tile).markContainingBlockForUpdate(null);
    }
}
