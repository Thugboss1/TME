// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.trashcans.screen;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import com.supermartijn642.trashcans.TrashCanTile;
import com.supermartijn642.core.gui.TileEntityBaseContainer;

public abstract class TrashCanContainer extends TileEntityBaseContainer<TrashCanTile>
{
    public final int width;
    public final int height;
    
    public TrashCanContainer(final EntityPlayer player, final BlockPos pos, final int width, final int height) {
        super(player, player.field_70170_p, pos);
        this.width = width;
        this.height = height;
        this.addSlots();
        this.addPlayerSlots();
    }
    
    private void addPlayerSlots() {
        for (int row = 0; row < 3; ++row) {
            for (int column = 0; column < 9; ++column) {
                this.func_75146_a(new Slot((IInventory)this.player.field_71071_by, row * 9 + column + 9, 21 + 18 * column, this.height - 82 + 18 * row));
            }
        }
        for (int column2 = 0; column2 < 9; ++column2) {
            this.func_75146_a(new Slot((IInventory)this.player.field_71071_by, column2, 21 + 18 * column2, this.height - 24));
        }
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return true;
    }
    
    public TrashCanTile getObjectOrClose() {
        return (TrashCanTile)super.getObjectOrClose();
    }
    
    public BlockPos getTilePos() {
        return this.tilePos;
    }
}
