// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.Predef$;
import scala.Function1;
import scala.collection.TraversableOnce;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.common.model.IModelState;
import scala.collection.GenTraversableOnce;
import scala.collection.Iterable$;
import scala.collection.Iterable;
import scala.collection.JavaConversions$;
import java.util.Collection;
import net.minecraftforge.client.model.IModel;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.Function0;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import scala.collection.immutable.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.state.IBlockState;
import scala.collection.immutable.List$;
import net.minecraft.util.ResourceLocation;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005Eh!B\u0001\u0003\u0003\u0003i!!D'pI\u0016dWI\u001c5b]\u000e,'O\u0003\u0002\u0004\t\u00051Qn\u001c3fYNT!!\u0002\u0004\u0002\rI,g\u000eZ3s\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0002#\u0005)1oY1mC&\u00111\u0003\u0005\u0002\u0007\u0003:L(+\u001a4\t\u000bU\u0001A\u0011\u0001\f\u0002\rqJg.\u001b;?)\u00059\u0002C\u0001\r\u0001\u001b\u0005\u0011\u0001\"\u0002\u000e\u0001\t\u0003Y\u0012AG1eI&$\u0018n\u001c8bYR+\u0007\u0010^;sK2{7-\u0019;j_:\u001cX#\u0001\u000f\u0011\u0007u\u0011C%D\u0001\u001f\u0015\ty\u0002%A\u0005j[6,H/\u00192mK*\u0011\u0011\u0005E\u0001\u000bG>dG.Z2uS>t\u0017BA\u0012\u001f\u0005\u0011a\u0015n\u001d;\u0011\u0005\u0015RS\"\u0001\u0014\u000b\u0005\u001dB\u0013\u0001B;uS2T!!\u000b\u0006\u0002\u00135Lg.Z2sC\u001a$\u0018BA\u0016'\u0005A\u0011Vm]8ve\u000e,Gj\\2bi&|g\u000eC\u0003.\u0001\u0011\u0005a&A\tqe>\u001cWm]:CY>\u001c7.U;bIN$ba\f$O'b;\u0007c\u0001\u00199u9\u0011\u0011G\u000e\b\u0003eUj\u0011a\r\u0006\u0003i1\ta\u0001\u0010:p_Rt\u0014\"A\t\n\u0005]\u0002\u0012a\u00029bG.\fw-Z\u0005\u0003GeR!a\u000e\t\u0011\u0005m\"U\"\u0001\u001f\u000b\u0005ur\u0014!B7pI\u0016d'BA A\u0003\u0015\u0011Gn\\2l\u0015\t\t%)\u0001\u0005sK:$WM]3s\u0015\t\u0019\u0005&\u0001\u0004dY&,g\u000e^\u0005\u0003\u000br\u0012\u0011BQ1lK\u0012\fV/\u00193\t\u000b\u001dc\u0003\u0019\u0001%\u0002\u000bM$\u0018\r^3\u0011\u0005%cU\"\u0001&\u000b\u0005\u001d[%BA )\u0013\ti%JA\u0006J\u00052|7m[*uCR,\u0007\"B(-\u0001\u0004\u0001\u0016\u0001B:jI\u0016\u0004\"!J)\n\u0005I3#AC#ok64\u0015mY5oO\")A\u000b\fa\u0001+\u0006!!/\u00198e!\tya+\u0003\u0002X!\t!Aj\u001c8h\u0011\u0015IF\u00061\u0001[\u0003!!X\r\u001f;ve\u0016\u001c\b\u0003B._I\u0005t!a\u0004/\n\u0005u\u0003\u0012A\u0002)sK\u0012,g-\u0003\u0002`A\n\u0019Q*\u00199\u000b\u0005u\u0003\u0002C\u00012f\u001b\u0005\u0019'B\u00013A\u0003\u001d!X\r\u001f;ve\u0016L!AZ2\u0003%Q+\u0007\u0010^;sK\u0006#H.Y:TaJLG/\u001a\u0005\u0006Q2\u0002\r![\u0001\u0005E\u0006\u001cX\rE\u0002\u0010U>J!a\u001b\t\u0003\u0013\u0019+hn\u0019;j_:\u0004\u0004\"B7\u0001\t\u0003q\u0017\u0001\u00059s_\u000e,7o]%uK6\fV/\u00193t)%ysn\u001e=z\u0003;\ty\u0002C\u0003qY\u0002\u0007\u0011/A\u0003ti\u0006\u001c7\u000e\u0005\u0002sk6\t1O\u0003\u0002uQ\u0005!\u0011\u000e^3n\u0013\t18OA\u0005Ji\u0016l7\u000b^1dW\")q\n\u001ca\u0001!\")A\u000b\u001ca\u0001+\")!\u0010\u001ca\u0001w\u0006!Qn\u001c3f!\ra\u0018q\u0003\b\u0004{\u0006Mab\u0001@\u0002\u00129\u0019q0a\u0004\u000f\t\u0005\u0005\u0011Q\u0002\b\u0005\u0003\u0007\tYA\u0004\u0003\u0002\u0006\u0005%ab\u0001\u001a\u0002\b%\t1\"\u0003\u0002*\u0015%\u00111\tK\u0005\u0003\u0003\nK!a\u0010!\n\u0005ur\u0014bAA\u000by\u0005!\u0012\n^3n\u0007\u0006lWM]1Ue\u0006t7OZ8s[NLA!!\u0007\u0002\u001c\tiAK]1og\u001a|'/\u001c+za\u0016T1!!\u0006=\u0011\u0015IF\u000e1\u0001[\u0011\u0015AG\u000e1\u0001j\u0011\u001d\t\u0019\u0003\u0001C\u0001\u0003K\tAa\u001e:baR!\u0011qEA\u001c!\u0011\tI#a\r\u000e\u0005\u0005-\"bA\u001f\u0002.)\u00191)a\f\u000b\u0007\u0005E\"\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\t\u0005U\u00121\u0006\u0002\u0007\u00136{G-\u001a7\t\u000f!\f\t\u00031\u0001\u0002(!9\u00111\b\u0001\u0005\u0002\u0005u\u0012aB2p[B|7/\u001a\u000b\u0005\u0003\u007f\t)\u0005E\u0002\u0019\u0003\u0003J1!a\u0011\u0003\u0005U\u0019u.\u001c9pg\u0016$Wj\u001c3fY\u0016s\u0007.\u00198dKJDq!a\u0012\u0002:\u0001\u0007q#\u0001\u0003uQ\u0006$hABA&\u0001\u0011\tiEA\nT[\u0006\u0014H/\u00168cC.,Gm\u0016:baB,'o\u0005\u0004\u0002J\u0005=\u0013q\u0005\t\u0005\u0003#\nY&\u0004\u0002\u0002T)!\u0011QKA,\u0003\u0011a\u0017M\\4\u000b\u0005\u0005e\u0013\u0001\u00026bm\u0006LA!!\u0018\u0002T\t1qJ\u00196fGRD!\u0002[A%\u0005\u0003\u0005\u000b\u0011BA\u0014\u0011\u001d)\u0012\u0011\nC\u0001\u0003G\"B!!\u001a\u0002jA!\u0011qMA%\u001b\u0005\u0001\u0001b\u00025\u0002b\u0001\u0007\u0011q\u0005\u0005\t\u0003[\nI\u0005\"\u0011\u0002p\u0005Yq-\u001a;UKb$XO]3t)\t\t\t\bE\u0003\u0002t\u0005]D%\u0004\u0002\u0002v)\u0019q%a\u0016\n\t\u0005e\u0014Q\u000f\u0002\u000b\u0007>dG.Z2uS>t\u0007\u0002CA?\u0003\u0013\"\t%a \u0002\u001f\u001d,G\u000fR3gCVdGo\u0015;bi\u0016$\"!!!\u0011\t\u0005\r\u00151R\u0007\u0003\u0003\u000bS1!PAD\u0015\u0011\tI)a\f\u0002\r\r|W.\\8o\u0013\u0011\ti)!\"\u0003\u0017%ku\u000eZ3m'R\fG/\u001a\u0005\t\u0003#\u000bI\u0005\"\u0011\u0002p\u0005yq-\u001a;EKB,g\u000eZ3oG&,7\u000f\u0003\u0005\u0002\u0016\u0006%C\u0011IAL\u0003%\u0011X\r^3yiV\u0014X\r\u0006\u0003\u0002(\u0005e\u0005bB-\u0002\u0014\u0002\u0007\u00111\u0014\t\t\u0003;\u000bi+!-\u000226\u0011\u0011q\u0014\u0006\u0005\u0003C\u000b\u0019+A\u0004d_2dWm\u0019;\u000b\t\u0005%\u0015Q\u0015\u0006\u0005\u0003O\u000bI+\u0001\u0004h_><G.\u001a\u0006\u0003\u0003W\u000b1aY8n\u0013\u0011\ty+a(\u0003\u0019%kW.\u001e;bE2,W*\u00199\u0011\u0007m\u000b\u0019,C\u0002\u00026\u0002\u0014aa\u0015;sS:<\u0007\u0002CA]\u0003\u0013\"\t%a/\u0002\t\t\f7.\u001a\u000b\t\u0003{\u000by-!5\u0002bJ1\u0011qXAb\u0003\u00134q!!1\u00028\u0002\tiL\u0001\u0007=e\u00164\u0017N\\3nK:$h\bE\u0002\u0019\u0003\u000bL1!a2\u0003\u0005=\u0011\u0015m[3e\u001b>$W\r\u001c)s_bL\bc\u0001\r\u0002L&\u0019\u0011Q\u001a\u0002\u0003\u001dMk\u0017M\u001d;Ji\u0016lWj\u001c3fY\"9q)a.A\u0002\u0005\u0005\u0005\u0002CAj\u0003o\u0003\r!!6\u0002\r\u0019|'/\\1u!\u0011\t9.!8\u000e\u0005\u0005e'bAAn\u0001\u00061a/\u001a:uKbLA!a8\u0002Z\naa+\u001a:uKb4uN]7bi\"A\u00111]A\\\u0001\u0004\t)/\u0001\ncC.,G\rV3yiV\u0014XmR3ui\u0016\u0014\bCBAt\u0003[$\u0013-\u0004\u0002\u0002j*!\u00111^A;\u0003!1WO\\2uS>t\u0017\u0002BAx\u0003S\u0014\u0001BR;oGRLwN\u001c")
public abstract class ModelEnhancer
{
    public List<ResourceLocation> additionalTextureLocations() {
        return (List<ResourceLocation>)List$.MODULE$.empty();
    }
    
