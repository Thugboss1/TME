// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import javax.annotation.Nullable;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Supplier;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.function.Function;

public class BoxQuadListDeferred extends Box
{
    private final Function<EnumFacing, List<BakedQuad>> quadCreator;
    private Supplier<TextureAtlasSprite> textureSupplier;
    
    public BoxQuadListDeferred(final float x0, final float y0, final float z0, final float x1, final float y1, final float z1, final Supplier<TextureAtlasSprite> textureSupplier, final Function<EnumFacing, List<BakedQuad>> quadCreator) {
        super(x0, y0, z0, x1, y1, z1);
        this.textureSupplier = textureSupplier;
        this.quadCreator = quadCreator;
    }
    
    @Override
    public TextureAtlasSprite getTex() {
        return this.textureSupplier.get();
    }
    
    @Override
    public List<BakedQuad> makeQuads(@Nullable final EnumFacing side) {
        return this.quadCreator.apply(side);
    }
}
