// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.gui;

import net.minecraft.entity.player.EntityPlayer;
import blusunrize.immersiveengineering.api.tool.ToolboxHandler;
import blusunrize.immersiveengineering.api.IEApi;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.Container;
import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.inventory.IEItemStackHandler;
import net.minecraft.util.NonNullList;
import net.minecraftforge.items.ItemStackHandler;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityToolbox;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.items.IItemHandler;

public class ContainerToolboxBlock extends ContainerIEBase implements IESlot.ICallbackContainer
{
    IItemHandler inv;
    
    public ContainerToolboxBlock(final InventoryPlayer inventoryPlayer, final TileEntityToolbox tile) {
        super(inventoryPlayer, tile);
        this.tile = (T)tile;
        this.inv = (IItemHandler)new ItemStackHandler((NonNullList)tile.getInventory());
        if (this.inv instanceof IEItemStackHandler) {
            ((IEItemStackHandler)this.inv).setTile(tile);
        }
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 48, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 30, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 48, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 75, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 93, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 111, 24));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 75, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 93, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 111, 42));
        this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 129, 42));
        for (int j = 0; j < 6; ++j) {
            this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 35 + j * 18, 77));
        }
        for (int j = 0; j < 7; ++j) {
            this.func_75146_a((Slot)new IESlot.ContainerCallback(this, this.inv, this.slotCount++, 26 + j * 18, 112));
        }
        for (int i = 0; i < 3; ++i) {
            for (int k = 0; k < 9; ++k) {
                this.func_75146_a(new Slot((IInventory)inventoryPlayer, k + i * 9 + 9, 8 + k * 18, 157 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)inventoryPlayer, i, 8 + i * 18, 215));
        }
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
        return slotNumer >= 16 || ToolboxHandler.isWiring(stack, this.tile.func_145831_w());
    }
    
    @Override
    public boolean canTake(final ItemStack stack, final int slotNumer, final Slot slotObject) {
        return true;
    }
    
    @Override
    public void func_75134_a(final EntityPlayer playerIn) {
        if (this.inv instanceof IEItemStackHandler) {
            ((IEItemStackHandler)this.inv).setTile(null);
        }
    }
}
