// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.bdew.lib.Client$;
import scala.reflect.ClassTag$;
import scala.Array$;
import scala.collection.mutable.ListBuffer$;
import scala.Predef;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import scala.Predef$;
import scala.collection.Iterable;
import net.bdew.lib.Misc$;
import scala.collection.immutable.List$;
import net.minecraftforge.common.model.IModelState;
import scala.Function1;
import scala.collection.TraversableOnce;
import net.bdew.lib.render.primitive.TQuad;
import scala.runtime.BoxedUnit;
import net.bdew.lib.render.QuadBaker;
import net.minecraft.block.state.IBlockState;
import scala.Function4;
import scala.collection.immutable.List;
import javax.vecmath.Matrix4f;
import scala.Tuple2;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.Function2;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.collection.mutable.ListBuffer;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.minecraft.client.renderer.vertex.VertexFormat;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\t}g\u0001B\u0001\u0003\u00015\u0011qcU5na2,')Y6fI6{G-\u001a7Ck&dG-\u001a:\u000b\u0005\r!\u0011AB7pI\u0016d7O\u0003\u0002\u0006\r\u00051!/\u001a8eKJT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000f!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fM\"AQ\u0003\u0001B\u0001B\u0003%a#\u0001\u0004g_Jl\u0017\r\u001e\t\u0003/\u0001j\u0011\u0001\u0007\u0006\u00033i\taA^3si\u0016D(BA\u000e\u001d\u0003!\u0011XM\u001c3fe\u0016\u0014(BA\u000f\u001f\u0003\u0019\u0019G.[3oi*\u0011qDC\u0001\n[&tWm\u0019:bMRL!!\t\r\u0003\u0019Y+'\u000f^3y\r>\u0014X.\u0019;\t\u000b\r\u0002A\u0011\u0001\u0013\u0002\rqJg.\u001b;?)\t)s\u0005\u0005\u0002'\u00015\t!\u0001C\u0004\u0016EA\u0005\t\u0019\u0001\f\t\u000f%\u0002!\u0019!C\u0001U\u0005Ia-Y2f#V\fGm]\u000b\u0002WA!A&M\u001a:\u001b\u0005i#B\u0001\u00180\u0003%IW.\\;uC\ndWM\u0003\u00021!\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005Ij#aA'baB\u0011AgN\u0007\u0002k)\u0011aGH\u0001\u0005kRLG.\u0003\u00029k\tQQI\\;n\r\u0006\u001c\u0017N\\4\u0011\u0007ijt(D\u0001<\u0015\tat&A\u0004nkR\f'\r\\3\n\u0005yZ$A\u0003'jgR\u0014UO\u001a4feB\u0011\u0001)R\u0007\u0002\u0003*\u0011!iQ\u0001\u0006[>$W\r\u001c\u0006\u0003\tj\tQA\u00197pG.L!AR!\u0003\u0013\t\u000b7.\u001a3Rk\u0006$\u0007B\u0002%\u0001A\u0003%1&\u0001\u0006gC\u000e,\u0017+^1eg\u0002BqA\u0013\u0001A\u0002\u0013\u00051*\u0001\u0007hK:,'/\u00197Rk\u0006$7/F\u0001:\u0011\u001di\u0005\u00011A\u0005\u00029\u000b\u0001cZ3oKJ\fG.U;bIN|F%Z9\u0015\u0005=\u0013\u0006CA\bQ\u0013\t\t\u0006C\u0001\u0003V]&$\bbB*M\u0003\u0003\u0005\r!O\u0001\u0004q\u0012\n\u0004BB+\u0001A\u0003&\u0011(A\u0007hK:,'/\u00197Rk\u0006$7\u000f\t\u0005\b/\u0002\u0001\r\u0011\"\u0001Y\u0003\u001d!X\r\u001f;ve\u0016,\u0012!\u0017\t\u00035rk\u0011a\u0017\u0006\u0003/jI!!X.\u0003%Q+\u0007\u0010^;sK\u0006#H.Y:TaJLG/\u001a\u0005\b?\u0002\u0001\r\u0011\"\u0001a\u0003-!X\r\u001f;ve\u0016|F%Z9\u0015\u0005=\u000b\u0007bB*_\u0003\u0003\u0005\r!\u0017\u0005\u0007G\u0002\u0001\u000b\u0015B-\u0002\u0011Q,\u0007\u0010^;sK\u0002Bq!\u001a\u0001A\u0002\u0013\u0005a-\u0001\njg\u0006k'-[3oi>\u001b7\r\\;tS>tW#A4\u0011\u0005=A\u0017BA5\u0011\u0005\u001d\u0011un\u001c7fC:Dqa\u001b\u0001A\u0002\u0013\u0005A.\u0001\fjg\u0006k'-[3oi>\u001b7\r\\;tS>tw\fJ3r)\tyU\u000eC\u0004TU\u0006\u0005\t\u0019A4\t\r=\u0004\u0001\u0015)\u0003h\u0003MI7/Q7cS\u0016tGoT2dYV\u001c\u0018n\u001c8!\u0011\u001d\t\b\u00011A\u0005\u0002\u0019\fq![:Hk&\u001cD\rC\u0004t\u0001\u0001\u0007I\u0011\u0001;\u0002\u0017%\u001cx)^54I~#S-\u001d\u000b\u0003\u001fVDqa\u0015:\u0002\u0002\u0003\u0007q\r\u0003\u0004x\u0001\u0001\u0006KaZ\u0001\tSN<U/[\u001aeA!9\u0011\u0010\u0001a\u0001\n\u00031\u0017!E5t\u0005VLG\u000e^%o%\u0016tG-\u001a:fe\"91\u0010\u0001a\u0001\n\u0003a\u0018!F5t\u0005VLG\u000e^%o%\u0016tG-\u001a:fe~#S-\u001d\u000b\u0003\u001fvDqa\u0015>\u0002\u0002\u0003\u0007q\r\u0003\u0004\u0000\u0001\u0001\u0006KaZ\u0001\u0013SN\u0014U/\u001b7u\u0013:\u0014VM\u001c3fe\u0016\u0014\b\u0005C\u0005\u0002\u0004\u0001\u0001\r\u0011\"\u0001\u0002\u0006\u0005i\u0011\u000e^3n\u001fZ,'O]5eKN,\"!a\u0002\u0011\u0007\u0001\u000bI!C\u0002\u0002\f\u0005\u0013\u0001#\u0013;f[>3XM\u001d:jI\u0016d\u0015n\u001d;\t\u0013\u0005=\u0001\u00011A\u0005\u0002\u0005E\u0011!E5uK6|e/\u001a:sS\u0012,7o\u0018\u0013fcR\u0019q*a\u0005\t\u0013M\u000bi!!AA\u0002\u0005\u001d\u0001\u0002CA\f\u0001\u0001\u0006K!a\u0002\u0002\u001d%$X-\\(wKJ\u0014\u0018\u000eZ3tA!I\u00111\u0004\u0001A\u0002\u0013\u0005\u0011QD\u0001\u0011G\u0006lWM]1Ue\u0006t7OZ8s[N,\"!a\b\u0011\u0013=\t\t#!\n\u0002,\u0005]\u0013bAA\u0012!\tIa)\u001e8di&|gN\r\t\u0004\u0001\u0006\u001d\u0012bAA\u0015\u0003\nY\u0011JQ1lK\u0012lu\u000eZ3m!\u0011\ti#!\u0015\u000f\t\u0005=\u0012Q\n\b\u0005\u0003c\tYE\u0004\u0003\u00024\u0005%c\u0002BA\u001b\u0003\u000frA!a\u000e\u0002F9!\u0011\u0011HA\"\u001d\u0011\tY$!\u0011\u000e\u0005\u0005u\"bAA \u0019\u00051AH]8pizJ\u0011aC\u0005\u0003?)I!!\b\u0010\n\u0005ma\u0012B\u0001#\u001b\u0013\t\u00115)C\u0002\u0002P\u0005\u000bA#\u0013;f[\u000e\u000bW.\u001a:b)J\fgn\u001d4pe6\u001c\u0018\u0002BA*\u0003+\u0012Q\u0002\u0016:b]N4wN]7UsB,'bAA(\u0003B9q\"!\u0017\u0002&\u0005u\u0013bAA.!\t1A+\u001e9mKJ\u0002B!a\u0018\u0002j5\u0011\u0011\u0011\r\u0006\u0005\u0003G\n)'A\u0004wK\u000el\u0017\r\u001e5\u000b\u0005\u0005\u001d\u0014!\u00026bm\u0006D\u0018\u0002BA6\u0003C\u0012\u0001\"T1ue&DHG\u001a\u0005\n\u0003_\u0002\u0001\u0019!C\u0001\u0003c\nAcY1nKJ\fGK]1og\u001a|'/\\:`I\u0015\fHcA(\u0002t!I1+!\u001c\u0002\u0002\u0003\u0007\u0011q\u0004\u0005\t\u0003o\u0002\u0001\u0015)\u0003\u0002 \u0005\t2-Y7fe\u0006$&/\u00198tM>\u0014Xn\u001d\u0011\t\u0013\u0005m\u0004\u00011A\u0005\u0002\u0005u\u0014A\u00039s_\u000e,7o]5oOV\u0011\u0011q\u0010\t\u0006Y\u0005\u0005\u0015QQ\u0005\u0004\u0003\u0007k#\u0001\u0002'jgR\u0004B!a\"\u0002\u000e:\u0019a%!#\n\u0007\u0005-%!A\bN_\u0012,G\u000e\u0015:pG\u0016\u001c8/\u001b8h\u0013\u0011\ty)!%\u0003\u0013A\u0013xnY3tg>\u0014(bAAF\u0005!I\u0011Q\u0013\u0001A\u0002\u0013\u0005\u0011qS\u0001\u000faJ|7-Z:tS:<w\fJ3r)\ry\u0015\u0011\u0014\u0005\n'\u0006M\u0015\u0011!a\u0001\u0003\u007fB\u0001\"!(\u0001A\u0003&\u0011qP\u0001\faJ|7-Z:tS:<\u0007\u0005C\u0004\u0002\"\u0002!\t!a)\u0002\u000f\r|W\u000e]8tKR1\u0011QUAf\u0003\u001f\u0004BbDAT\u0003W\u001b\u0014\u0011XA`\u0003\u007fK1!!+\u0011\u0005%1UO\\2uS>tG\u0007\u0005\u0003\u0002.\u0006UVBAAX\u0015\u0011\t\t,a-\u0002\u000bM$\u0018\r^3\u000b\u0005\u0011s\u0012\u0002BA\\\u0003_\u00131\"\u0013\"m_\u000e\\7\u000b^1uKB\u0019q\"a/\n\u0007\u0005u\u0006C\u0001\u0003M_:<\u0007#BAa\u0003\u0013|TBAAb\u0015\r1\u0014Q\u0019\u0006\u0003\u0003\u000f\fAA[1wC&!\u00111QAb\u0011!\ti-a(A\u0002\u0005\u0015\u0016A\u000142\u0011!\t\t.a(A\u0002\u0005\u0015\u0016A\u000143\u0011)\t)\u000e\u0001EC\u0002\u0013\u0005\u0011q[\u0001\u0006E\u0006\\WM]\u000b\u0003\u00033\u0004B!a7\u0002^6\tA!C\u0002\u0002`\u0012\u0011\u0011\"U;bI\n\u000b7.\u001a:\t\u0015\u0005\r\b\u0001#A!B\u0013\tI.\u0001\u0004cC.,'\u000f\t\u0005\b\u0003O\u0004A\u0011AAu\u0003\u001d\tG\rZ)vC\u0012$R!OAv\u0003_Dq!!<\u0002f\u0002\u00071'\u0001\u0003gC\u000e,\u0007\u0002CAy\u0003K\u0004\r!a=\u0002\tE,\u0018\r\u001a\t\u0005\u0003k\fY0\u0004\u0002\u0002x*\u0019\u0011\u0011 \u0003\u0002\u0013A\u0014\u0018.\\5uSZ,\u0017\u0002BA\u007f\u0003o\u0014Q\u0001V)vC\u0012DqA!\u0001\u0001\t\u0003\u0011\u0019!\u0001\u0005bI\u0012\fV/\u00193t)\u0015I$Q\u0001B\u0004\u0011\u001d\ti/a@A\u0002MB\u0001B!\u0003\u0002\u0000\u0002\u0007!1B\u0001\u0006cV\fGm\u001d\t\u0007\u0005\u001b\u00119\"a=\u000f\t\t=!1\u0003\b\u0005\u0003w\u0011\t\"C\u0001\u0012\u0013\r\u0011)\u0002E\u0001\ba\u0006\u001c7.Y4f\u0013\u0011\t\u0019I!\u0007\u000b\u0007\tU\u0001\u0003C\u0004\u0003\u001e\u0001!\tAa\b\u0002\u0015\u0005$G-U;bI6\u000b\u0007\u000fF\u0002P\u0005CA\u0001Ba\t\u0003\u001c\u0001\u0007!QE\u0001\u0004[\u0006\u0004\bc\u0002B\u0014\u0005[\u0019\u00141\u001f\b\u0004\u001f\t%\u0012b\u0001B\u0016!\u00051\u0001K]3eK\u001aL1A\rB\u0018\u0015\r\u0011Y\u0003\u0005\u0005\b\u0005g\u0001A\u0011\u0001B\u001b\u00039\tG\rZ)vC\u0012d\u0015n\u001d;NCB$2a\u0014B\u001c\u0011!\u0011\u0019C!\rA\u0002\te\u0002c\u0002B\u0014\u0005[\u0019$1\u0002\u0005\b\u0005{\u0001A\u0011\u0001B \u00039\tG\rZ)vC\u0012<UM\\3sC2$2!\u000fB!\u0011!\t\tPa\u000fA\u0002\u0005M\bb\u0002B#\u0001\u0011\u0005!qI\u0001\u0010C\u0012$\u0017+^1eg\u001e+g.\u001a:bYR\u0019\u0011H!\u0013\t\u0011\t%!1\ta\u0001\u0005\u0017AqA!\u0014\u0001\t\u0003\u0011y%\u0001\u0007bI\u0012\u0014\u0015m[3e#V\fG\rF\u0003:\u0005#\u0012\u0019\u0006C\u0004\u0002n\n-\u0003\u0019A\u001a\t\u000f\u0005E(1\na\u0001\u007f!9!q\u000b\u0001\u0005\u0002\te\u0013!D1eI\n\u000b7.\u001a3Rk\u0006$7\u000fF\u0003:\u00057\u0012i\u0006C\u0004\u0002n\nU\u0003\u0019A\u001a\t\u0011\t%!Q\u000ba\u0001\u0005?\u0002RA!\u0004\u0003\u0018}BqAa\u0019\u0001\t\u0003\u0011)'A\bbI\u0012\u0014\u0015m[3e#V\fG-T1q)\ry%q\r\u0005\t\u0005G\u0011\t\u00071\u0001\u0003jA1!q\u0005B\u0017g}BqA!\u001c\u0001\t\u0003\u0011y'A\nbI\u0012\u0014\u0015m[3e#V\fG\rT5ti6\u000b\u0007\u000fF\u0002P\u0005cB\u0001Ba\t\u0003l\u0001\u0007!1\u000f\t\b\u0005O\u0011ic\rB0\u0011\u001d\u00119\b\u0001C\u0001\u0005s\n1#\u00193e\u0005\u0006\\W\rZ)vC\u0012<UM\\3sC2$2!\u000fB>\u0011\u001d\t\tP!\u001eA\u0002}BqAa \u0001\t\u0003\u0011\t)\u0001\u000bbI\u0012\u0014\u0015m[3e#V\fGm]$f]\u0016\u0014\u0018\r\u001c\u000b\u0004s\t\r\u0005\u0002\u0003B\u0005\u0005{\u0002\rAa\u0018\t\u000f\t\u001d\u0005\u0001\"\u0001\u0003\n\u0006Y\u0012N\u001c5fe&$8)Y7fe\u0006$&/\u00198tM>\u0014Xn\u001d$s_6$2a\u0014BF\u0011\u001d\u0011%Q\u0011a\u0001\u0003KAqAa$\u0001\t\u0003\u0011\t*\u0001\ftKR$&/\u00198tM>\u0014Xn\u001d$s_6\u001cF/\u0019;f)\ry%1\u0013\u0005\t\u0003c\u0013i\t1\u0001\u0003\u0016B!!q\u0013BR\u001b\t\u0011IJC\u0002C\u00057SAA!(\u0003 \u000611m\\7n_:T1A!)\u000b\u00039i\u0017N\\3de\u00064GOZ8sO\u0016LAA!*\u0003\u001a\nY\u0011*T8eK2\u001cF/\u0019;f\u0011\u001d\u0011I\u000b\u0001C\u0001\u0005W\u000bQ\"\u00193e!J|7-Z:tS:<GcA(\u0003.\"A!q\u0016BT\u0001\u0004\t))A\u0001q\u0011\u001d\u0011\u0019\f\u0001C\u0001\u0005k\u000bQAY;jY\u0012$\"!!\n\b\u0013\te&!!A\t\u0002\tm\u0016aF*j[BdWMQ1lK\u0012lu\u000eZ3m\u0005VLG\u000eZ3s!\r1#Q\u0018\u0004\t\u0003\t\t\t\u0011#\u0001\u0003@N\u0019!Q\u0018\b\t\u000f\r\u0012i\f\"\u0001\u0003DR\u0011!1\u0018\u0005\u000b\u0005\u000f\u0014i,%A\u0005\u0002\t%\u0017a\u0007\u0013mKN\u001c\u0018N\\5uI\u001d\u0014X-\u0019;fe\u0012\"WMZ1vYR$\u0013'\u0006\u0002\u0003L*\u001aaC!4,\u0005\t=\u0007\u0003\u0002Bi\u00057l!Aa5\u000b\t\tU'q[\u0001\nk:\u001c\u0007.Z2lK\u0012T1A!7\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0005\u0005;\u0014\u0019NA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016\u0004")
public class SimpleBakedModelBuilder
{
    private final VertexFormat format;
    private final Map<EnumFacing, ListBuffer<BakedQuad>> faceQuads;
    private ListBuffer<BakedQuad> generalQuads;
    private TextureAtlasSprite texture;
    private boolean isAmbientOcclusion;
    private boolean isGui3d;
    private boolean isBuiltInRenderer;
    private ItemOverrideList itemOverrides;
    private Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>> cameraTransforms;
    private List<Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>>> processing;
    private QuadBaker baker;
    private volatile boolean bitmap$0;
    
