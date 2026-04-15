// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraft.init.Blocks;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.block.model.SimpleBakedModel;
import net.minecraft.block.state.IBlockState;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraftforge.client.model.IModel;
import net.minecraft.util.registry.IRegistry;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;

public class LeavesModelEventHandler
{
    private static final ModelResourceLocation LEAVES_LOC;
    
    @SubscribeEvent
    public void onTextureStitch(final TextureStitchEvent event) {
        event.getMap().func_174942_a(new ResourceLocation("biomesoplenty:blocks/leaves_flowering_fast"));
    }
    
    @SubscribeEvent
    public void onModelBake(final ModelBakeEvent event) throws Exception {
        final ModelLoader loader = event.getModelLoader();
        final IRegistry<ModelResourceLocation, IBakedModel> registry = (IRegistry<ModelResourceLocation, IBakedModel>)event.getModelRegistry();
        final IBakedModel originalBakedModel = (IBakedModel)registry.func_82594_a((Object)LeavesModelEventHandler.LEAVES_LOC);
        final IModel fastModel = ModelLoaderRegistry.getModel(new ResourceLocation("biomesoplenty:block/flowering_leaves_fast"));
        final IBakedModel bakedFastModel = fastModel.bake(fastModel.getDefaultState(), DefaultVertexFormats.field_176600_a, ModelLoader.defaultTextureGetter());
        registry.func_82595_a((Object)LeavesModelEventHandler.LEAVES_LOC, (Object)new ModelLeaves(originalBakedModel, bakedFastModel));
    }
    
    private static Map<EnumFacing, List<BakedQuad>> generateFacingQuads(final IBakedModel model) {
        final Map<EnumFacing, List<BakedQuad>> faceQuads = Maps.newEnumMap((Class)EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.values()) {
            faceQuads.put(facing, model.func_188616_a((IBlockState)null, facing, 0L));
        }
        return faceQuads;
    }
    
    static {
        LEAVES_LOC = new ModelResourceLocation("biomesoplenty:leaves_3", "variant=flowering");
    }
    
    public class ModelLeaves extends SimpleBakedModel
    {
        private IBakedModel fastModel;
        
        public ModelLeaves(final IBakedModel fancyModel, final IBakedModel fastModel) {
            super(fancyModel.func_188616_a((IBlockState)null, (EnumFacing)null, 0L), generateFacingQuads(fancyModel), fancyModel.func_177555_b(), fancyModel.func_177556_c(), fancyModel.func_177554_e(), fancyModel.func_177552_f(), fancyModel.func_188617_f());
            this.fastModel = fastModel;
        }
        
        public List<BakedQuad> func_188616_a(@Nullable final IBlockState state, @Nullable final EnumFacing side, final long rand) {
            return Blocks.field_150362_t.func_149662_c((IBlockState)null) ? this.fastModel.func_188616_a(state, side, rand) : super.func_188616_a(state, side, rand);
        }
    }
}