    public List<BakedQuad> processBlockQuads(final IBlockState state, final EnumFacing side, final long rand, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        return (List<BakedQuad>)base.apply();
    }
    
    public List<BakedQuad> processItemQuads(final ItemStack stack, final EnumFacing side, final long rand, final ItemCameraTransforms.TransformType mode, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        return (List<BakedQuad>)base.apply();
    }
    
    public IModel wrap(final IModel base) {
        return (IModel)new SmartUnbakedWrapper(base);
    }
    
    public ComposedModelEnhancer compose(final ModelEnhancer that) {
        return new ComposedModelEnhancer(this, that);
    }
    
    public class SmartUnbakedWrapper implements IModel
    {
        private final IModel base;
        
        public Collection<ResourceLocation> getTextures() {
            return JavaConversions$.MODULE$.asJavaCollection((Iterable)JavaConversions$.MODULE$.collectionAsScalaIterable(this.base.getTextures()).$plus$plus((GenTraversableOnce)this.net$bdew$lib$render$models$ModelEnhancer$SmartUnbakedWrapper$$$outer().additionalTextureLocations(), Iterable$.MODULE$.canBuildFrom()));
        }
        
        public IModelState getDefaultState() {
            return this.base.getDefaultState();
        }
        
        public Collection<ResourceLocation> getDependencies() {
            return this.base.getDependencies();
        }
        
