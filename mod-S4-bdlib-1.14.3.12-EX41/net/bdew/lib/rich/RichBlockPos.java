// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rich;

import net.minecraft.util.EnumFacing;
import scala.collection.immutable.Map;
import scala.collection.immutable.IndexedSeq;
import net.minecraft.util.math.BlockPos;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u00055c\u0001B\u0001\u0003\u0005-\u0011ABU5dQ\ncwnY6Q_NT!a\u0001\u0003\u0002\tIL7\r\u001b\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u0011\u001b\u0005q!\"A\b\u0002\u000bM\u001c\u0017\r\\1\n\u0005Eq!AB!osZ\u000bG\u000e\u0003\u0005\u0014\u0001\t\u0015\r\u0011\"\u0001\u0015\u0003\u00051X#A\u000b\u0011\u0005YiR\"A\f\u000b\u0005aI\u0012\u0001B7bi\"T!AG\u000e\u0002\tU$\u0018\u000e\u001c\u0006\u00039!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005y9\"\u0001\u0003\"m_\u000e\\\u0007k\\:\t\u0011\u0001\u0002!\u0011!Q\u0001\nU\t!A\u001e\u0011\t\u000b\t\u0002A\u0011A\u0012\u0002\rqJg.\u001b;?)\t!c\u0005\u0005\u0002&\u00015\t!\u0001C\u0003\u0014C\u0001\u0007Q\u0003C\u0003)\u0001\u0011\u0005\u0011&\u0001\u0006oK&<\u0007NY8veN,\u0012A\u000b\t\u0005WA\u0012T#D\u0001-\u0015\tic&A\u0005j[6,H/\u00192mK*\u0011qFD\u0001\u000bG>dG.Z2uS>t\u0017BA\u0019-\u0005\ri\u0015\r\u001d\t\u0003gQj\u0011!G\u0005\u0003ke\u0011!\"\u00128v[\u001a\u000b7-\u001b8h\u0011\u00159\u0004\u0001\"\u00019\u0003\t!x\u000e\u0006\u0002:yA\u00191FO\u000b\n\u0005mb#AC%oI\u0016DX\rZ*fc\")QH\u000ea\u0001+\u0005!A\u000f[1u\u0011\u0015y\u0004\u0001\"\u0001A\u0003\u0015)h\u000e^5m)\tI\u0014\tC\u0003>}\u0001\u0007Q\u0003C\u0003D\u0001\u0011\u0005A)\u0001\u0003d_BLH\u0003B\u000bF\u00152CqA\u0012\"\u0011\u0002\u0003\u0007q)A\u0001y!\ti\u0001*\u0003\u0002J\u001d\t\u0019\u0011J\u001c;\t\u000f-\u0013\u0005\u0013!a\u0001\u000f\u0006\t\u0011\u0010C\u0004N\u0005B\u0005\t\u0019A$\u0002\u0003iDqa\u0014\u0001\u0012\u0002\u0013\u0005\u0001+\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003ES#a\u0012*,\u0003M\u0003\"\u0001V-\u000e\u0003US!AV,\u0002\u0013Ut7\r[3dW\u0016$'B\u0001-\u000f\u0003)\tgN\\8uCRLwN\\\u0005\u00035V\u0013\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001da\u0006!%A\u0005\u0002A\u000babY8qs\u0012\"WMZ1vYR$#\u0007C\u0004_\u0001E\u0005I\u0011\u0001)\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%g!9\u0001\rAA\u0001\n\u0003\n\u0017\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0003\u001dCqa\u0019\u0001\u0002\u0002\u0013\u0005C-\u0001\u0004fcV\fGn\u001d\u000b\u0003K\"\u0004\"!\u00044\n\u0005\u001dt!a\u0002\"p_2,\u0017M\u001c\u0005\bS\n\f\t\u00111\u0001k\u0003\rAH%\r\t\u0003\u001b-L!\u0001\u001c\b\u0003\u0007\u0005s\u0017pB\u0004o\u0005\u0005\u0005\t\u0012A8\u0002\u0019IK7\r\u001b\"m_\u000e\\\u0007k\\:\u0011\u0005\u0015\u0002haB\u0001\u0003\u0003\u0003E\t!]\n\u0003aJ\u0004\"!D:\n\u0005Qt!AB!osJ+g\rC\u0003#a\u0012\u0005a\u000fF\u0001p\u0011\u0015A\b\u000f\"\u0002z\u0003QqW-[4iE>,(o\u001d\u0013fqR,gn]5p]R\u0011!F\u001f\u0005\u0006w^\u0004\r\u0001J\u0001\u0006IQD\u0017n\u001d\u0005\u0006{B$)A`\u0001\ri>$S\r\u001f;f]NLwN\u001c\u000b\u0004\u007f\u0006\rAcA\u001d\u0002\u0002!)Q\b a\u0001+!)1\u0010 a\u0001I!9\u0011q\u00019\u0005\u0006\u0005%\u0011aD;oi&dG%\u001a=uK:\u001c\u0018n\u001c8\u0015\t\u0005-\u0011q\u0002\u000b\u0004s\u00055\u0001BB\u001f\u0002\u0006\u0001\u0007Q\u0003\u0003\u0004|\u0003\u000b\u0001\r\u0001\n\u0005\b\u0003'\u0001HQAA\u000b\u00039\u0019w\u000e]=%Kb$XM\\:j_:$B!a\u0006\u0002 Q9Q#!\u0007\u0002\u001c\u0005u\u0001\u0002\u0003$\u0002\u0012A\u0005\t\u0019A$\t\u0011-\u000b\t\u0002%AA\u0002\u001dC\u0001\"TA\t!\u0003\u0005\ra\u0012\u0005\u0007w\u0006E\u0001\u0019\u0001\u0013\t\u0013\u0005\r\u0002/%A\u0005\u0006\u0005\u0015\u0012\u0001G2paf$C-\u001a4bk2$H%\r\u0013fqR,gn]5p]R\u0019\u0011+a\n\t\rm\f\t\u00031\u0001%\u0011%\tY\u0003]I\u0001\n\u000b\ti#\u0001\rd_BLH\u0005Z3gCVdG\u000f\n\u001a%Kb$XM\\:j_:$2!UA\u0018\u0011\u0019Y\u0018\u0011\u0006a\u0001I!I\u00111\u00079\u0012\u0002\u0013\u0015\u0011QG\u0001\u0019G>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00134I\u0015DH/\u001a8tS>tGcA)\u00028!110!\rA\u0002\u0011B\u0011\"a\u000fq\u0003\u0003%)!!\u0010\u0002%!\f7\u000f[\"pI\u0016$S\r\u001f;f]NLwN\u001c\u000b\u0004C\u0006}\u0002BB>\u0002:\u0001\u0007A\u0005C\u0005\u0002DA\f\t\u0011\"\u0002\u0002F\u0005\u0001R-];bYN$S\r\u001f;f]NLwN\u001c\u000b\u0005\u0003\u000f\nY\u0005F\u0002f\u0003\u0013B\u0001\"[A!\u0003\u0003\u0005\rA\u001b\u0005\u0007w\u0006\u0005\u0003\u0019\u0001\u0013")
public final class RichBlockPos
{
    private final BlockPos v;
    
