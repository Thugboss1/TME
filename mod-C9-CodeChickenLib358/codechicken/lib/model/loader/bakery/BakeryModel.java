// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.loader.bakery;

import net.minecraftforge.common.model.TRSRTransformation;
import codechicken.lib.model.bakery.CCBakeryModel;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;

public class BakeryModel implements IModel
{
    public static final BakeryModel INSTANCE;
    
    public Collection<ResourceLocation> getDependencies() {
        return (Collection<ResourceLocation>)ImmutableList.of();
    }
    
    public Collection<ResourceLocation> getTextures() {
        return (Collection<ResourceLocation>)ImmutableList.of();
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return (IBakedModel)new CCBakeryModel();
    }
    
    public IModelState getDefaultState() {
        return (IModelState)TRSRTransformation.identity();
    }
    
    static {
        INSTANCE = new BakeryModel();
    }
}