        public IModel retexture(final ImmutableMap<String, String> textures) {
            return this.net$bdew$lib$render$models$ModelEnhancer$SmartUnbakedWrapper$$$outer().wrap(this.base.retexture((ImmutableMap)textures));
        }
        
        public BakedModelProxy bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
            final IBakedModel baked = this.base.bake(state, format, (Function)bakedTextureGetter);
            final Map additionalSprites = ((TraversableOnce)this.net$bdew$lib$render$models$ModelEnhancer$SmartUnbakedWrapper$$$outer().additionalTextureLocations().map((Function1)new ModelEnhancer$SmartUnbakedWrapper$$anonfun.ModelEnhancer$SmartUnbakedWrapper$$anonfun$1(this, (Function)bakedTextureGetter), List$.MODULE$.canBuildFrom())).toMap(Predef$.MODULE$.$conforms());
            return (BakedModelProxy)new ModelEnhancer$SmartUnbakedWrapper$$anon.ModelEnhancer$SmartUnbakedWrapper$$anon$1(this, baked, additionalSprites);
        }
        
        public /* synthetic */ ModelEnhancer net$bdew$lib$render$models$ModelEnhancer$SmartUnbakedWrapper$$$outer() {
            return ModelEnhancer.this;
        }
        
        public SmartUnbakedWrapper(final IModel base) {
            this.base = base;
            if (ModelEnhancer.this == null) {
                throw null;
            }
        }
    }
}
