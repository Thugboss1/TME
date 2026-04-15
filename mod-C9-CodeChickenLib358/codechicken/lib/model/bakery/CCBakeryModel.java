// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakery;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.google.common.collect.ImmutableList;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import java.util.Collections;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.block.state.IBlockState;
import codechicken.lib.render.particle.IModelParticleProvider;
import net.minecraft.client.renderer.block.model.IBakedModel;

public class CCBakeryModel implements IBakedModel, IModelParticleProvider
{
    public CCBakeryModel() {
    }
    
    @Deprecated
    public CCBakeryModel(final String nope) {
    }
    
    public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
        return ModelBakery.getCachedModel((IExtendedBlockState)state).func_188616_a(state, side, rand);
    }
    
    public boolean func_177555_b() {
        return true;
    }
    
    public boolean func_177556_c() {
        return false;
    }
    
    public boolean func_188618_c() {
        return false;
    }
    
    public TextureAtlasSprite func_177554_e() {
        return TextureUtils.getMissingSprite();
    }
    
    public Set<TextureAtlasSprite> getHitEffects(@Nonnull final RayTraceResult traceResult, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IBakedModel model = ModelBakery.getCachedModel((IExtendedBlockState)state);
        if (model instanceof IModelParticleProvider) {
            return ((IModelParticleProvider)model).getHitEffects(traceResult, state, world, pos);
        }
        return Collections.emptySet();
    }
    
    public Set<TextureAtlasSprite> getDestroyEffects(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final IBakedModel model = ModelBakery.getCachedModel((IExtendedBlockState)state);
        if (model instanceof IModelParticleProvider) {
            return ((IModelParticleProvider)model).getDestroyEffects(state, world, pos);
        }
        return Collections.emptySet();
    }
    
    public ItemOverrideList func_188617_f() {
        return new ItemOverrideList(ImmutableList.of()) {
            public IBakedModel handleItemState(final IBakedModel originalModel, final ItemStack stack, final World world, final EntityLivingBase entity) {
                final IBakedModel model = ModelBakery.getCachedItemModel(stack);
                if (model == null) {
                    return originalModel;
                }
                return model;
            }
        };
    }
}
