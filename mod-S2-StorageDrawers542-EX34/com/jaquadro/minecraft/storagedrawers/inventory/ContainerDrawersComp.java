// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.inventory;

import com.jaquadro.minecraft.storagedrawers.block.tile.TileEntityDrawers;
import net.minecraft.entity.player.InventoryPlayer;

public class ContainerDrawersComp extends ContainerDrawers
{
    private static final int[][] slotCoordinates;
    
    public ContainerDrawersComp(final InventoryPlayer playerInventory, final TileEntityDrawers tileEntity) {
        super(playerInventory, tileEntity);
    }
    
    @Override
    protected int getStorageSlotX(final int slot) {
        return ContainerDrawersComp.slotCoordinates[slot][0];
    }
    
    @Override
    protected int getStorageSlotY(final int slot) {
        return ContainerDrawersComp.slotCoordinates[slot][1];
    }
    
    static {
        slotCoordinates = new int[][] { { 80, 23 }, { 67, 49 }, { 93, 49 } };
    }
}
