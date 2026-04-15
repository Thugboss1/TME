// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.containers.slots;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IInventory;

public class SlotDischargeable extends SlotFilter
{
    private int tier;
    
    public SlotDischargeable(final IInventory inventory, final int slotIndex, final int x, final int y, final int tier) {
        super(inventory, slotIndex, x, y);
        this.tier = tier;
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return (this.tier > 3) ? "zlib:slots/slot_dischargeable_2" : String.format("zlib:slots/slot_dischargeable_%s", this.tier - 1);
    }
}
