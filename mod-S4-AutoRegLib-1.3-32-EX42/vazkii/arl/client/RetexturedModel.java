// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.client;

import javax.annotation.Nonnull;
import net.minecraftforge.client.model.ModelLoader;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.property.IUnlistedProperty;
import vazkii.arl.interf.IStateMapperProvider;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.model.BakedModelWrapper;

public class RetexturedModel extends BakedModelWrapper<IBakedModel>
{
    private IModel model;
    private final VertexFormat format;
    private final String textureKey;
    
    public RetexturedModel(final IBakedModel originalModel, final IModel model, final VertexFormat format, final String textureKey) {
        super(originalModel);
        this.model = model;
        this.format = format;
        this.textureKey = textureKey;
    }
    
    @Nonnull
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        IBakedModel bakedModel = this.originalModel;
        if (state instanceof IExtendedBlockState) {
            final IExtendedBlockState extendedState = (IExtendedBlockState)state;
            final String texture = (String)extendedState.getValue((IUnlistedProperty)IStateMapperProvider.TEXTURE);
            if (texture != null) {
                final IModel retextured = this.model.retexture(ImmutableMap.of((Object)this.textureKey, (Object)texture));
                bakedModel = retextured.bake(retextured.getDefaultState(), this.format, ModelLoader.defaultTextureGetter());
            }
        }
        return bakedModel.func_188616_a(state, side, rand);
    }
}
