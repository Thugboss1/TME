// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class PlaceholderTexture extends TextureAtlasSprite
{
    protected PlaceholderTexture(final String par1) {
        super(par1);
    }
    
    public boolean hasCustomLoader(final IResourceManager manager, final ResourceLocation location) {
        return true;
    }
}
