// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.MatchError;
import org.apache.commons.lang3.tuple.Pair;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple10;
import scala.Option;
import net.minecraft.client.renderer.block.model.ItemOverrideList;
import net.minecraft.block.state.IBlockState;
import scala.Function4;
import javax.vecmath.Matrix4f;
import scala.Tuple2;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import scala.Function2;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.minecraft.client.renderer.block.model.IBakedModel;

@ScalaSignature(bytes = "\u0006\u0001\teh\u0001B\u0001\u0003\u00016\u0011\u0001cU5na2,')Y6fI6{G-\u001a7\u000b\u0005\r!\u0011AB7pI\u0016d7O\u0003\u0002\u0006\r\u00051!/\u001a8eKJT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011#\u0002\u0001\u000f-\u0011R\u0003CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u0011a\u0017M\\4\u000b\u0003M\tAA[1wC&\u0011Q\u0003\u0005\u0002\u0007\u001f\nTWm\u0019;\u0011\u0005]\u0011S\"\u0001\r\u000b\u0005eQ\u0012!B7pI\u0016d'BA\u000e\u001d\u0003\u0015\u0011Gn\\2l\u0015\tib$\u0001\u0005sK:$WM]3s\u0015\ty\u0002%\u0001\u0004dY&,g\u000e\u001e\u0006\u0003C)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005\rB\"aC%CC.,G-T8eK2\u0004\"!\n\u0015\u000e\u0003\u0019R\u0011aJ\u0001\u0006g\u000e\fG.Y\u0005\u0003S\u0019\u0012q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002&W%\u0011AF\n\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t]\u0001\u0011)\u001a!C\u0001_\u0005aq-\u001a8fe\u0006d\u0017+^1egV\t\u0001\u0007E\u00022iYj\u0011A\r\u0006\u0003gI\tA!\u001e;jY&\u0011QG\r\u0002\u0005\u0019&\u001cH\u000f\u0005\u0002\u0018o%\u0011\u0001\b\u0007\u0002\n\u0005\u0006\\W\rZ)vC\u0012D\u0001B\u000f\u0001\u0003\u0012\u0003\u0006I\u0001M\u0001\u000eO\u0016tWM]1m#V\fGm\u001d\u0011\t\u0011q\u0002!Q3A\u0005\u0002u\n\u0011BZ1dKF+\u0018\rZ:\u0016\u0003y\u0002Ba\u0010\"Fa9\u0011Q\u0005Q\u0005\u0003\u0003\u001a\na\u0001\u0015:fI\u00164\u0017BA\"E\u0005\ri\u0015\r\u001d\u0006\u0003\u0003\u001a\u0002\"A\u0012%\u000e\u0003\u001dS!a\r\u0011\n\u0005%;%AC#ok64\u0015mY5oO\"A1\n\u0001B\tB\u0003%a(\u0001\u0006gC\u000e,\u0017+^1eg\u0002B\u0001\"\u0014\u0001\u0003\u0016\u0004%\tAT\u0001\bi\u0016DH/\u001e:f+\u0005y\u0005C\u0001)S\u001b\u0005\t&BA'\u001d\u0013\t\u0019\u0016K\u0001\nUKb$XO]3Bi2\f7o\u00159sSR,\u0007\u0002C+\u0001\u0005#\u0005\u000b\u0011B(\u0002\u0011Q,\u0007\u0010^;sK\u0002B\u0001b\u0016\u0001\u0003\u0016\u0004%\t\u0001W\u0001\u0007M>\u0014X.\u0019;\u0016\u0003e\u0003\"AW/\u000e\u0003mS!\u0001\u0018\u000f\u0002\rY,'\u000f^3y\u0013\tq6L\u0001\u0007WKJ$X\r\u001f$pe6\fG\u000f\u0003\u0005a\u0001\tE\t\u0015!\u0003Z\u0003\u001d1wN]7bi\u0002B\u0001B\u0019\u0001\u0003\u0016\u0004%\taY\u0001\u000biJ\fgn\u001d4pe6\u001cX#\u00013\u0011\u000b\u0015*gcZ?\n\u0005\u00194#!\u0003$v]\u000e$\u0018n\u001c83!\tA'P\u0004\u0002jq:\u0011!n\u001e\b\u0003WZt!\u0001\\;\u000f\u00055$hB\u00018t\u001d\ty'/D\u0001q\u0015\t\tH\"\u0001\u0004=e>|GOP\u0005\u0002\u0017%\u0011\u0011EC\u0005\u0003?\u0001J!!\b\u0010\n\u0005ma\u0012BA\r\u001b\u0013\tI\b$\u0001\u000bJi\u0016l7)Y7fe\u0006$&/\u00198tM>\u0014Xn]\u0005\u0003wr\u0014Q\u0002\u0016:b]N4wN]7UsB,'BA=\u0019!\u0015)cPFA\u0001\u0013\tyhE\u0001\u0004UkBdWM\r\t\u0005\u0003\u0007\ti!\u0004\u0002\u0002\u0006)!\u0011qAA\u0005\u0003\u001d1XmY7bi\"T!!a\u0003\u0002\u000b)\fg/\u0019=\n\t\u0005=\u0011Q\u0001\u0002\t\u001b\u0006$(/\u001b=5M\"I\u00111\u0003\u0001\u0003\u0012\u0003\u0006I\u0001Z\u0001\fiJ\fgn\u001d4pe6\u001c\b\u0005\u0003\u0006\u0002\u0018\u0001\u0011)\u001a!C\u0001\u00033\t!\u0002\u001d:pG\u0016\u001c8/\u001b8h+\t\tY\u0002\u0005\u0003\u0002\u001e\u0005\u0015b\u0002BA\u0010\u0003Ci\u0011AA\u0005\u0004\u0003G\u0011\u0011aD'pI\u0016d\u0007K]8dKN\u001c\u0018N\\4\n\t\u0005\u001d\u0012\u0011\u0006\u0002\n!J|7-Z:t_JT1!a\t\u0003\u0011)\ti\u0003\u0001B\tB\u0003%\u00111D\u0001\faJ|7-Z:tS:<\u0007\u0005\u0003\u0006\u00022\u0001\u0011)\u001a!C\u0001\u0003g\t\u0001#\u001b;f[>3XM\u001d:jI\u0016d\u0015n\u001d;\u0016\u0005\u0005U\u0002cA\f\u00028%\u0019\u0011\u0011\b\r\u0003!%#X-\\(wKJ\u0014\u0018\u000eZ3MSN$\bBCA\u001f\u0001\tE\t\u0015!\u0003\u00026\u0005\t\u0012\u000e^3n\u001fZ,'O]5eK2K7\u000f\u001e\u0011\t\u0015\u0005\u0005\u0003A!f\u0001\n\u0003\t\u0019%\u0001\njg\u0006k'-[3oi>\u001b7\r\\;tS>tWCAA#!\r)\u0013qI\u0005\u0004\u0003\u00132#a\u0002\"p_2,\u0017M\u001c\u0005\u000b\u0003\u001b\u0002!\u0011#Q\u0001\n\u0005\u0015\u0013aE5t\u00036\u0014\u0017.\u001a8u\u001f\u000e\u001cG.^:j_:\u0004\u0003BCA)\u0001\tU\r\u0011\"\u0001\u0002D\u00059\u0011n]$vSN\"\u0007BCA+\u0001\tE\t\u0015!\u0003\u0002F\u0005A\u0011n]$vSN\"\u0007\u0005\u0003\u0006\u0002Z\u0001\u0011)\u001a!C\u0001\u0003\u0007\n\u0011#[:Ck&dG/\u00138SK:$WM]3s\u0011)\ti\u0006\u0001B\tB\u0003%\u0011QI\u0001\u0013SN\u0014U/\u001b7u\u0013:\u0014VM\u001c3fe\u0016\u0014\b\u0005C\u0004\u0002b\u0001!\t!a\u0019\u0002\rqJg.\u001b;?)Y\t)'a\u001a\u0002j\u0005-\u0014QNA8\u0003c\n\u0019(!\u001e\u0002x\u0005e\u0004cAA\u0010\u0001!1a&a\u0018A\u0002ABa\u0001PA0\u0001\u0004q\u0004BB'\u0002`\u0001\u0007q\n\u0003\u0004X\u0003?\u0002\r!\u0017\u0005\u0007E\u0006}\u0003\u0019\u00013\t\u0011\u0005]\u0011q\fa\u0001\u00037A\u0001\"!\r\u0002`\u0001\u0007\u0011Q\u0007\u0005\t\u0003\u0003\ny\u00061\u0001\u0002F!A\u0011\u0011KA0\u0001\u0004\t)\u0005\u0003\u0005\u0002Z\u0005}\u0003\u0019AA#\u0011\u001d\ti\b\u0001C!\u0003\u007f\nAbZ3u\u001fZ,'O]5eKN$\"!!\u000e\t\u000f\u0005\r\u0005\u0001\"\u0011\u0002\u0006\u0006Aq-\u001a;Rk\u0006$7\u000fF\u00041\u0003\u000f\u000b9*a'\t\u0011\u0005%\u0015\u0011\u0011a\u0001\u0003\u0017\u000bQa\u001d;bi\u0016\u0004B!!$\u0002\u00146\u0011\u0011q\u0012\u0006\u0005\u0003\u0013\u000b\tJ\u0003\u0002\u001cA%!\u0011QSAH\u0005-I%\t\\8dWN#\u0018\r^3\t\u000f\u0005e\u0015\u0011\u0011a\u0001\u000b\u0006!1/\u001b3f\u0011!\ti*!!A\u0002\u0005}\u0015\u0001\u0002:b]\u0012\u00042!JAQ\u0013\r\t\u0019K\n\u0002\u0005\u0019>tw\rC\u0004\u0002(\u0002!\t%!+\u0002%\u001d,G\u000fU1si&\u001cG.\u001a+fqR,(/\u001a\u000b\u0002\u001f\"9\u0011Q\u0016\u0001\u0005B\u0005=\u0016aF4fi&#X-\\\"b[\u0016\u0014\u0018\r\u0016:b]N4wN]7t)\t\t\t\fE\u0002\u0018\u0003gK1!!.\u0019\u0005QIE/Z7DC6,'/\u0019+sC:\u001chm\u001c:ng\"9\u0011\u0011\u0018\u0001\u0005B\u0005m\u0016!\u00055b]\u0012dW\rU3sgB,7\r^5wKR!\u0011QXAm!\u001d\ty,!6\u0017\u0003\u0003i!!!1\u000b\t\u0005\r\u0017QY\u0001\u0006iV\u0004H.\u001a\u0006\u0005\u0003\u000f\fI-A\u0003mC:<7G\u0003\u0003\u0002L\u00065\u0017aB2p[6|gn\u001d\u0006\u0005\u0003\u001f\f\t.\u0001\u0004ba\u0006\u001c\u0007.\u001a\u0006\u0003\u0003'\f1a\u001c:h\u0013\u0011\t9.!1\u0003\tA\u000b\u0017N\u001d\u0005\b\u00037\f9\f1\u0001h\u0003M\u0019\u0017-\\3sCR\u0013\u0018M\\:g_JlG+\u001f9f\u0011%\ty\u000eAA\u0001\n\u0003\t\t/\u0001\u0003d_BLHCFA3\u0003G\f)/a:\u0002j\u0006-\u0018Q^Ax\u0003c\f\u00190!>\t\u00119\ni\u000e%AA\u0002AB\u0001\u0002PAo!\u0003\u0005\rA\u0010\u0005\t\u001b\u0006u\u0007\u0013!a\u0001\u001f\"Aq+!8\u0011\u0002\u0003\u0007\u0011\f\u0003\u0005c\u0003;\u0004\n\u00111\u0001e\u0011)\t9\"!8\u0011\u0002\u0003\u0007\u00111\u0004\u0005\u000b\u0003c\ti\u000e%AA\u0002\u0005U\u0002BCA!\u0003;\u0004\n\u00111\u0001\u0002F!Q\u0011\u0011KAo!\u0003\u0005\r!!\u0012\t\u0015\u0005e\u0013Q\u001cI\u0001\u0002\u0004\t)\u0005C\u0005\u0002z\u0002\t\n\u0011\"\u0001\u0002|\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\nTCAA\u007fU\r\u0001\u0014q`\u0016\u0003\u0005\u0003\u0001BAa\u0001\u0003\u000e5\u0011!Q\u0001\u0006\u0005\u0005\u000f\u0011I!A\u0005v]\u000eDWmY6fI*\u0019!1\u0002\u0014\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0003\u0003\u0010\t\u0015!!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"I!1\u0003\u0001\u0012\u0002\u0013\u0005!QC\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\t\u00119BK\u0002?\u0003\u007fD\u0011Ba\u0007\u0001#\u0003%\tA!\b\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%gU\u0011!q\u0004\u0016\u0004\u001f\u0006}\b\"\u0003B\u0012\u0001E\u0005I\u0011\u0001B\u0013\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIQ*\"Aa\n+\u0007e\u000by\u0010C\u0005\u0003,\u0001\t\n\u0011\"\u0001\u0003.\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012*TC\u0001B\u0018U\r!\u0017q \u0005\n\u0005g\u0001\u0011\u0013!C\u0001\u0005k\tabY8qs\u0012\"WMZ1vYR$c'\u0006\u0002\u00038)\"\u00111DA\u0000\u0011%\u0011Y\u0004AI\u0001\n\u0003\u0011i$\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u001c\u0016\u0005\t}\"\u0006BA\u001b\u0003\u007fD\u0011Ba\u0011\u0001#\u0003%\tA!\u0012\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%qU\u0011!q\t\u0016\u0005\u0003\u000b\ny\u0010C\u0005\u0003L\u0001\t\n\u0011\"\u0001\u0003F\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012J\u0004\"\u0003B(\u0001E\u0005I\u0011\u0001B#\u0003=\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE\u0002\u0004\"\u0003B*\u0001\u0005\u0005I\u0011\tB+\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\u0011!q\u000b\t\u0004\u001f\te\u0013b\u0001B.!\t11\u000b\u001e:j]\u001eD\u0011Ba\u0018\u0001\u0003\u0003%\tA!\u0019\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0005\t\r\u0004cA\u0013\u0003f%\u0019!q\r\u0014\u0003\u0007%sG\u000fC\u0005\u0003l\u0001\t\t\u0011\"\u0001\u0003n\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003\u0002B8\u0005k\u00022!\nB9\u0013\r\u0011\u0019H\n\u0002\u0004\u0003:L\bB\u0003B<\u0005S\n\t\u00111\u0001\u0003d\u0005\u0019\u0001\u0010J\u0019\t\u0013\tm\u0004!!A\u0005B\tu\u0014a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\t}\u0004C\u0002BA\u0005\u000f\u0013y'\u0004\u0002\u0003\u0004*\u0019!Q\u0011\u0014\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0003\n\n\r%\u0001C%uKJ\fGo\u001c:\t\u0013\t5\u0005!!A\u0005\u0002\t=\u0015\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005\u0015#\u0011\u0013\u0005\u000b\u0005o\u0012Y)!AA\u0002\t=\u0004\"\u0003BK\u0001\u0005\u0005I\u0011\tBL\u0003!A\u0017m\u001d5D_\u0012,GC\u0001B2\u0011%\u0011Y\nAA\u0001\n\u0003\u0012i*\u0001\u0005u_N#(/\u001b8h)\t\u00119\u0006C\u0005\u0003\"\u0002\t\t\u0011\"\u0011\u0003$\u00061Q-];bYN$B!!\u0012\u0003&\"Q!q\u000fBP\u0003\u0003\u0005\rAa\u001c\b\u0013\t%&!!A\t\u0002\t-\u0016\u0001E*j[BdWMQ1lK\u0012lu\u000eZ3m!\u0011\tyB!,\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0005_\u001bRA!,\u00032*\u0002RCa-\u0003:Brt*\u00173\u0002\u001c\u0005U\u0012QIA#\u0003\u000b\n)'\u0004\u0002\u00036*\u0019!q\u0017\u0014\u0002\u000fI,h\u000e^5nK&!!1\u0018B[\u0005I\t%m\u001d;sC\u000e$h)\u001e8di&|g.\r\u0019\t\u0011\u0005\u0005$Q\u0016C\u0001\u0005\u007f#\"Aa+\t\u0015\tm%QVA\u0001\n\u000b\u0012i\n\u0003\u0006\u0003F\n5\u0016\u0011!CA\u0005\u000f\fQ!\u00199qYf$b#!\u001a\u0003J\n-'Q\u001aBh\u0005#\u0014\u0019N!6\u0003X\ne'1\u001c\u0005\u0007]\t\r\u0007\u0019\u0001\u0019\t\rq\u0012\u0019\r1\u0001?\u0011\u0019i%1\u0019a\u0001\u001f\"1qKa1A\u0002eCaA\u0019Bb\u0001\u0004!\u0007\u0002CA\f\u0005\u0007\u0004\r!a\u0007\t\u0011\u0005E\"1\u0019a\u0001\u0003kA\u0001\"!\u0011\u0003D\u0002\u0007\u0011Q\t\u0005\t\u0003#\u0012\u0019\r1\u0001\u0002F!A\u0011\u0011\fBb\u0001\u0004\t)\u0005\u0003\u0006\u0003`\n5\u0016\u0011!CA\u0005C\fq!\u001e8baBd\u0017\u0010\u0006\u0003\u0003d\n=\b#B\u0013\u0003f\n%\u0018b\u0001BtM\t1q\n\u001d;j_:\u0004\"#\nBvayz\u0015\fZA\u000e\u0003k\t)%!\u0012\u0002F%\u0019!Q\u001e\u0014\u0003\u000fQ+\b\u000f\\32a!Q!\u0011\u001fBo\u0003\u0003\u0005\r!!\u001a\u0002\u0007a$\u0003\u0007\u0003\u0006\u0003v\n5\u0016\u0011!C\u0005\u0005o\f1B]3bIJ+7o\u001c7wKR\ta\u0002")
public class SimpleBakedModel implements IBakedModel, Product, Serializable
{
    private final List<BakedQuad> generalQuads;
    private final Map<EnumFacing, List<BakedQuad>> faceQuads;
    private final TextureAtlasSprite texture;
    private final VertexFormat format;
    private final Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms;
    private final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing;
    private final ItemOverrideList itemOverrideList;
    private final boolean isAmbientOcclusion;
    private final boolean isGui3d;
    private final boolean isBuiltInRenderer;
    
    public static Option<Tuple10<List<BakedQuad>, Map<EnumFacing, List<BakedQuad>>, TextureAtlasSprite, VertexFormat, Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>, Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>, ItemOverrideList, Object, Object, Object>> unapply(final SimpleBakedModel x$0) {
        return SimpleBakedModel$.MODULE$.unapply(x$0);
    }
    
    public static SimpleBakedModel apply(final List<BakedQuad> generalQuads, final Map<EnumFacing, List<BakedQuad>> faceQuads, final TextureAtlasSprite texture, final VertexFormat format, final Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms, final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing, final ItemOverrideList itemOverrideList, final boolean isAmbientOcclusion, final boolean isGui3d, final boolean isBuiltInRenderer) {
        return SimpleBakedModel$.MODULE$.apply(generalQuads, faceQuads, texture, format, transforms, processing, itemOverrideList, isAmbientOcclusion, isGui3d, isBuiltInRenderer);
    }
    
    public static Function1<Tuple10<List<BakedQuad>, Map<EnumFacing, List<BakedQuad>>, TextureAtlasSprite, VertexFormat, Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>, Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>, ItemOverrideList, Object, Object, Object>, SimpleBakedModel> tupled() {
        return (Function1<Tuple10<List<BakedQuad>, Map<EnumFacing, List<BakedQuad>>, TextureAtlasSprite, VertexFormat, Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>>, Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>>, ItemOverrideList, Object, Object, Object>, SimpleBakedModel>)SimpleBakedModel$.MODULE$.tupled();
    }
    
    public static Function1 curried() {
        return SimpleBakedModel$.MODULE$.curried();
    }
    
    public List<BakedQuad> generalQuads() {
        return this.generalQuads;
    }
    
    public Map<EnumFacing, List<BakedQuad>> faceQuads() {
        return this.faceQuads;
    }
    
    public TextureAtlasSprite texture() {
        return this.texture;
    }
    
    public VertexFormat format() {
        return this.format;
    }
    
    public Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms() {
        return this.transforms;
    }
    
    public Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing() {
        return this.processing;
    }
    
    public ItemOverrideList itemOverrideList() {
        return this.itemOverrideList;
    }
    
    public boolean func_177555_b() {
        return this.isAmbientOcclusion;
    }
    
    public boolean func_177556_c() {
        return this.isGui3d;
    }
    
    public boolean func_188618_c() {
        return this.isBuiltInRenderer;
    }
    
    public ItemOverrideList func_188617_f() {
        return this.itemOverrideList();
    }
    
    public List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return (List)this.processing().apply((Object)state, (Object)side, (Object)BoxesRunTime.boxToLong(rand), (side == null) ? this.generalQuads() : this.faceQuads().apply((Object)side));
    }
    
    public TextureAtlasSprite func_177554_e() {
        return this.texture();
    }
    
    public ItemCameraTransforms func_177552_f() {
        return ItemCameraTransforms.field_178357_a;
    }
    
    public Pair<IBakedModel, Matrix4f> handlePerspective(final ItemCameraTransforms.TransformType cameraTransformType) {
        final Tuple2 tuple2 = (Tuple2)this.transforms().apply((Object)this, (Object)cameraTransformType);
        if (tuple2 != null) {
            final IBakedModel model = (IBakedModel)tuple2._1();
            final Matrix4f matrix = (Matrix4f)tuple2._2();
            final Tuple2 tuple3 = new Tuple2((Object)model, (Object)matrix);
            final IBakedModel model2 = (IBakedModel)tuple3._1();
            final Matrix4f matrix2 = (Matrix4f)tuple3._2();
            return (Pair<IBakedModel, Matrix4f>)Pair.of((Object)model2, (Object)matrix2);
        }
        throw new MatchError((Object)tuple2);
    }
    
    public SimpleBakedModel copy(final List<BakedQuad> generalQuads, final Map<EnumFacing, List<BakedQuad>> faceQuads, final TextureAtlasSprite texture, final VertexFormat format, final Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms, final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing, final ItemOverrideList itemOverrideList, final boolean isAmbientOcclusion, final boolean isGui3d, final boolean isBuiltInRenderer) {
        return new SimpleBakedModel(generalQuads, faceQuads, texture, format, transforms, processing, itemOverrideList, isAmbientOcclusion, isGui3d, isBuiltInRenderer);
    }
    
    public List<BakedQuad> copy$default$1() {
        return this.generalQuads();
    }
    
    public Map<EnumFacing, List<BakedQuad>> copy$default$2() {
        return this.faceQuads();
    }
    
    public TextureAtlasSprite copy$default$3() {
        return this.texture();
    }
    
    public VertexFormat copy$default$4() {
        return this.format();
    }
    
    public Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> copy$default$5() {
        return this.transforms();
    }
    
    public Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> copy$default$6() {
        return this.processing();
    }
    
    public ItemOverrideList copy$default$7() {
        return this.itemOverrideList();
    }
    
    public boolean copy$default$8() {
        return this.func_177555_b();
    }
    
    public boolean copy$default$9() {
        return this.func_177556_c();
    }
    
    public boolean copy$default$10() {
        return this.func_188618_c();
    }
    
    public String productPrefix() {
        return "SimpleBakedModel";
    }
    
    public int productArity() {
        return 10;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 9 -> BoxesRunTime.boxToBoolean(this.func_188618_c());
            case 8 -> BoxesRunTime.boxToBoolean(this.func_177556_c());
            case 7 -> BoxesRunTime.boxToBoolean(this.func_177555_b());
            case 6 -> this.itemOverrideList();
            case 5 -> this.processing();
            case 4 -> this.transforms();
            case 3 -> this.format();
            case 2 -> this.texture();
            case 1 -> this.faceQuads();
            case 0 -> this.generalQuads();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof SimpleBakedModel;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.generalQuads())), Statics.anyHash((Object)this.faceQuads())), Statics.anyHash((Object)this.texture())), Statics.anyHash((Object)this.format())), Statics.anyHash((Object)this.transforms())), Statics.anyHash((Object)this.processing())), Statics.anyHash((Object)this.itemOverrideList())), this.func_177555_b() ? 1231 : 1237), this.func_177556_c() ? 1231 : 1237), this.func_188618_c() ? 1231 : 1237), 10);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof SimpleBakedModel) {
                final SimpleBakedModel simpleBakedModel = (SimpleBakedModel)x$1;
                final List<BakedQuad> generalQuads = this.generalQuads();
                final List<BakedQuad> generalQuads2 = simpleBakedModel.generalQuads();
                boolean b = false;
                Label_0305: {
                    Label_0304: {
                        if (generalQuads == null) {
                            if (generalQuads2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!generalQuads.equals(generalQuads2)) {
                            break Label_0304;
                        }
                        final Map<EnumFacing, List<BakedQuad>> faceQuads = this.faceQuads();
                        final Map<EnumFacing, List<BakedQuad>> faceQuads2 = simpleBakedModel.faceQuads();
                        if (faceQuads == null) {
                            if (faceQuads2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!faceQuads.equals(faceQuads2)) {
                            break Label_0304;
                        }
                        final TextureAtlasSprite texture = this.texture();
                        final TextureAtlasSprite texture2 = simpleBakedModel.texture();
                        if (texture == null) {
                            if (texture2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!texture.equals(texture2)) {
                            break Label_0304;
                        }
                        final VertexFormat format = this.format();
                        final VertexFormat format2 = simpleBakedModel.format();
                        if (format == null) {
                            if (format2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!format.equals(format2)) {
                            break Label_0304;
                        }
                        final Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms = this.transforms();
                        final Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms2 = simpleBakedModel.transforms();
                        if (transforms == null) {
                            if (transforms2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!transforms.equals(transforms2)) {
                            break Label_0304;
                        }
                        final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing = this.processing();
                        final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing2 = simpleBakedModel.processing();
                        if (processing == null) {
                            if (processing2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!processing.equals(processing2)) {
                            break Label_0304;
                        }
                        final ItemOverrideList itemOverrideList = this.itemOverrideList();
                        final ItemOverrideList itemOverrideList2 = simpleBakedModel.itemOverrideList();
                        if (itemOverrideList == null) {
                            if (itemOverrideList2 != null) {
                                break Label_0304;
                            }
                        }
                        else if (!itemOverrideList.equals(itemOverrideList2)) {
                            break Label_0304;
                        }
                        if (this.func_177555_b() == simpleBakedModel.func_177555_b() && this.func_177556_c() == simpleBakedModel.func_177556_c() && this.func_188618_c() == simpleBakedModel.func_188618_c() && simpleBakedModel.canEqual(this)) {
                            b = true;
                            break Label_0305;
                        }
                    }
                    b = false;
                }
                if (b) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public SimpleBakedModel(final List<BakedQuad> generalQuads, final Map<EnumFacing, List<BakedQuad>> faceQuads, final TextureAtlasSprite texture, final VertexFormat format, final Function2<IBakedModel, ItemCameraTransforms.TransformType, Tuple2<IBakedModel, Matrix4f>> transforms, final Function4<IBlockState, EnumFacing, Object, List<BakedQuad>, List<BakedQuad>> processing, final ItemOverrideList itemOverrideList, final boolean isAmbientOcclusion, final boolean isGui3d, final boolean isBuiltInRenderer) {
        this.generalQuads = generalQuads;
        this.faceQuads = faceQuads;
        this.texture = texture;
        this.format = format;
        this.transforms = transforms;
        this.processing = processing;
        this.itemOverrideList = itemOverrideList;
        this.isAmbientOcclusion = isAmbientOcclusion;
        this.isGui3d = isGui3d;
        this.isBuiltInRenderer = isBuiltInRenderer;
        Product$class.$init$((Product)this);
    }
}
