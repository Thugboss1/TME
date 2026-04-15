// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import scala.reflect.ClassTag;
import scala.Option;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ud\u0001B\u0001\u0003\u0005-\u0011qBU5dQ\ncwnY6BG\u000e,7o\u001d\u0006\u0003\u0007\u0011\tAA]5dQ*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019\"\u0001\u0001\u0007\u0011\u00055\u0001R\"\u0001\b\u000b\u0003=\tQa]2bY\u0006L!!\u0005\b\u0003\r\u0005s\u0017PV1m\u0011!\u0019\u0002A!b\u0001\n\u0003!\u0012!\u0001<\u0016\u0003U\u0001\"AF\u000e\u000e\u0003]Q!\u0001G\r\u0002\u000b]|'\u000f\u001c3\u000b\u0005iA\u0011!C7j]\u0016\u001c'/\u00194u\u0013\tarC\u0001\u0007J\u00052|7m[!dG\u0016\u001c8\u000f\u0003\u0005\u001f\u0001\t\u0005\t\u0015!\u0003\u0016\u0003\t1\b\u0005C\u0003!\u0001\u0011\u0005\u0011%\u0001\u0004=S:LGO\u0010\u000b\u0003E\u0011\u0002\"a\t\u0001\u000e\u0003\tAQaE\u0010A\u0002UAQA\n\u0001\u0005\u0002\u001d\n1bZ3u)&dWmU1gKV\u0011\u0001f\f\u000b\u0003S\u0001#\"A\u000b\u001d\u0011\u00075YS&\u0003\u0002-\u001d\t1q\n\u001d;j_:\u0004\"AL\u0018\r\u0001\u0011)\u0001'\nb\u0001c\t\tA+\u0005\u00023kA\u0011QbM\u0005\u0003i9\u0011qAT8uQ&tw\r\u0005\u0002\u000em%\u0011qG\u0004\u0002\u0004\u0003:L\bbB\u001d&\u0003\u0003\u0005\u001dAO\u0001\u000bKZLG-\u001a8dK\u0012\n\u0004cA\u001e?[5\tAH\u0003\u0002>\u001d\u00059!/\u001a4mK\u000e$\u0018BA =\u0005!\u0019E.Y:t)\u0006<\u0007\"B!&\u0001\u0004\u0011\u0015!\u00019\u0011\u0005\rCU\"\u0001#\u000b\u0005\u00153\u0015\u0001B7bi\"T!aR\r\u0002\tU$\u0018\u000e\\\u0005\u0003\u0013\u0012\u0013\u0001B\u00117pG.\u0004vn\u001d\u0005\u0006\u0017\u0002!\t\u0001T\u0001\rO\u0016$(\t\\8dWN\u000bg-Z\u000b\u0003\u001bF#\"AT+\u0015\u0005=\u0013\u0006cA\u0007,!B\u0011a&\u0015\u0003\u0006a)\u0013\r!\r\u0005\b'*\u000b\t\u0011q\u0001U\u0003))g/\u001b3f]\u000e,GE\r\t\u0004wy\u0002\u0006\"B!K\u0001\u0004\u0011\u0005\"B,\u0001\t\u0003A\u0016AC4fi\u000e\u000b\u0007oU1gKV\u0011\u0011\f\u0018\u000b\u00055vsF\rE\u0002\u000eWm\u0003\"A\f/\u0005\u000bA2&\u0019A\u0019\t\u000b\u00053\u0006\u0019\u0001\"\t\u000b}3\u0006\u0019\u00011\u0002\tMLG-\u001a\t\u0003C\nl\u0011AR\u0005\u0003G\u001a\u0013!\"\u00128v[\u001a\u000b7-\u001b8h\u0011\u0015)g\u000b1\u0001g\u0003\r\u0019\u0017\r\u001d\t\u0004O:\\V\"\u00015\u000b\u0005%T\u0017\u0001D2ba\u0006\u0014\u0017\u000e\\5uS\u0016\u001c(BA6m\u0003\u0019\u0019w.\\7p]*\u0011Q\u000eC\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\ty\u0007N\u0001\u0006DCB\f'-\u001b7jifDq!\u001d\u0001\u0002\u0002\u0013\u0005#/\u0001\u0005iCND7i\u001c3f)\u0005\u0019\bCA\u0007u\u0013\t)hBA\u0002J]RDqa\u001e\u0001\u0002\u0002\u0013\u0005\u00030\u0001\u0004fcV\fGn\u001d\u000b\u0003sr\u0004\"!\u0004>\n\u0005mt!a\u0002\"p_2,\u0017M\u001c\u0005\b{Z\f\t\u00111\u00016\u0003\rAH%M\u0004\t\u007f\n\t\t\u0011#\u0001\u0002\u0002\u0005y!+[2i\u00052|7m[!dG\u0016\u001c8\u000fE\u0002$\u0003\u00071\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011QA\n\u0005\u0003\u0007\t9\u0001E\u0002\u000e\u0003\u0013I1!a\u0003\u000f\u0005\u0019\te.\u001f*fM\"9\u0001%a\u0001\u0005\u0002\u0005=ACAA\u0001\u0011!\t\u0019\"a\u0001\u0005\u0006\u0005U\u0011!F4fiRKG.Z*bM\u0016$S\r\u001f;f]NLwN\\\u000b\u0005\u0003/\t\t\u0003\u0006\u0003\u0002\u001a\u0005%B\u0003BA\u000e\u0003O!B!!\b\u0002$A!QbKA\u0010!\rq\u0013\u0011\u0005\u0003\u0007a\u0005E!\u0019A\u0019\t\u0013e\n\t\"!AA\u0004\u0005\u0015\u0002\u0003B\u001e?\u0003?Aa!QA\t\u0001\u0004\u0011\u0005bBA\u0016\u0003#\u0001\rAI\u0001\u0006IQD\u0017n\u001d\u0005\t\u0003_\t\u0019\u0001\"\u0002\u00022\u00051r-\u001a;CY>\u001c7nU1gK\u0012*\u0007\u0010^3og&|g.\u0006\u0003\u00024\u0005uB\u0003BA\u001b\u0003\u000b\"B!a\u000e\u0002DQ!\u0011\u0011HA !\u0011i1&a\u000f\u0011\u00079\ni\u0004\u0002\u00041\u0003[\u0011\r!\r\u0005\n'\u00065\u0012\u0011!a\u0002\u0003\u0003\u0002Ba\u000f \u0002<!1\u0011)!\fA\u0002\tCq!a\u000b\u0002.\u0001\u0007!\u0005\u0003\u0005\u0002J\u0005\rAQAA&\u0003Q9W\r^\"baN\u000bg-\u001a\u0013fqR,gn]5p]V!\u0011QJA+)\u0011\ty%a\u0018\u0015\u0011\u0005E\u0013qKA-\u00037\u0002B!D\u0016\u0002TA\u0019a&!\u0016\u0005\rA\n9E1\u00012\u0011\u0019\t\u0015q\ta\u0001\u0005\"1q,a\u0012A\u0002\u0001Dq!ZA$\u0001\u0004\ti\u0006\u0005\u0003h]\u0006M\u0003bBA\u0016\u0003\u000f\u0002\rA\t\u0005\u000b\u0003G\n\u0019!!A\u0005\u0006\u0005\u0015\u0014A\u00055bg\"\u001cu\u000eZ3%Kb$XM\\:j_:$2A]A4\u0011\u001d\tY#!\u0019A\u0002\tB!\"a\u001b\u0002\u0004\u0005\u0005IQAA7\u0003A)\u0017/^1mg\u0012*\u0007\u0010^3og&|g\u000e\u0006\u0003\u0002p\u0005MDcA=\u0002r!AQ0!\u001b\u0002\u0002\u0003\u0007Q\u0007C\u0004\u0002,\u0005%\u0004\u0019\u0001\u0012")
public final class RichBlockAccess
{
    private final IBlockAccess v;
    
