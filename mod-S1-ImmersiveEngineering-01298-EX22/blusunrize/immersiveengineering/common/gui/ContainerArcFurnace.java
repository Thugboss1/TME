// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;

public class ContainerArcFurnace extends ContainerIEBase<TileEntityArcFurnace>
{
    public ContainerArcFurnace(final InventoryPlayer inventoryPlayer, final TileEntityArcFurnace tile) {
        super(inventoryPlayer, tile);
        this.tile = (T)tile;
        for (int i = 0; i < 12; ++i) {
            this.func_75146_a((Slot)new IESlot.ArcInput(this, this.inv, i, 10 + i % 3 * 21, 34 + i / 3 * 18));
        }
        for (int i = 0; i < 4; ++i) {
            this.func_75146_a((Slot)new IESlot.ArcAdditive(this, this.inv, 12 + i, 114 + i % 2 * 18, 34 + i / 2 * 18));
        }
        for (int i = 0; i < 6; ++i) {
            this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 16 + i, 78 + i % 3 * 18, 80 + i / 3 * 18));
        }
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 22, 132, 98));
        this.func_75146_a((Slot)new IESlot.ArcElectrode(this, this.inv, 23, 62, 10));
        this.func_75146_a((Slot)new IESlot.ArcElectrode(this, this.inv, 24, 80, 10));
        this.func_75146_a((Slot)new IESlot.ArcElectrode(this, this.inv, 25, 98, 10));
        this.slotCount = 26;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 126 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 184));
        }
    }
    
    @Nonnull
    @Override
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        return super.func_82846_b(player, slot);
    }
}
