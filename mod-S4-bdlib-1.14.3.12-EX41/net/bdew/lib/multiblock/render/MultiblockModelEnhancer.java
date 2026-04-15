// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.render;

import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.client.MinecraftForgeClient;
import scala.runtime.ObjectRef;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.Function0;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.block.state.IBlockState;
import scala.collection.GenTraversableOnce;
import scala.collection.Seq;
import scala.collection.immutable.List$;
import net.minecraft.util.ResourceLocation;
import scala.collection.immutable.List;
import scala.runtime.BoxedUnit;
import scala.Function1;
import scala.Tuple2;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.Predef$;
import net.bdew.lib.render.primitive.Quad;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.bdew.lib.multiblock.ResourceProvider;
import scala.reflect.ScalaSignature;
import net.bdew.lib.render.connected.ConnectedModelEnhancer;

@ScalaSignature(bytes = "\u0006\u0001\u0005%a\u0001B\u0001\u0003\u00015\u0011q#T;mi&\u0014Gn\\2l\u001b>$W\r\\#oQ\u0006t7-\u001a:\u000b\u0005\r!\u0011A\u0002:f]\u0012,'O\u0003\u0002\u0006\r\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\t\u0001a\u0002\u0005\u0002\u0010'5\t\u0001C\u0003\u0002\u0012%\u0005I1m\u001c8oK\u000e$X\r\u001a\u0006\u0003\u0007\u0019I!\u0001\u0006\t\u0003-\r{gN\\3di\u0016$Wj\u001c3fY\u0016s\u0007.\u00198dKJD\u0001B\u0006\u0001\u0003\u0002\u0003\u0006IaF\u0001\ne\u0016\u001cx.\u001e:dKN\u0004\"\u0001G\r\u000e\u0003\u0011I!A\u0007\u0003\u0003!I+7o\\;sG\u0016\u0004&o\u001c<jI\u0016\u0014\b\"\u0002\u000f\u0001\t\u0003i\u0012A\u0002\u001fj]&$h\b\u0006\u0002\u001fAA\u0011q\u0004A\u0007\u0002\u0005!)ac\u0007a\u0001/!)!\u0005\u0001C!G\u0005Q\u0012\r\u001a3ji&|g.\u00197UKb$XO]3M_\u000e\fG/[8ogV\tA\u0005E\u0002&Y9j\u0011A\n\u0006\u0003O!\n\u0011\"[7nkR\f'\r\\3\u000b\u0005%R\u0013AC2pY2,7\r^5p]*\t1&A\u0003tG\u0006d\u0017-\u0003\u0002.M\t!A*[:u!\tyC'D\u00011\u0015\t\t$'\u0001\u0003vi&d'BA\u001a\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u00026a\t\u0001\"+Z:pkJ\u001cW\rT8dCRLwN\u001c\u0005\to\u0001A)\u0019!C\u0001q\u0005)\u0011/^1egV\t\u0011\b\u0005\u0003&uqz\u0014BA\u001e'\u0005\ri\u0015\r\u001d\t\u0003_uJ!A\u0010\u0019\u0003\u0015\u0015sW/\u001c$bG&tw\r\u0005\u0002A\u00076\t\u0011I\u0003\u0002C%\u0005I\u0001O]5nSRLg/Z\u0005\u0003\t\u0006\u0013A!U;bI\"Aa\t\u0001E\u0001B\u0003&\u0011(\u0001\u0004rk\u0006$7\u000f\t\u0005\u0006\u0011\u0002!\t%S\u0001\u0012aJ|7-Z:t\u00052|7m[)vC\u0012\u001cHC\u0002&bS.\fx\u0010E\u0002L'Vs!\u0001T)\u000f\u00055\u0003V\"\u0001(\u000b\u0005=c\u0011A\u0002\u001fs_>$h(C\u0001,\u0013\t\u0011&&A\u0004qC\u000e\\\u0017mZ3\n\u00055\"&B\u0001*+!\t1v,D\u0001X\u0015\tA\u0016,A\u0003n_\u0012,GN\u0003\u0002[7\u0006)!\r\\8dW*\u0011A,X\u0001\te\u0016tG-\u001a:fe*\u0011aLM\u0001\u0007G2LWM\u001c;\n\u0005\u0001<&!\u0003\"bW\u0016$\u0017+^1e\u0011\u0015\u0011w\t1\u0001d\u0003\u0015\u0019H/\u0019;f!\t!w-D\u0001f\u0015\t\u0011gM\u0003\u0002[e%\u0011\u0001.\u001a\u0002\f\u0013\ncwnY6Ti\u0006$X\rC\u0003k\u000f\u0002\u0007A(\u0001\u0003tS\u0012,\u0007\"\u00027H\u0001\u0004i\u0017\u0001\u0002:b]\u0012\u0004\"A\\8\u000e\u0003)J!\u0001\u001d\u0016\u0003\t1{gn\u001a\u0005\u0006e\u001e\u0003\ra]\u0001\ti\u0016DH/\u001e:fgB!Ao\u001e\u0018z\u001d\tqW/\u0003\u0002wU\u00051\u0001K]3eK\u001aL!a\u000f=\u000b\u0005YT\u0003C\u0001>~\u001b\u0005Y(B\u0001?\\\u0003\u001d!X\r\u001f;ve\u0016L!A`>\u0003%Q+\u0007\u0010^;sK\u0006#H.Y:TaJLG/\u001a\u0005\b\u0003\u00039\u0005\u0019AA\u0002\u0003\u0011\u0011\u0017m]3\u0011\t9\f)AS\u0005\u0004\u0003\u000fQ#!\u0003$v]\u000e$\u0018n\u001c81\u0001")
public class MultiblockModelEnhancer extends ConnectedModelEnhancer
{
    public final ResourceProvider net$bdew$lib$multiblock$render$MultiblockModelEnhancer$$resources;
    private Map<EnumFacing, Quad> quads;
    private volatile boolean bitmap$0;
    
