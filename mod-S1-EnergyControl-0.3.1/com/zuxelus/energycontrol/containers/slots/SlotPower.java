// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers.slots;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IInventory;
import com.zuxelus.zlib.containers.slots.SlotFilter;

public class SlotPower extends SlotFilter
{
    public SlotPower(final IInventory inventory, final int slotIndex, final int x, final int y) {
        super(inventory, slotIndex, x, y);
    }
    
    public int func_75219_a() {
        return 16;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return "energycontrol:slots/slot_power";
    }
}
