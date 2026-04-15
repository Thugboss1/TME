// 
// Decompiled by Procyon v0.6.0
// 

package binnie.design.api;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface ILayout
{
    IPattern getPattern();
    
    boolean isInverted();
    
    ILayout rotateRight();
    
    ILayout rotateLeft();
    
    ILayout flipHorizontal();
    
    ILayout flipVertical();
    
    ILayout invert();
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getPrimarySprite(final IDesignSystem p0);
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getSecondarySprite(final IDesignSystem p0);
}
