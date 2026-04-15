// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.core;

import net.minecraft.client.renderer.block.model.BakedQuad;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.IBakedModel;

@Deprecated
@SideOnly(Side.CLIENT)
public interface IModelBakerModel extends IBakedModel
{
    void setGui3d(final boolean p0);
    
    void setAmbientOcclusion(final boolean p0);
    
    void setParticleSprite(final TextureAtlasSprite p0);
    
    void addQuad(@Nullable final EnumFacing p0, final BakedQuad p1);
    
    void setRotation(final float[] p0);
    
    void setTranslation(final float[] p0);
    
    void setScale(final float[] p0);
    
    float[] getRotation();
    
    float[] getTranslation();
    
    float[] getScale();
}
