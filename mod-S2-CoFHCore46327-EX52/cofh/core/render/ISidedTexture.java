// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public interface ISidedTexture
{
    int getNumPasses();
    
    TextureAtlasSprite getTexture(final int p0, final int p1);
}
