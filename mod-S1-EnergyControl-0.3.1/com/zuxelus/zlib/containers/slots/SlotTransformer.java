// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.containers.slots;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.inventory.IInventory;

public class SlotTransformer extends SlotFilter
{
    public SlotTransformer(final IInventory inventory, final int slotIndex, final int x, final int y) {
        super(inventory, slotIndex, x, y);
    }
    
    @SideOnly(Side.CLIENT)
    public String func_178171_c() {
        return "zlib:slots/slot_transformer";
    }
    
    public int func_75219_a() {
        return 3;
    }
}
