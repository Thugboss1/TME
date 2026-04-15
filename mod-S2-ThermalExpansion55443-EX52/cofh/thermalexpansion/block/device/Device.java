// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;

public class Device
{
    SideConfig sideConfig;
    SlotConfig slotConfig;
    int activeLight;
    final String name;
    
    public Device(final String name) {
        this.sideConfig = new SideConfig();
        this.slotConfig = new SlotConfig();
        this.activeLight = 0;
        this.name = name;
    }
    
    public void setSideConfig(final SideConfig config) {
        this.sideConfig = config;
    }
    
    public void setSlotConfig(final SlotConfig config) {
        this.slotConfig = config;
    }
    
    public SideConfig getSideConfig() {
        return this.sideConfig;
    }
    
    public SlotConfig getSlotConfig() {
        return this.slotConfig;
    }
    
    public int getActiveLight() {
        return this.activeLight;
    }
}
