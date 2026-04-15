// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.gui.resource.stylesheet;

import binnie.core.gui.resource.textures.Texture;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IStyleSheet
{
    @SideOnly(Side.CLIENT)
    boolean hasTexture(final Object p0);
    
    @SideOnly(Side.CLIENT)
    Texture getTexture(final Object p0);
}
