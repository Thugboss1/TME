// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.inventory.IInventory;
import blusunrize.immersiveengineering.api.tool.ToolboxHandler;
import blusunrize.immersiveengineering.api.IEApi;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerToolbox extends ContainerInternalStorageItem implements IESlot.ICallbackContainer
{
    public ContainerToolbox(final InventoryPlayer inventoryPlayer, final World world, final EntityEquipmentSlot slot, final ItemStack toolbox) {
        super(inventoryPlayer, world, slot, toolbox);
    }
    
    @Override
    int addSlots() {
        int i = 0;
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 48, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 30, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 48, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 75, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 93, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 111, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 75, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 93, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 111, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 129, 42));
        for (int j = 0; j < 6; ++j) {
            this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 35 + j * 18, 77));
        }
        for (int j = 0; j < 7; ++j) {
            this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, i++, 26 + j * 18, 112));
        }
        this.bindPlayerInventory(this.inventoryPlayer);
        return i;
    }
    
    @Override
    public boolean canInsert(final ItemStack stack, final int slotNumer, final Slot slotObject) {
        if (stack.func_190926_b()) {
            return false;
        }
        if (!IEApi.isAllowedInCrate(stack)) {
            return false;
        }
        if (slotNumer < 3) {
            return ToolboxHandler.isFood(stack);
        }
        if (slotNumer < 10) {
            return ToolboxHandler.isTool(stack);
        }
        return slotNumer >= 16 || ToolboxHandler.isWiring(stack, this.world);
    }
    
    @Override
    public boolean canTake(final ItemStack stack, final int slotNumer, final Slot slotObject) {
        return true;
    }
    
    protected void bindPlayerInventory(final InventoryPlayer inventoryPlayer) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, j + i * 9 + 9, 8 + j * 18, 157 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 215));
        }
    }
}
