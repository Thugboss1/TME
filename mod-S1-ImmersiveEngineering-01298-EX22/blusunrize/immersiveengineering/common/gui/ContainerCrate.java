// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import blusunrize.immersiveengineering.api.IEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenCrate;
import net.minecraft.entity.player.InventoryPlayer;
import invtweaks.api.container.ChestContainer;

@ChestContainer
public class ContainerCrate extends ContainerIEBase
{
    public ContainerCrate(final InventoryPlayer inventoryPlayer, final TileEntityWoodenCrate tile) {
        super(inventoryPlayer, tile);
        for (int i = 0; i < tile.getInventory().size(); ++i) {
            this.func_75146_a((Slot)new Slot(this.inv, i, 8 + i % 9 * 18, 18 + i / 9 * 18) {
                public boolean func_75214_a(final ItemStack stack) {
                    return IEApi.isAllowedInCrate(stack);
                }
            });
        }
        this.slotCount = tile.getInventory().size();
        this.tile = (T)tile;
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 87 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 145));
        }
    }
}
