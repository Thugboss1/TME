// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.tile.tooltip;

import net.minecraftforge.fml.common.Loader;

public enum eTooltipEngine
{
    WAILA("waila"), 
    THEONEPROBE("theoneprobe");
    
    public final String modid;
    
    private eTooltipEngine(final String modid) {
        this.modid = modid;
    }
    
    public boolean isInstalled() {
        return Loader.isModLoaded(this.modid);
    }
}
