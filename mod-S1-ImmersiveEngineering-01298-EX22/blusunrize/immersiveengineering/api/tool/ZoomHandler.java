// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public class ZoomHandler
{
    public static float fovZoom;
    public static boolean isZooming;
    
    static {
        ZoomHandler.fovZoom = 1.0f;
        ZoomHandler.isZooming = false;
    }
    
    public interface IZoomTool
    {
        boolean canZoom(final ItemStack p0, final EntityPlayer p1);
        
        float[] getZoomSteps(final ItemStack p0, final EntityPlayer p1);
    }
}
