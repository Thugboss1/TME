// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.light;

import net.minecraftforge.fml.common.registry.GameRegistry;
import cofh.api.tileentity.ITileInfo;

public class TileIlluminator extends TileLightBase implements ITileInfo
{
    public static void initialize() {
        GameRegistry.registerTileEntity((Class)TileIlluminator.class, "thermalexpansion:light_illuminator");
    }
    
    public static void config() {
    }
}
