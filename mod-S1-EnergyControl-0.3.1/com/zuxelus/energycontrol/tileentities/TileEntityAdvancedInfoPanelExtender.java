// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.world.IBlockAccess;

public class TileEntityAdvancedInfoPanelExtender extends TileEntityInfoPanelExtender
{
    public byte getThickness() {
        if (this.screen == null) {
            return 16;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        if (!(core instanceof TileEntityAdvancedInfoPanel)) {
            return 16;
        }
        return ((TileEntityAdvancedInfoPanel)core).thickness;
    }
    
    public byte getRotateHor() {
        if (this.screen == null) {
            return 0;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        if (!(core instanceof TileEntityAdvancedInfoPanel)) {
            return 0;
        }
        return ((TileEntityAdvancedInfoPanel)core).rotateHor;
    }
    
    public byte getRotateVert() {
        if (this.screen == null) {
            return 0;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        if (!(core instanceof TileEntityAdvancedInfoPanel)) {
            return 0;
        }
        return ((TileEntityAdvancedInfoPanel)core).rotateVert;
    }
}
