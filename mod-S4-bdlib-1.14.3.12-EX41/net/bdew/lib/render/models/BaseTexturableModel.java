// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.minecraft.client.renderer.block.model.IBakedModel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.function.Function;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraftforge.common.model.IModelState;
import scala.Predef$;
import com.google.common.collect.ImmutableMap;
import scala.Function1;
import scala.collection.Iterable$;
import scala.collection.Iterable;
import scala.collection.JavaConversions$;
import net.minecraft.util.ResourceLocation;
import java.util.Collection;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;
import net.minecraftforge.client.model.IModel;

@ScalaSignature(bytes = "\u0006\u0001\u0005%b!B\u0001\u0003\u0003\u0003i!a\u0005\"bg\u0016$V\r\u001f;ve\u0006\u0014G.Z'pI\u0016d'BA\u0002\u0005\u0003\u0019iw\u000eZ3mg*\u0011QAB\u0001\u0007e\u0016tG-\u001a:\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001aB\u0006\t\u0003\u001fQi\u0011\u0001\u0005\u0006\u0003#I\tA\u0001\\1oO*\t1#\u0001\u0003kCZ\f\u0017BA\u000b\u0011\u0005\u0019y%M[3diB\u0011qCH\u0007\u00021)\u0011\u0011DG\u0001\u0006[>$W\r\u001c\u0006\u00037q\taa\u00197jK:$(BA\u000f\u000b\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!a\b\r\u0003\r%ku\u000eZ3m\u0011\u0015\t\u0003\u0001\"\u0001#\u0003\u0019a\u0014N\\5u}Q\t1\u0005\u0005\u0002%\u00015\t!\u0001C\u0004'\u0001\t\u0007I\u0011A\u0014\u0002\u0011Q,\u0007\u0010^;sKN,\u0012\u0001\u000b\t\u0005SA\u0012$'D\u0001+\u0015\tYC&A\u0005j[6,H/\u00192mK*\u0011QFL\u0001\u000bG>dG.Z2uS>t'\"A\u0018\u0002\u000bM\u001c\u0017\r\\1\n\u0005ER#aA'baB\u00111g\u000e\b\u0003iUj\u0011AL\u0005\u0003m9\na\u0001\u0015:fI\u00164\u0017B\u0001\u001d:\u0005\u0019\u0019FO]5oO*\u0011aG\f\u0005\u0007w\u0001\u0001\u000b\u0011\u0002\u0015\u0002\u0013Q,\u0007\u0010^;sKN\u0004\u0003\"B\u001f\u0001\t\u0003r\u0014aC4fiR+\u0007\u0010^;sKN$\u0012a\u0010\t\u0004\u0001\u000e+U\"A!\u000b\u0005\t\u0013\u0012\u0001B;uS2L!\u0001R!\u0003\u0015\r{G\u000e\\3di&|g\u000e\u0005\u0002G\u00156\tqI\u0003\u0002C\u0011*\u0011\u0011JC\u0001\n[&tWm\u0019:bMRL!aS$\u0003!I+7o\\;sG\u0016dunY1uS>t\u0007\"B'\u0001\t\u0003r\u0015!\u0003:fi\u0016DH/\u001e:f)\ty%\u000b\u0005\u0002%!&\u0011\u0011K\u0001\u0002\u0010%\u0016$X\r\u001f;ve\u0016$Wj\u001c3fY\")a\u0005\u0014a\u0001'B!A+\u0018\u001a3\u001b\u0005)&B\u0001,X\u0003\u001d\u0019w\u000e\u001c7fGRT!\u0001W-\u0002\r\r|W.\\8o\u0015\tQ6,\u0001\u0004h_><G.\u001a\u0006\u00029\u0006\u00191m\\7\n\u0005y+&\u0001D%n[V$\u0018M\u00197f\u001b\u0006\u0004\b\"\u00021\u0001\t\u0003\n\u0017\u0001\u00022bW\u0016$BA\u00197uyB\u00111M[\u0007\u0002I*\u0011\u0011$\u001a\u0006\u0003M\u001e\fQA\u00197pG.T!\u0001[5\u0002\u0011I,g\u000eZ3sKJT!a\u0007%\n\u0005-$'aC%CC.,G-T8eK2DQ!\\0A\u00029\fQa\u001d;bi\u0016\u0004\"a\u001c:\u000e\u0003AT!!G9\u000b\u0005ac\u0012BA:q\u0005-IUj\u001c3fYN#\u0018\r^3\t\u000bU|\u0006\u0019\u0001<\u0002\r\u0019|'/\\1u!\t9(0D\u0001y\u0015\tIx-\u0001\u0004wKJ$X\r_\u0005\u0003wb\u0014ABV3si\u0016Dhi\u001c:nCRDQ!`0A\u0002y\f!CY1lK\u0012$V\r\u001f;ve\u0016<U\r\u001e;feB1q0!\u0002F\u0003\u0013i!!!\u0001\u000b\u0007\u0005\r\u0011)\u0001\u0005gk:\u001cG/[8o\u0013\u0011\t9!!\u0001\u0003\u0011\u0019+hn\u0019;j_:\u0004B!a\u0003\u0002\u00125\u0011\u0011Q\u0002\u0006\u0004\u0003\u001f9\u0017a\u0002;fqR,(/Z\u0005\u0005\u0003'\tiA\u0001\nUKb$XO]3Bi2\f7o\u00159sSR,\u0007bBA\f\u0001\u0019\u0005\u0011\u0011D\u0001\te\u0016\fGNQ1lKR9!-a\u0007\u0002\u001e\u0005}\u0001BB7\u0002\u0016\u0001\u0007a\u000e\u0003\u0004v\u0003+\u0001\rA\u001e\u0005\t\u0003C\t)\u00021\u0001\u0002$\u0005iA/\u001a=ukJ,w)\u001a;uKJ\u0004b\u0001NA\u0013e\u0005%\u0011bAA\u0014]\tIa)\u001e8di&|g.\r")
public abstract class BaseTexturableModel implements IModel
{
    private final Map<String, String> textures;
    
    public Map<String, String> textures() {
        return this.textures;
    }
    
    public Collection<ResourceLocation> getTextures() {
        return JavaConversions$.MODULE$.asJavaCollection((Iterable)this.textures().values().map((Function1)new BaseTexturableModel$$anonfun$getTextures.BaseTexturableModel$$anonfun$getTextures$1(this), Iterable$.MODULE$.canBuildFrom()));
    }
    
    public RetexturedModel retexture(final ImmutableMap<String, String> textures) {
        return new RetexturedModel(this, (Map<String, String>)JavaConversions$.MODULE$.mapAsScalaMap((java.util.Map)textures).toMap(Predef$.MODULE$.$conforms()));
    }
    
    public IBakedModel bake(final IModelState state, final VertexFormat format, final Function<ResourceLocation, TextureAtlasSprite> bakedTextureGetter) {
        return this.realBake(state, format, (Function1<String, TextureAtlasSprite>)new BaseTexturableModel$$anonfun$bake.BaseTexturableModel$$anonfun$bake$1(this, (Function)bakedTextureGetter));
    }
    
    public abstract IBakedModel realBake(final IModelState p0, final VertexFormat p1, final Function1<String, TextureAtlasSprite> p2);
    
    public BaseTexturableModel() {
        this.textures = (Map<String, String>)Predef$.MODULE$.Map().empty();
    }
}
