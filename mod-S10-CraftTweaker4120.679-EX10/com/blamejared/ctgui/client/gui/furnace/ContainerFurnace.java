// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.client.gui.furnace;

import com.blamejared.ctgui.api.SlotRecipe;
import net.minecraft.inventory.Slot;
import com.blamejared.ctgui.api.SlotRecipeOutput;
import net.minecraft.inventory.InventoryCraftResult;
import com.blamejared.ctgui.client.InventoryFake;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import com.blamejared.ctgui.api.ContainerBase;

public class ContainerFurnace extends ContainerBase
{
    public IInventory inventory;
    public IInventory craftResult;
    
    public ContainerFurnace(final InventoryPlayer invPlayer) {
        this.inventory = (IInventory)new InventoryFake(1);
        this.craftResult = (IInventory)new InventoryCraftResult();
        this.func_75146_a(new SlotRecipeOutput(this.craftResult, 0, 116, 35));
        this.func_75146_a(new SlotRecipe(this.inventory, 0, 56, 17));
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