    public static VertexFormat $lessinit$greater$default$1() {
        return SimpleBakedModelBuilder$.MODULE$.$lessinit$greater$default$1();
    }
    
    private QuadBaker baker$lzycompute() {
        synchronized (this) {
            if (!this.bitmap$0) {
                this.baker = new QuadBaker(this.format);
                this.bitmap$0 = true;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.baker;
        }
    }
    
    public Map<EnumFacing, ListBuffer<BakedQuad>> faceQuads() {
        return this.faceQuads;
    }
    
    public ListBuffer<BakedQuad> generalQuads() {
        return this.generalQuads;
    }
    
    public void generalQuads_$eq(final ListBuffer<BakedQuad> x$1) {
        this.generalQuads = x$1;
    }
    
    public TextureAtlasSprite texture() {
        return this.texture;
    }
    
    public void texture_$eq(final TextureAtlasSprite x$1) {
        this.texture = x$1;
    }
    
    public boolean isAmbientOcclusion() {
        return this.isAmbientOcclusion;
    }
    
    public void isAmbientOcclusion_$eq(final boolean x$1) {
        this.isAmbientOcclusion = x$1;
    }
    
    public boolean isGui3d() {
        return this.isGui3d;
    }
    
    public void isGui3d_$eq(final boolean x$1) {
        this.isGui3d = x$1;
    }
    
    public boolean isBuiltInRenderer() {
        return this.isBuiltInRenderer;
    }
    
    public void isBuiltInRenderer_$eq(final boolean x$1) {
        this.isBuiltInRenderer = x$1;
    }
    
    public ItemOverrideList itemOverrides() {
        return this.itemOverrides;
    }
    
    public void itemOverrides_$eq(final ItemOverrideList x$1) {
        this.itemOverrides = x$1;
    }
    
    public Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>> cameraTransforms() {
        return this.cameraTransforms;
    }
    
    public void cameraTransforms_$eq(final Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>> x$1) {
        this.cameraTransforms = x$1;
    }
    
    public List<Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>>> processing() {
        return this.processing;
    }
    
    public void processing_$eq(final List<Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>>> x$1) {
        this.processing = x$1;
    }
    
    public Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>> compose(final Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>> f1, final Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>> f2) {
        return (Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>>)new SimpleBakedModelBuilder$$anonfun$compose.SimpleBakedModelBuilder$$anonfun$compose$1(this, (Function4)f1, (Function4)f2);
    }
    
    public QuadBaker baker() {
        return this.bitmap$0 ? this.baker : this.baker$lzycompute();
    }
    
    public ListBuffer<BakedQuad> addQuad(final EnumFacing face, final TQuad quad) {
        return (ListBuffer<BakedQuad>)((ListBuffer)this.faceQuads().apply((Object)face)).$plus$eq((Object)this.baker().bakeQuad(quad));
    }
    
    public ListBuffer<BakedQuad> addQuads(final EnumFacing face, final List<TQuad> quads) {
        return (ListBuffer<BakedQuad>)((ListBuffer)this.faceQuads().apply((Object)face)).$plus$plus$eq((TraversableOnce)this.baker().bakeList(quads));
    }
    
    public void addQuadMap(final Map<EnumFacing, TQuad> map) {
        map.withFilter((Function1)new SimpleBakedModelBuilder$$anonfun$addQuadMap.SimpleBakedModelBuilder$$anonfun$addQuadMap$1(this)).foreach((Function1)new SimpleBakedModelBuilder$$anonfun$addQuadMap.SimpleBakedModelBuilder$$anonfun$addQuadMap$2(this));
    }
    
    public void addQuadListMap(final Map<EnumFacing, List<TQuad>> map) {
        map.withFilter((Function1)new SimpleBakedModelBuilder$$anonfun$addQuadListMap.SimpleBakedModelBuilder$$anonfun$addQuadListMap$1(this)).foreach((Function1)new SimpleBakedModelBuilder$$anonfun$addQuadListMap.SimpleBakedModelBuilder$$anonfun$addQuadListMap$2(this));
    }
    
    public ListBuffer<BakedQuad> addQuadGeneral(final TQuad quad) {
        return (ListBuffer<BakedQuad>)this.generalQuads().$plus$eq((Object)this.baker().bakeQuad(quad));
    }
    
    public ListBuffer<BakedQuad> addQuadsGeneral(final List<TQuad> quads) {
        return (ListBuffer<BakedQuad>)this.generalQuads().$plus$plus$eq((TraversableOnce)this.baker().bakeList(quads));
    }
    
    public ListBuffer<BakedQuad> addBakedQuad(final EnumFacing face, final BakedQuad quad) {
        return (ListBuffer<BakedQuad>)((ListBuffer)this.faceQuads().apply((Object)face)).$plus$eq((Object)quad);
    }
    
    public ListBuffer<BakedQuad> addBakedQuads(final EnumFacing face, final List<BakedQuad> quads) {
        return (ListBuffer<BakedQuad>)((ListBuffer)this.faceQuads().apply((Object)face)).$plus$plus$eq((TraversableOnce)quads);
    }
    
    public void addBakedQuadMap(final Map<EnumFacing, BakedQuad> map) {
        map.withFilter((Function1)new SimpleBakedModelBuilder$$anonfun$addBakedQuadMap.SimpleBakedModelBuilder$$anonfun$addBakedQuadMap$1(this)).foreach((Function1)new SimpleBakedModelBuilder$$anonfun$addBakedQuadMap.SimpleBakedModelBuilder$$anonfun$addBakedQuadMap$2(this));
    }
    
    public void addBakedQuadListMap(final Map<EnumFacing, List<BakedQuad>> map) {
        map.withFilter((Function1)new SimpleBakedModelBuilder$$anonfun$addBakedQuadListMap.SimpleBakedModelBuilder$$anonfun$addBakedQuadListMap$1(this)).foreach((Function1)new SimpleBakedModelBuilder$$anonfun$addBakedQuadListMap.SimpleBakedModelBuilder$$anonfun$addBakedQuadListMap$2(this));
    }
    
    public ListBuffer<BakedQuad> addBakedQuadGeneral(final BakedQuad quad) {
        return (ListBuffer<BakedQuad>)this.generalQuads().$plus$eq((Object)quad);
    }
    
    public ListBuffer<BakedQuad> addBakedQuadsGeneral(final List<BakedQuad> quads) {
        return (ListBuffer<BakedQuad>)this.generalQuads().$plus$plus$eq((TraversableOnce)quads);
    }
    
    public void inheritCameraTransformsFrom(final IBakedModel model) {
        this.cameraTransforms_$eq((Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>>)new SimpleBakedModelBuilder$$anonfun$inheritCameraTransformsFrom.SimpleBakedModelBuilder$$anonfun$inheritCameraTransformsFrom$1(this, model));
    }
    
    public void setTransformsFromState(final IModelState state) {
        this.cameraTransforms_$eq((Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>>)new SimpleBakedModelBuilder$$anonfun$setTransformsFromState.SimpleBakedModelBuilder$$anonfun$setTransformsFromState$1(this, state));
    }
    
    public void addProcessing(final Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>> p) {
        this.processing_$eq((List<Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>>>)this.processing().$colon$plus((Object)p, List$.MODULE$.canBuildFrom()));
    }
    
    public IBakedModel build() {
        if (this.format == null) {
            throw new RuntimeException("Format not specified");
        }
        return (IBakedModel)new SimpleBakedModel((java.util.List<BakedQuad>)Misc$.MODULE$.jImmutable((scala.collection.Iterable<Object>)this.generalQuads()), (Map<EnumFacing, java.util.List<BakedQuad>>)this.faceQuads().mapValues((Function1)new SimpleBakedModelBuilder$$anonfun$build.SimpleBakedModelBuilder$$anonfun$build$1(this)), this.texture(), this.format, this.cameraTransforms(), ModelProcessing$.MODULE$.combine(this.processing()), this.itemOverrides(), this.isAmbientOcclusion(), this.isGui3d(), this.isBuiltInRenderer());
    }
    
    public SimpleBakedModelBuilder(final VertexFormat format) {
        this.format = format;
        this.faceQuads = (Map<EnumFacing, ListBuffer<BakedQuad>>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])EnumFacing.values()).map((Function1)new Serializable(this) {
            public final Tuple2<EnumFacing, ListBuffer<BakedQuad>> apply(final EnumFacing f) {
                return (Tuple2<EnumFacing, ListBuffer<BakedQuad>>)Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)f), (Object)ListBuffer$.MODULE$.empty());
            }
        }, Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
        this.generalQuads = (ListBuffer<BakedQuad>)ListBuffer$.MODULE$.empty();
        this.texture = Client$.MODULE$.missingIcon();
        this.isAmbientOcclusion = true;
        this.isGui3d = false;
        this.isBuiltInRenderer = false;
        this.itemOverrides = ItemOverrideList.field_188022_a;
        this.cameraTransforms = (Function2<IBakedModel, ItemCameraTransforms$TransformType, Tuple2<IBakedModel, Matrix4f>>)NoCameraTransforms$.MODULE$;
        this.processing = (List<Function4<IBlockState, EnumFacing, Object, java.util.List<BakedQuad>, java.util.List<BakedQuad>>>)List$.MODULE$.empty();
    }
}
