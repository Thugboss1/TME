// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.textures;

import com.rwtema.extrautils2.backend.model.Box;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class TextureComponent
{
    public final TextureAtlasSprite sprite;
    public final int u0;
    public final int u1;
    public final int v0;
    public final int v1;
    
    public TextureComponent(final TextureAtlasSprite sprite, final int u0, final int v0, final int u1, final int v1) {
        this.sprite = sprite;
        this.u0 = u0;
        this.u1 = u1;
        this.v0 = v0;
        this.v1 = v1;
    }
    
    public Box makeQuad(final EnumFacing side) {
        return new Box(0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f);
    }
}
