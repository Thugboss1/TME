// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.inventory;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import de.teamlapen.lib.lib.inventory.InventorySlot;
import net.minecraft.entity.player.InventoryPlayer;
import de.teamlapen.lib.lib.inventory.InventoryContainer;

public class AlchemicalCauldronContainer extends InventoryContainer
{
    private int cookTime;
    private int totalCookTime;
    private int furnaceBurnTime;
    private int currentItemBurnTime;
    
    public AlchemicalCauldronContainer(final InventoryPlayer invPlayer, final InventorySlot.IInventorySlotInventory te) {
        super(invPlayer, te);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        listener.func_175173_a((Container)this, (IInventory)this.tile);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        for (final IContainerListener icontainerlistener : this.field_75149_d) {
            if (this.cookTime != this.tile.func_174887_a_(2)) {
                icontainerlistener.func_71112_a((Container)this, 2, this.tile.func_174887_a_(2));
            }
            if (this.furnaceBurnTime != this.tile.func_174887_a_(0)) {
                icontainerlistener.func_71112_a((Container)this, 0, this.tile.func_174887_a_(0));
            }
            if (this.currentItemBurnTime != this.tile.func_174887_a_(1)) {
                icontainerlistener.func_71112_a((Container)this, 1, this.tile.func_174887_a_(1));
            }
            if (this.totalCookTime != this.tile.func_174887_a_(3)) {
                icontainerlistener.func_71112_a((Container)this, 3, this.tile.func_174887_a_(3));
            }
        }
        this.cookTime = this.tile.func_174887_a_(2);
        this.furnaceBurnTime = this.tile.func_174887_a_(0);
        this.currentItemBurnTime = this.tile.func_174887_a_(1);
        this.totalCookTime = this.tile.func_174887_a_(3);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_75137_b(final int id, final int data) {
        this.tile.func_174885_b(id, data);
    }
}
