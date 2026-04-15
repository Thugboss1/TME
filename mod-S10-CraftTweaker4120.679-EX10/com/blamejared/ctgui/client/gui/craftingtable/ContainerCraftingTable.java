// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.client.gui.craftingtable;

import com.blamejared.ctgui.api.SlotRecipe;
import net.minecraft.inventory.Slot;
import com.blamejared.ctgui.api.SlotRecipeOutput;
import net.minecraft.inventory.InventoryCraftResult;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryCrafting;
import com.blamejared.ctgui.api.ContainerBase;

public class ContainerCraftingTable extends ContainerBase
{
    public InventoryCrafting craftMatrix;
    public IInventory craftResult;
    
    public ContainerCraftingTable(final InventoryPlayer invPlayer) {
        this.craftMatrix = new InventoryCrafting((Container)this, 3, 3);
        this.craftResult = (IInventory)new InventoryCraftResult();
        this.func_75146_a(new SlotRecipeOutput(this.craftResult, 0, 124, 35));
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 3; ++j) {
                this.func_75146_a(new SlotRecipe((IInventory)this.craftMatrix, j + i * 3, 30 + j * 18, 17 + i * 18));
            }
        }
        for (int x = 0; x < 9; ++x) {
            this.func_75146_a(new Slot((IInventory)invPlayer, x, 8 + 18 * x, 142));
        }
        for (int y = 0; y < 3; ++y) {
            for (int x2 = 0; x2 < 9; ++x2) {
                this.func_75146_a(new Slot((IInventory)invPlayer, x2 + y * 9 + 9, 8 + 18 * x2, 84 + y * 18));
            }
        }
    }
}