    public static boolean equals$extension(final BlockPos $this, final Object x$1) {
        return RichBlockPos$.MODULE$.equals$extension($this, x$1);
    }
    
    public static int hashCode$extension(final BlockPos $this) {
        return RichBlockPos$.MODULE$.hashCode$extension($this);
    }
    
    public static int copy$default$3$extension(final BlockPos $this) {
        return RichBlockPos$.MODULE$.copy$default$3$extension($this);
    }
    
    public static int copy$default$2$extension(final BlockPos $this) {
        return RichBlockPos$.MODULE$.copy$default$2$extension($this);
    }
    
    public static int copy$default$1$extension(final BlockPos $this) {
        return RichBlockPos$.MODULE$.copy$default$1$extension($this);
    }
    
    public static BlockPos copy$extension(final BlockPos $this, final int x, final int y, final int z) {
        return RichBlockPos$.MODULE$.copy$extension($this, x, y, z);
    }
    
    public static IndexedSeq<BlockPos> until$extension(final BlockPos $this, final BlockPos that) {
        return RichBlockPos$.MODULE$.until$extension($this, that);
    }
    
    public static IndexedSeq<BlockPos> to$extension(final BlockPos $this, final BlockPos that) {
        return RichBlockPos$.MODULE$.to$extension($this, that);
    }
    
    public static Map<EnumFacing, BlockPos> neighbours$extension(final BlockPos $this) {
        return RichBlockPos$.MODULE$.neighbours$extension($this);
    }
    
    public BlockPos v() {
        return this.v;
    }
    
    public Map<EnumFacing, BlockPos> neighbours() {
        return RichBlockPos$.MODULE$.neighbours$extension(this.v());
    }
    
    public IndexedSeq<BlockPos> to(final BlockPos that) {
        return RichBlockPos$.MODULE$.to$extension(this.v(), that);
    }
    
    public IndexedSeq<BlockPos> until(final BlockPos that) {
        return RichBlockPos$.MODULE$.until$extension(this.v(), that);
    }
    
    public BlockPos copy(final int x, final int y, final int z) {
        return RichBlockPos$.MODULE$.copy$extension(this.v(), x, y, z);
    }
    
    public int copy$default$1() {
        return RichBlockPos$.MODULE$.copy$default$1$extension(this.v());
    }
    
    public int copy$default$2() {
        return RichBlockPos$.MODULE$.copy$default$2$extension(this.v());
    }
    
    public int copy$default$3() {
        return RichBlockPos$.MODULE$.copy$default$3$extension(this.v());
    }
    
    @Override
    public int hashCode() {
        return RichBlockPos$.MODULE$.hashCode$extension(this.v());
    }
    
    @Override
    public boolean equals(final Object x$1) {
        return RichBlockPos$.MODULE$.equals$extension(this.v(), x$1);
    }
    
    public RichBlockPos(final BlockPos v) {
        this.v = v;
    }
}
