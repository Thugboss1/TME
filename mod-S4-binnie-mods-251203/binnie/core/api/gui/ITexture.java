// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.api.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.ResourceLocation;

public interface ITexture
{
    IArea getArea();
    
    IBorder getBorder();
    
    @SideOnly(Side.CLIENT)
    ResourceLocation getResourceLocation();
    
    IBorder getTotalPadding();
    
    int width();
    
    int height();
    
    ITexture crop(final Alignment p0, final int p1);
    
    ITexture crop(final IBorder p0);
}
