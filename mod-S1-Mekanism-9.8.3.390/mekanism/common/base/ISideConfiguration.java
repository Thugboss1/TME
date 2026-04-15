// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.tile.component.TileComponentEjector;
import net.minecraft.util.EnumFacing;
import mekanism.common.tile.component.TileComponentConfig;

public interface ISideConfiguration
{
    TileComponentConfig getConfig();
    
    EnumFacing getOrientation();
    
    TileComponentEjector getEjector();
}
