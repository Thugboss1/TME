// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.model.bakedmodels;

import net.minecraftforge.client.model.PerspectiveMapWrapper;
import javax.vecmath.Matrix4f;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.client.model.pipeline.LightUtil;
import codechicken.lib.util.VertexDataUtils;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import codechicken.lib.vec.Vector3;
import java.util.Set;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import javax.annotation.Nonnull;
import net.minecraft.util.math.RayTraceResult;
import java.util.Collection;
import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.IBakedModel;
import codechicken.lib.render.particle.IModelParticleProvider;

public abstract class AbstractBakedPropertiesModel implements IModelParticleProvider, IBakedModel
{
    protected final ModelProperties properties;
    
    public AbstractBakedPropertiesModel(final ModelProperties properties) {
        this.properties = properties;
    }
    
    public boolean func_177555_b() {
        return this.properties.isAmbientOcclusion();
    }
    
    public boolean func_177556_c() {
        return this.properties.isGui3d();
    }
    
    public boolean func_188618_c() {
        return this.properties.isBuiltInRenderer();
    }
    
    @Override
    public TextureAtlasSprite func_177554_e() {
        return this.properties.getParticleTexture();
    }
    
    protected List<BakedQuad> getAllQuads(final IBlockState state) {
        final List<BakedQuad> allQuads = new LinkedList<BakedQuad>();
        allQuads.addAll(this.func_188616_a(state, (EnumFacing)null, 0L));
        for (final EnumFacing face : EnumFacing.field_82609_l) {
            allQuads.addAll(this.func_188616_a(state, face, 0L));
        }
        return allQuads;
    }
    
    @Override
    public Set<TextureAtlasSprite> getHitEffects(@Nonnull final RayTraceResult traceResult, final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final Vector3 vec = new Vector3(traceResult.field_72307_f).subtract(traceResult.func_178782_a());
        return this.getAllQuads(state).stream().filter(quad -> quad.func_178210_d() == traceResult.field_178784_b).filter(quad -> this.checkDepth(quad, vec, traceResult.field_178784_b)).map((Function<? super Object, ?>)BakedQuad::func_187508_a).collect((Collector<? super Object, ?, Set<TextureAtlasSprite>>)Collectors.toSet());
    }
    
    protected boolean checkDepth(final BakedQuad quad, final Vector3 hit, final EnumFacing hitFace) {
        final int[] quadData = quad.func_178209_a();
        final VertexFormat format = quad.getFormat();
        final int e = VertexDataUtils.getPositionElement(format);
        final Vector3 posVec = new Vector3();
        final float[] pos = new float[4];
        for (int v = 0; v < 4; ++v) {
            LightUtil.unpack(quadData, pos, format, v, e);
            posVec.add(pos[0], pos[1], pos[2]);
        }
        posVec.divide(4.0);
        double diff = 0.0;
        switch (hitFace.func_176740_k()) {
            case X: {
                diff = Math.abs(hit.x - posVec.x);
                break;
            }
            case Y: {
                diff = Math.abs(hit.y - posVec.y);
                break;
            }
            case Z: {
                diff = Math.abs(hit.z - posVec.z);
                break;
            }
        }
        return diff <= 0.01;
    }
    
    @Override
    public Set<TextureAtlasSprite> getDestroyEffects(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return this.getAllQuads(state).stream().map((Function<? super Object, ?>)BakedQuad::func_187508_a).collect((Collector<? super Object, ?, Set<TextureAtlasSprite>>)Collectors.toSet());
    }
    
    public Pair<? extends IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        if (this.properties instanceof ModelProperties.PerspectiveProperties) {
            return (Pair<? extends IBakedModel, Matrix4f>)PerspectiveMapWrapper.handlePerspective((IBakedModel)this, ((ModelProperties.PerspectiveProperties)this.properties).getModelState(), cameraTransformType);
        }
        return (Pair<? extends IBakedModel, Matrix4f>)super.handlePerspective(cameraTransformType);
    }
}
