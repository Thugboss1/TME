// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import net.minecraft.inventory.SlotFurnaceOutput;
import net.minecraft.inventory.SlotFurnaceFuel;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.InventoryCrafting;
import com.zeitheron.thaumicadditions.tiles.TileCraftingFurnace;
import com.zeitheron.hammercore.client.gui.impl.container.ItemTransferHelper;

public class ContainerCraftingFurnace extends ItemTransferHelper.TransferableContainer<TileCraftingFurnace>
{
    public InventoryCrafting craftMatrix;
    public InventoryCraftResult craftResult;
    
    public ContainerCraftingFurnace(final EntityPlayer player, final TileCraftingFurnace tile) {
        super(player, (Object)tile, 8, 84);
    }
    
    protected void addCustomSlots() {
        this.craftMatrix = new InventoryCrafting((Container)this, 3, 3);
        this.craftResult = new InventoryCraftResult();
        this.func_75146_a((Slot)new SlotCrafting(this.player, this.craftMatrix, (IInventory)this.craftResult, 0, 64, 17));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a(new Slot((IInventory)this.craftMatrix, j + i * 3, 8 + j * 18, 17 + i * 18));
            }
        }
        this.func_75146_a(new Slot((IInventory)((TileCraftingFurnace)this.t).inv, 0, 90, 17));
        this.func_75146_a((Slot)new SlotFurnaceFuel((IInventory)((TileCraftingFurnace)this.t).inv, 1, 90, 53));
        this.func_75146_a((Slot)new SlotFurnaceOutput(this.player, (IInventory)((TileCraftingFurnace)this.t).inv, 2, 140, 35));
    }
    
    public void func_75130_a(final IInventory inventoryIn) {
        this.func_192389_a(((TileCraftingFurnace)this.t).func_145831_w(), this.player, this.craftMatrix, this.craftResult);
    }
    
    public void func_75134_a(final EntityPlayer playerIn) {
        super.func_75134_a(playerIn);
        if (!((TileCraftingFurnace)this.t).func_145831_w().field_72995_K) {
            this.func_193327_a(playerIn, ((TileCraftingFurnace)this.t).func_145831_w(), (IInventory)this.craftMatrix);
        }
    }
}
