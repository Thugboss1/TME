// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerDrawers1 extends ContainerDrawers
{
    private static final int[][] slotCoordinates;
    
    public ContainerDrawers1(final InventoryPlayer playerInventory, final TileEntityDrawers tileEntity) {
        super(playerInventory, tileEntity);
    }
    
    @Override
    protected int getStorageSlotX(final int slot) {
        return ContainerDrawers1.slotCoordinates[slot][0];
    }
    
    @Override
    protected int getStorageSlotY(final int slot) {
        return ContainerDrawers1.slotCoordinates[slot][1];
    }
    
    static {
        slotCoordinates = new int[][] { { 80, 36 } };
    }
}
