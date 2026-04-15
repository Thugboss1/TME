// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class SlotHidden extends Slot
{
    public SlotHidden(final IInventory inventory, final int index, final int x, final int y) {
        super(inventory, index, x, y);
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_111238_b() {
        return false;
    }
}
