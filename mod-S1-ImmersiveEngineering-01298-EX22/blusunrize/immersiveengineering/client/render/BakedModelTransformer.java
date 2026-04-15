// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraftforge.client.model.pipeline.IVertexConsumer;
import net.minecraftforge.client.model.pipeline.LightUtil;
import net.minecraftforge.client.model.pipeline.UnpackedBakedQuad;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;
import java.util.function.Function;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import java.lang.reflect.Field;

public class BakedModelTransformer
{
    static Field f_unpackedData;
    
    public static IBakedModel transform(final IBakedModel model, final IVertexTransformer transformer, final IBlockState state, final long rand) {
        return transform(model, transformer, state, rand, f -> f);
    }
    
    public static IBakedModel transform(final IBakedModel model, final IVertexTransformer transformer, final IBlockState state, final long rand, final Function<VertexFormat, VertexFormat> formatRemapper) {
        final List<BakedQuad>[] quads = new List[7];
        for (int i = 0; i < quads.length; ++i) {
            quads[i] = new ArrayList<BakedQuad>();
            for (final BakedQuad quad : model.func_188616_a(state, (i == 6) ? null : EnumFacing.func_82600_a(i), rand)) {
                quads[i].add(transform(quad, transformer, formatRemapper));
            }
        }
        return (IBakedModel)new TransformedModel(model, quads);
    }
    
    private static BakedQuad transform(final BakedQuad quad, final IVertexTransformer transformer, final Function<VertexFormat, VertexFormat> formatRemapper) {
        final VertexFormat format = quad.getFormat();
        final VertexFormat newFormat = formatRemapper.apply(format);
        final UnpackedBakedQuad.Builder builder = new UnpackedBakedQuad.Builder(newFormat);
        if (quad.func_178212_b()) {
            builder.setQuadTint(quad.func_178211_c());
        }
        builder.setQuadOrientation(quad.func_178210_d());
        LightUtil.putBakedQuad((IVertexConsumer)builder, quad);
        final UnpackedBakedQuad unpackedQuad = builder.build();
        try {
            final float[][][] unpackedData = getUnpackedData(unpackedQuad);
            final int count = newFormat.func_177345_h();
            for (int v = 0; v < 4; ++v) {
                for (int e = 0; e < count; ++e) {
                    final VertexFormatElement element = newFormat.func_177348_c(e);
                    unpackedData[v][e] = transformer.transform(quad, element.func_177367_b(), element.func_177375_c(), unpackedData[v][e]);
                }
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
        return (BakedQuad)unpackedQuad;
    }
    
    static float[][][] getUnpackedData(final UnpackedBakedQuad unpackedQuad) throws Exception {
        if (BakedModelTransformer.f_unpackedData == null) {
            (BakedModelTransformer.f_unpackedData = ReflectionHelper.findField((Class)UnpackedBakedQuad.class, new String[] { "unpackedData" })).setAccessible(true);
        }
        return (float[][][])BakedModelTransformer.f_unpackedData.get(unpackedQuad);
    }
    
    private static final class TransformedModel implements IBakedModel
    {
        private final IBakedModel parent;
        private final List<BakedQuad>[] quads;
        
        public TransformedModel(final IBakedModel parent, final List<BakedQuad>[] quads) {
            this.parent = parent;
            this.quads = quads;
        }
        
        public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
            return this.quads[(side == null) ? 6 : side.ordinal()];
        }
        
        public boolean func_177555_b() {
            return this.parent.func_177555_b();
        }
        
        public boolean func_177556_c() {
            return this.parent.func_177556_c();
        }
        
        public boolean func_188618_c() {
            return this.parent.func_188618_c();
        }
        
        public TextureAtlasSprite func_177554_e() {
            return this.parent.func_177554_e();
        }
        
        public ItemCameraTransforms func_177552_f() {
            return this.parent.func_177552_f();
        }
        
        public ItemOverrideList func_188617_f() {
            return this.parent.func_188617_f();
        }
    }
    
    public interface IVertexTransformer
    {
        float[] transform(final BakedQuad p0, final VertexFormatElement.EnumType p1, final VertexFormatElement.EnumUsage p2, final float... p3);
    }
}
