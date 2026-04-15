// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import net.minecraft.inventory.Slot;
import cofh.core.gui.slot.SlotPlayerAugment;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;

public class ContainerAugments extends ContainerCore
{
    EntityPlayer thePlayer;
    
    public ContainerAugments(final InventoryPlayer inventory) {
        this.thePlayer = inventory.field_70458_d;
        for (int i = 0; i < 5; ++i) {
            this.func_75146_a((Slot)new SlotPlayerAugment(this.thePlayer, i, 40 + i * 18 + i * 2, 26));
        }
        this.bindPlayerInventory(inventory);
    }
    
    @Override
    protected int getPlayerInventoryVerticalOffset() {
        return 84;
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return true;
    }
    
    @Override
    protected int getSizeInventory() {
        return 0;
    }
}
