// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers.slots;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IInventory;
import com.zuxelus.zlib.containers.slots.SlotFilter;

public class SlotTouch extends SlotFilter
{
    public SlotTouch(final IInventory inventory, final int slotIndex, final int x, final int y) {
        super(inventory, slotIndex, x, y);
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return "energycontrol:slots/slot_touch";
    }
}
