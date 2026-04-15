// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBelljar;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerBelljar extends ContainerIEBase
{
    public ContainerBelljar(final InventoryPlayer inventoryPlayer, final TileEntityBelljar tile) {
        super(inventoryPlayer, tile);
        this.func_75146_a((Slot)new IESlot.Belljar(0, this, this.inv, 0, 62, 54));
        this.func_75146_a((Slot)new IESlot.Belljar(1, this, this.inv, 1, 62, 34));
        this.func_75146_a((Slot)new IESlot.Belljar(2, this, this.inv, 2, 8, 59));
        for (int i = 0; i < 4; ++i) {
            this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 3 + i, 116 + i % 2 * 18, 34 + i / 2 * 18));
        }
        this.slotCount = 7;
        this.tile = (T)tile;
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
