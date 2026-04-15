// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.api.crafting.BlastFurnaceRecipe;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnace;

public class ContainerBlastFurnace extends ContainerIEBase<TileEntityBlastFurnace>
{
    public ContainerBlastFurnace(final InventoryPlayer inventoryPlayer, final TileEntityBlastFurnace tile) {
        super(inventoryPlayer, tile);
        this.func_75146_a((Slot)new IESlot(this, this.inv, 0, 52, 17) {
            @Override
            public boolean func_75214_a(final ItemStack itemStack) {
                return BlastFurnaceRecipe.findRecipe(itemStack) != null;
            }
        });
        this.func_75146_a((Slot)new IESlot.BlastFuel(this, this.inv, 1, 52, 53));
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 2, 112, 17));
        this.func_75146_a((Slot)new IESlot.Output(this, this.inv, 3, 112, 53));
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
