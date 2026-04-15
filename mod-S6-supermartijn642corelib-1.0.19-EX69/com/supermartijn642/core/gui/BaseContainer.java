// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Container;

public abstract class BaseContainer extends Container
{
    public final EntityPlayer player;
    public final World world;
    
    public BaseContainer(final EntityPlayer player) {
        this.player = player;
        this.world = player.field_70170_p;
    }
    
    protected void addSlots() {
        this.addSlots(this.player);
    }
    
    protected abstract void addSlots(final EntityPlayer p0);
    
    protected void addPlayerSlots(final int x, final int y) {
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.addSlot(new Slot((IInventory)this.player.field_71071_by, row * 9 + column + 9, x + 18 * column, y + 18 * row));
            }
        }
        for (int column2 = 0; column2 < 9; ++column2) {
            this.addSlot(new Slot((IInventory)this.player.field_71071_by, column2, x + 18 * column2, y + 58));
        }
    }
    
    protected Slot addSlot(final Slot slot) {
        return this.func_75146_a(slot);
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
}
