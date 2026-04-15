// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.SlotFurnaceFuel;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityAlloySmelter;

public class ContainerAlloySmelter extends ContainerIEBase<TileEntityAlloySmelter>
{
    public ContainerAlloySmelter(final InventoryPlayer inventoryPlayer, final TileEntityAlloySmelter tile) {
        super(inventoryPlayer, tile);
        this.func_75146_a(new Slot(this.inv, 0, 38, 17));
        this.func_75146_a(new Slot(this.inv, 1, 66, 17));
        this.func_75146_a((Slot)new SlotFurnaceFuel(this.inv, 2, 52, 53));
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 3, 120, 35));
        this.slotCount = 4;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 142));
        }
    }
}
