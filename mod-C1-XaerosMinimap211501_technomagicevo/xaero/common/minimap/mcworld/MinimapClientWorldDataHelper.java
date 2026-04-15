// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.minimap.mcworld;

import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.Minecraft;

public class MinimapClientWorldDataHelper
{
    public static MinimapClientWorldData getCurrentWorldData() {
        return getWorldData(Minecraft.func_71410_x().field_71441_e);
    }
    
    public static MinimapClientWorldData getWorldData(final WorldClient clientWorld) {
        final IXaeroMinimapClientWorld inter = (IXaeroMinimapClientWorld)clientWorld;
        MinimapClientWorldData minimapWorldData = inter.getXaero_minimapData();
        if (minimapWorldData == null) {
            inter.setXaero_minimapData(minimapWorldData = new MinimapClientWorldData(clientWorld));
        }
        return minimapWorldData;
    }
}
