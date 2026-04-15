// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.particle;

import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;

public interface IModelParticleProvider extends IBakedModel
{
    default TextureAtlasSprite func_177554_e() {
        return TextureUtils.getMissingSprite();
    }
    
    Set<TextureAtlasSprite> getHitEffects(@Nonnull final RayTraceResult p0, final IBlockState p1, final IBlockAccess p2, final BlockPos p3);
    
    Set<TextureAtlasSprite> getDestroyEffects(final IBlockState p0, final IBlockAccess p1, final BlockPos p2);
}
