// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFermenter;

public class ContainerFermenter extends ContainerIEBase<TileEntityFermenter>
{
    public ContainerFermenter(final InventoryPlayer inventoryPlayer, final TileEntityFermenter tile) {
        super(inventoryPlayer, tile);
        for (int i = 0; i < 8; ++i) {
            this.func_75146_a(new Slot(this.inv, i, 8 + i % 4 * 18, 19 + i / 4 * 18));
        }
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 8, 91, 53));
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 9, 134, 17, 0));
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 10, 134, 53));
        this.slotCount = 11;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 85 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 143));
        }
    }
}
