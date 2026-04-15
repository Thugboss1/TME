// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.gui.conveyor;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.proxy.block.tile.TileEntityConveyor;
import net.minecraft.inventory.Container;

public class ContainerConveyor extends Container
{
    private final TileEntityConveyor conveyor;
    private EnumFacing facing;
    
    public ContainerConveyor(final TileEntityConveyor conveyor, final EnumFacing facing, final InventoryPlayer player) {
        this.conveyor = conveyor;
        this.facing = facing;
        if (!conveyor.hasUpgrade(facing) && conveyor.getUpgradeMap().size() > 0) {
            this.facing = conveyor.getUpgradeMap().keySet().iterator().next();
        }
        this.createPlayerInventory(player);
    }
    
    private void createPlayerInventory(final InventoryPlayer player) {
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)player, j + i * 9 + 9, 8 + j * 18, 84 + i * 18));
            }
        }
        for (int k = 0; k < 9; ++k) {
            this.func_75146_a(new Slot((IInventory)player, k, 8 + k * 18, 142));
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public TileEntityConveyor getConveyor() {
        return this.conveyor;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        return ItemStack.field_190927_a;
    }
}
