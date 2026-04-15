// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityFluidSorter;
import net.minecraft.inventory.Container;

public class ContainerFluidSorter extends Container
{
    TileEntityFluidSorter tile;
    int slotCount;
    
    public ContainerFluidSorter(final InventoryPlayer inventoryPlayer, final TileEntityFluidSorter tile) {
        this.tile = tile;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 163 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 221));
        }
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.tile != null && this.tile.func_145831_w().func_175625_s(this.tile.func_174877_v()) == this.tile && player.func_70092_e(this.tile.func_174877_v().func_177958_n() + 0.5, this.tile.func_174877_v().func_177956_o() + 0.5, this.tile.func_174877_v().func_177952_p() + 0.5) <= 64.0;
    }
    
    public ItemStack func_82846_b(final EntityPlayer player, final int slot) {
        return ItemStack.field_190927_a;
    }
}
