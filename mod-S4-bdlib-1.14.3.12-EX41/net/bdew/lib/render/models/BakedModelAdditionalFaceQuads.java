// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.models;

import net.minecraft.client.renderer.block.model.IBakedModel;
import scala.collection.GenTraversableOnce;
import scala.collection.JavaConversions$;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import scala.collection.immutable.List;
import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00054A!\u0001\u0002\u0001\u001b\ti\")Y6fI6{G-\u001a7BI\u0012LG/[8oC24\u0015mY3Rk\u0006$7O\u0003\u0002\u0004\t\u00051Qn\u001c3fYNT!!\u0002\u0004\u0002\rI,g\u000eZ3s\u0015\t9\u0001\"A\u0002mS\nT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M\u0011\u0001A\u0004\t\u0003\u001fAi\u0011AA\u0005\u0003#\t\u0011qBQ1lK\u0012lu\u000eZ3m!J|\u00070\u001f\u0005\t'\u0001\u0011\t\u0011)A\u0005)\u0005!!-Y:f!\t)\u0002%D\u0001\u0017\u0015\t9\u0002$A\u0003n_\u0012,GN\u0003\u0002\u001a5\u0005)!\r\\8dW*\u00111\u0004H\u0001\te\u0016tG-\u001a:fe*\u0011QDH\u0001\u0007G2LWM\u001c;\u000b\u0005}Q\u0011!C7j]\u0016\u001c'/\u00194u\u0013\t\tcCA\u0006J\u0005\u0006\\W\rZ'pI\u0016d\u0007\u0002C\u0012\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0013\u0002\u0007\u0005$G\r\u0005\u0003&W9\"dB\u0001\u0014*\u001b\u00059#\"\u0001\u0015\u0002\u000bM\u001c\u0017\r\\1\n\u0005):\u0013A\u0002)sK\u0012,g-\u0003\u0002-[\t\u0019Q*\u00199\u000b\u0005):\u0003CA\u00183\u001b\u0005\u0001$BA\u0019\u001f\u0003\u0011)H/\u001b7\n\u0005M\u0002$AC#ok64\u0015mY5oOB\u0019Q'\u0010!\u000f\u0005YZdBA\u001c;\u001b\u0005A$BA\u001d\r\u0003\u0019a$o\\8u}%\t\u0001&\u0003\u0002=O\u00059\u0001/Y2lC\u001e,\u0017B\u0001 @\u0005\u0011a\u0015n\u001d;\u000b\u0005q:\u0003CA\u000bB\u0013\t\u0011eCA\u0005CC.,G-U;bI\")A\t\u0001C\u0001\u000b\u00061A(\u001b8jiz\"2AR$I!\ty\u0001\u0001C\u0003\u0014\u0007\u0002\u0007A\u0003C\u0003$\u0007\u0002\u0007A\u0005C\u0003K\u0001\u0011\u00053*\u0001\u0005hKR\fV/\u00193t)\u0011a%K\u0017/\u0011\u00075\u000b\u0006)D\u0001O\u0015\t\ttJC\u0001Q\u0003\u0011Q\u0017M^1\n\u0005yr\u0005\"B*J\u0001\u0004!\u0016!B:uCR,\u0007CA+Y\u001b\u00051&BA*X\u0015\tIb$\u0003\u0002Z-\nY\u0011J\u00117pG.\u001cF/\u0019;f\u0011\u0015Y\u0016\n1\u0001/\u0003\u0011\u0019\u0018\u000eZ3\t\u000buK\u0005\u0019\u00010\u0002\tI\fg\u000e\u001a\t\u0003M}K!\u0001Y\u0014\u0003\t1{gn\u001a")
public class BakedModelAdditionalFaceQuads extends BakedModelProxy
{
    private final Map<EnumFacing, List<BakedQuad>> add;
    
    @Override
    public java.util.List<BakedQuad> func_188616_a(final IBlockState state, final EnumFacing side, final long rand) {
        return JavaConversions$.MODULE$.bufferAsJavaList(JavaConversions$.MODULE$.asScalaBuffer((java.util.List)super.func_188616_a(state, side, rand)).$plus$plus((GenTraversableOnce)this.add.apply((Object)side)));
    }
    
    public BakedModelAdditionalFaceQuads(final IBakedModel base, final Map<EnumFacing, List<BakedQuad>> add) {
        this.add = add;
        super(base);
    }
}
