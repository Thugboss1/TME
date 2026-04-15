// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCokeOven;

public class ContainerCokeOven extends ContainerIEBase<TileEntityCokeOven>
{
    public ContainerCokeOven(final InventoryPlayer inventoryPlayer, final TileEntityCokeOven tile) {
        super(inventoryPlayer, tile);
        this.func_75146_a((Slot)new IESlot(this, this.inv, 0, 30, 35) {
            @Override
            public boolean func_75214_a(final ItemStack itemStack) {
                return CokeOvenRecipe.findRecipe(itemStack) != null;
            }
        });
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 1, 85, 35));
        this.func_75146_a((Slot)new IESlot.FluidContainer(this, this.inv, 2, 152, 17, 0));
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 3, 152, 53));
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