    private Map quads$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.quads = (Map<EnumFacing, Quad>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new MultiblockModelEnhancer$$anonfun$quads.MultiblockModelEnhancer$$anonfun$quads$1(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.quads;
        }
    }
    
    @Override
    public List<ResourceLocation> additionalTextureLocations() {
        return (List<ResourceLocation>)super.additionalTextureLocations().$plus$plus((GenTraversableOnce)List$.MODULE$.apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new ResourceLocation[] { this.net$bdew$lib$multiblock$render$MultiblockModelEnhancer$$resources.arrow(), this.net$bdew$lib$multiblock$render$MultiblockModelEnhancer$$resources.output() })), List$.MODULE$.canBuildFrom());
    }
    
    public Map<EnumFacing, Quad> quads() {
        return (Map<EnumFacing, Quad>)(this.bitmap$0 ? this.quads : this.quads$lzycompute());
    }
    
    @Override
    public List<BakedQuad> processBlockQuads(final IBlockState state, final EnumFacing side, final long rand, final Map<ResourceLocation, TextureAtlasSprite> textures, final Function0<List<BakedQuad>> base) {
        final ObjectRef list = ObjectRef.create((Object)super.processBlockQuads(state, side, rand, textures, base));
        if (state != null && side != null) {
            final BlockRenderLayer renderLayer = MinecraftForgeClient.getRenderLayer();
            final BlockRenderLayer cutout = BlockRenderLayer.CUTOUT;
            if (renderLayer == null) {
                if (cutout != null) {
                    return (List<BakedQuad>)list.elem;
                }
            }
            else if (!renderLayer.equals(cutout)) {
                return (List<BakedQuad>)list.elem;
            }
            OutputFaceProperty$.MODULE$.get(state).foreach((Function1)new MultiblockModelEnhancer$$anonfun$processBlockQuads.MultiblockModelEnhancer$$anonfun$processBlockQuads$1(this, side, (Map)textures, list));
        }
        return (List<BakedQuad>)list.elem;
    }
    
    public MultiblockModelEnhancer(final ResourceProvider resources) {
        this.net$bdew$lib$multiblock$render$MultiblockModelEnhancer$$resources = resources;
        super(resources.edge());
    }
}
