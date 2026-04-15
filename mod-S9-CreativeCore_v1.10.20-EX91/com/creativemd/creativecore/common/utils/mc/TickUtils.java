// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.client.CreativeCoreClient;

public class TickUtils
{
    @SideOnly(Side.CLIENT)
    private static float getPartialTickTimeClient() {
        return CreativeCoreClient.getRenderPartialTicks();
    }
    
    public static float getPartialTickTime() {
        if (FMLCommonHandler.instance().getSide().isClient()) {
            return getPartialTickTimeClient();
        }
        return 1.0f;
    }
}
