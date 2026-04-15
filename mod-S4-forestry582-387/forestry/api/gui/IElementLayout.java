// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public interface IElementLayout extends IElementGroup
{
    IElementLayout setDistance(final int p0);
    
    int getDistance();
    
    int getSize();
}