    public static boolean equals$extension(final IBlockAccess $this, final Object x$1) {
        return RichBlockAccess$.MODULE$.equals$extension($this, x$1);
    }
    
    public static int hashCode$extension(final IBlockAccess $this) {
        return RichBlockAccess$.MODULE$.hashCode$extension($this);
    }
    
    public static <T> Option<T> getCapSafe$extension(final IBlockAccess $this, final BlockPos p4, final EnumFacing side, final Capability<T> cap) {
        return RichBlockAccess$.MODULE$.getCapSafe$extension($this, p4, side, cap);
    }
    
    public static <T> Option<T> getBlockSafe$extension(final IBlockAccess $this, final BlockPos p3, final ClassTag<T> evidence$2) {
        return RichBlockAccess$.MODULE$.getBlockSafe$extension($this, p3, evidence$2);
    }
    
    public static <T> Option<T> getTileSafe$extension(final IBlockAccess $this, final BlockPos p3, final ClassTag<T> evidence$1) {
        return RichBlockAccess$.MODULE$.getTileSafe$extension($this, p3, evidence$1);
    }
    
    public IBlockAccess v() {
        return this.v;
    }
    
    public <T> Option<T> getTileSafe(final BlockPos p, final ClassTag<T> evidence$1) {
        return RichBlockAccess$.MODULE$.getTileSafe$extension(this.v(), p, evidence$1);
    }
    
    public <T> Option<T> getBlockSafe(final BlockPos p, final ClassTag<T> evidence$2) {
        return RichBlockAccess$.MODULE$.getBlockSafe$extension(this.v(), p, evidence$2);
    }
    
    public <T> Option<T> getCapSafe(final BlockPos p, final EnumFacing side, final Capability<T> cap) {
        return RichBlockAccess$.MODULE$.getCapSafe$extension(this.v(), p, side, cap);
    }
    
    @Override
    public int hashCode() {
        return RichBlockAccess$.MODULE$.hashCode$extension(this.v());
    }
    
    @Override
    public boolean equals(final Object x$1) {
        return RichBlockAccess$.MODULE$.equals$extension(this.v(), x$1);
    }
    
    public RichBlockAccess(final IBlockAccess v) {
        this.v = v;
    }
}
