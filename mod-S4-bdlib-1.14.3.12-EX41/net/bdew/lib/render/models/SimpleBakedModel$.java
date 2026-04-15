// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple10;
import scala.Option;
import scala.Serializable;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.block.state.IBlockState;
import scala.Function4;
import javax.vecmath.Matrix4f;
import scala.Tuple2;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.Function2;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import scala.runtime.AbstractFunction10;

public final class SimpleBakedModel$ extends AbstractFunction10<List<BakedQuad>, Map<EnumFacing, List<BakedQuad>>, TextureAtlasSprite, VertexFormat, Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>>, Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>, ItemOverrideList, Object, Object, Object, SimpleBakedModel> implements Serializable
{
    public static final SimpleBakedModel$ MODULE$;
    
    static {
        new SimpleBakedModel$();
    }
    
    public final String toString() {
        return "SimpleBakedModel";
    }
    
    public SimpleBakedModel apply(final List<BakedQuad> generalQuads, final Map<EnumFacing, List<BakedQuad>> faceQuads, final TextureAtlasSprite texture, final VertexFormat format, final Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>> transforms, final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing, final ItemOverrideList itemOverrideList, final boolean isAmbientOcclusion, final boolean isGui3d, final boolean isBuiltInRenderer) {
        return new SimpleBakedModel(generalQuads, faceQuads, texture, format, transforms, processing, itemOverrideList, isAmbientOcclusion, isGui3d, isBuiltInRenderer);
    }
    
    public Option<Tuple10<List<BakedQuad>, Map<EnumFacing, List<BakedQuad>>, TextureAtlasSprite, VertexFormat, Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>>, Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>, ItemOverrideList, Object, Object, Object>> unapply(final SimpleBakedModel x$0) {
        return (Option<Tuple10<List<BakedQuad>, Map<EnumFacing, List<BakedQuad>>, TextureAtlasSprite, VertexFormat, Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>>, Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>, ItemOverrideList, Object, Object, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple10((Object)x$0.generalQuads(), (Object)x$0.faceQuads(), (Object)x$0.texture(), (Object)x$0.format(), (Object)x$0.transforms(), (Object)x$0.processing(), (Object)x$0.itemOverrideList(), (Object)BoxesRunTime.boxToBoolean(x$0.func_177555_b()), (Object)BoxesRunTime.boxToBoolean(x$0.func_177556_c()), (Object)BoxesRunTime.boxToBoolean(x$0.func_188618_c()))));
    }
    
    private Object readResolve() {
        return SimpleBakedModel$.MODULE$;
    }
    
    private SimpleBakedModel$() {
        MODULE$ = this;
    }
}
