// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client;

import net.minecraftforge.fml.common.Loader;

public enum EnumSidebarButtonPlacement
{
    DISABLED, 
    TOP_LEFT, 
    INVENTORY_SIDE, 
    AUTO;
    
    public boolean top() {
        switch (this) {
            case TOP_LEFT: {
                return true;
            }
            case AUTO: {
                return !Loader.isModLoaded("nei");
            }
            default: {
                return false;
            }
        }
    }
}
