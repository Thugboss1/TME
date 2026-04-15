// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.render;

import codechicken.lib.vec.Cuboid6;
import codechicken.lib.vec.uv.IconTransformation;
import codechicken.lib.render.pipeline.IVertexOperation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import codechicken.lib.render.CCRenderState;
import codechicken.lib.render.CCModel;
import codechicken.lib.model.bakery.generation.ILayeredBlockBakery;

public abstract class CubeBakeryBase implements ILayeredBlockBakery
{
    static CCModel model;
    
    public void renderFace(final CCRenderState ccrs, final EnumFacing face, final TextureAtlasSprite sprite, final int colorMask) {
        if (sprite != null) {
            final int i = face.ordinal();
            ccrs.baseColour = colorMask;
            CubeBakeryBase.model.render(ccrs, i * 4, i * 4 + 4, new IVertexOperation[] { (IVertexOperation)new IconTransformation(sprite) });
            ccrs.baseColour = -1;
        }
    }
    
    public void renderFaceOverlay(final CCRenderState ccrs, final EnumFacing face, final TextureAtlasSprite sprite, final int colorMask) {
        if (sprite != null) {
            final int i = face.ordinal();
            ccrs.baseColour = colorMask;
            CubeBakeryBase.model.render(ccrs, i * 4 + 24, i * 4 + 4 + 24, new IVertexOperation[] { (IVertexOperation)new IconTransformation(sprite) });
            ccrs.baseColour = -1;
        }
    }
    
    static {
        (CubeBakeryBase.model = CCModel.quadModel(48)).generateBlock(0, Cuboid6.full);
        CubeBakeryBase.model.generateBlock(24, Cuboid6.full.copy().expand(3.9999998989515007E-4));
        CubeBakeryBase.model.computeNormals();
        CubeBakeryBase.model.shrinkUVs(0.001953125);
    }
}
