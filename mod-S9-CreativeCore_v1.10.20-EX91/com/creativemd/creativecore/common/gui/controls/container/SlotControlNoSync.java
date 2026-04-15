// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.controls.container;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.Slot;

public class SlotControlNoSync extends SlotControl
{
    public SlotControlNoSync(final Slot slot) {
        super(slot);
    }
    
    @Override
    public void sendPacket(final NBTTagCompound nbt) {
    }
    
    @Override
    public void writeToNBTUpdate(final NBTTagCompound nbt) {
    }
    
    @Override
    public void onPacketReceive(final NBTTagCompound nbt) {
    }
    
    @Override
    public void sendUpdate() {
    }
    
    @Override
    public void onSlotClicked(final int mouseButton, final boolean shift, final int scrolled) {
    }
}
