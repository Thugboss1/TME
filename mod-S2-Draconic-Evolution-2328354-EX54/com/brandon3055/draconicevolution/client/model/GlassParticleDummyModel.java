// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import codechicken.lib.model.DummyBakedModel;

public class GlassParticleDummyModel extends DummyBakedModel
{
    public static final GlassParticleDummyModel INSTANCE;
    public TextureAtlasSprite sprite;
    
    public TextureAtlasSprite func_177554_e() {
        if (this.sprite == null) {
            this.sprite = TextureUtils.getBlockTexture("glass");
        }
        return this.sprite;
    }
    
    static {
        INSTANCE = new GlassParticleDummyModel();
    }
}
