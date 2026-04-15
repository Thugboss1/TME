// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.modcompat;

import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.ResourceLocation;
import slimeknights.tconstruct.library.client.MaterialRenderInfo;

public class MRISupplier extends MaterialRenderInfo.AbstractMaterialRenderInfo
{
    private XUTinkerMaterial owner;
    
    public MRISupplier(final String suffix, final XUTinkerMaterial owner) {
        this.owner = owner;
        this.setTextureSuffix(suffix);
    }
    
    public TextureAtlasSprite getTexture(final ResourceLocation baseTexture, final String location) {
        return this.owner.createTexture(baseTexture, location);
    }
}
