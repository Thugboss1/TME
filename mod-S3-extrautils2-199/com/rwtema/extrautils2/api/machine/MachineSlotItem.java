// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.machine;

import net.minecraft.item.ItemStack;

public class MachineSlotItem extends MachineSlot<ItemStack>
{
    public final String backgroundTexture;
    
    public MachineSlotItem(final String name) {
        this(name, 64);
    }
    
    public MachineSlotItem(final String name, final int stackCapacity) {
        this(name, false, stackCapacity);
    }
    
    public MachineSlotItem(final String name, final boolean optional, final int stackCapacity) {
        this(name, -1, optional, null, stackCapacity);
    }
    
    public MachineSlotItem(final String name, final int color, final boolean optional, final String backgroundTexture, final int stackCapacity) {
        super(name, color, optional, stackCapacity);
        this.backgroundTexture = backgroundTexture;
    }
    
    @Override
    public String toString() {
        return "SlotItem{" + this.name + "}";
    }
}
