// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.spatial;

import com.google.common.collect.ImmutableMap;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import net.minecraft.util.ResourceLocation;
import appeng.bootstrap.BlockRenderingCustomizer;

public class SpatialPylonRendering extends BlockRenderingCustomizer
{
    private static final ResourceLocation MODEL_ID;
    
    @SideOnly(Side.CLIENT)
    @Override
    public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
        rendering.builtInModel(SpatialPylonRendering.MODEL_ID.func_110623_a(), (IModel)new SpatialPylonModel());
        rendering.stateMapper(this::mapState);
    }
    
    private Map<IBlockState, ModelResourceLocation> mapState(final Block block) {
        return (Map<IBlockState, ModelResourceLocation>)ImmutableMap.of((Object)block.func_176223_P(), (Object)new ModelResourceLocation(SpatialPylonRendering.MODEL_ID, "normal"));
    }
    
    static {
        MODEL_ID = new ResourceLocation("appliedenergistics2", "models/blocks/spatial_pylon/builtin");
    }
}
