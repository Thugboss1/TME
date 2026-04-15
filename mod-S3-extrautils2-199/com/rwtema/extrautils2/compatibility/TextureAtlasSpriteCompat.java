// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import java.util.function.Function;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public abstract class TextureAtlasSpriteCompat extends TextureAtlasSprite
{
    protected TextureAtlasSpriteCompat(final String spriteName) {
        super(spriteName);
    }
    
    public boolean load(final IResourceManager manager, final ResourceLocation location, final Function<ResourceLocation, TextureAtlasSprite> textureGetter) {
        return this.load(manager, location);
    }
    
    public abstract boolean load(final IResourceManager p0, final ResourceLocation p1);
}
