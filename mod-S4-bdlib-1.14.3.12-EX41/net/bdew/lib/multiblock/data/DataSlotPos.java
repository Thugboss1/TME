// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Predef$;
import scala.Product$class;
import net.bdew.lib.nbt.Type;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.nbt.converters.TBlockPos$;
import net.bdew.lib.data.mixins.DataSlotNBTOption$class;
import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.mixins.DataSlotNBTOption;
import net.minecraft.util.math.BlockPos;
import net.bdew.lib.data.mixins.DataSlotOption;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0005e\u0001B\u0001\u0003\u00016\u00111\u0002R1uCNcw\u000e\u001e)pg*\u00111\u0001B\u0001\u0005I\u0006$\u0018M\u0003\u0002\u0006\r\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001ab\b\u0012)!\ry1#F\u0007\u0002!)\u0011\u0011CE\u0001\u0007[&D\u0018N\\:\u000b\u0005\r1\u0011B\u0001\u000b\u0011\u00059!\u0015\r^1TY>$x\n\u001d;j_:\u0004\"AF\u000f\u000e\u0003]Q!\u0001G\r\u0002\t5\fG\u000f\u001b\u0006\u00035m\tA!\u001e;jY*\u0011ADC\u0001\n[&tWm\u0019:bMRL!AH\f\u0003\u0011\tcwnY6Q_N\u00042a\u0004\u0011\u0016\u0013\t\t\u0003CA\tECR\f7\u000b\\8u\u001d\n#v\n\u001d;j_:\u0004\"a\t\u0014\u000e\u0003\u0011R\u0011!J\u0001\u0006g\u000e\fG.Y\u0005\u0003O\u0011\u0012q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002$S%\u0011!\u0006\n\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tY\u0001\u0011)\u001a!C\u0001[\u0005!a.Y7f+\u0005q\u0003CA\u00183\u001d\t\u0019\u0003'\u0003\u00022I\u00051\u0001K]3eK\u001aL!a\r\u001b\u0003\rM#(/\u001b8h\u0015\t\tD\u0005\u0003\u00057\u0001\tE\t\u0015!\u0003/\u0003\u0015q\u0017-\\3!\u0011!A\u0004A!f\u0001\n\u0003I\u0014A\u00029be\u0016tG/F\u0001;!\tYd(D\u0001=\u0015\ti$#\u0001\u0003cCN,\u0017BA =\u0005E!\u0015\r^1TY>$8i\u001c8uC&tWM\u001d\u0005\t\u0003\u0002\u0011\t\u0012)A\u0005u\u00059\u0001/\u0019:f]R\u0004\u0003\"B\"\u0001\t\u0003!\u0015A\u0002\u001fj]&$h\bF\u0002F\u000f\"\u0003\"A\u0012\u0001\u000e\u0003\tAQ\u0001\f\"A\u00029BQ\u0001\u000f\"A\u0002iBQA\u0013\u0001\u0005B-\u000bqA\u001c2u)f\u0004X-F\u0001M\u001d\ti%+D\u0001O\u0015\ty\u0005+\u0001\u0006d_:4XM\u001d;feNT!!\u0015\u0004\u0002\u00079\u0014G/\u0003\u0002T\u001d\u0006IAK\u00117pG.\u0004vn\u001d\u0005\b+\u0002\t\t\u0011\"\u0001W\u0003\u0011\u0019w\u000e]=\u0015\u0007\u0015;\u0006\fC\u0004-)B\u0005\t\u0019\u0001\u0018\t\u000fa\"\u0006\u0013!a\u0001u!9!\fAI\u0001\n\u0003Y\u0016AD2paf$C-\u001a4bk2$H%M\u000b\u00029*\u0012a&X\u0016\u0002=B\u0011q\fZ\u0007\u0002A*\u0011\u0011MY\u0001\nk:\u001c\u0007.Z2lK\u0012T!a\u0019\u0013\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002fA\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f\u001d\u0004\u0011\u0013!C\u0001Q\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T#A5+\u0005ij\u0006bB6\u0001\u0003\u0003%\t\u0005\\\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u00035\u0004\"A\\:\u000e\u0003=T!\u0001]9\u0002\t1\fgn\u001a\u0006\u0002e\u0006!!.\u0019<b\u0013\t\u0019t\u000eC\u0004v\u0001\u0005\u0005I\u0011\u0001<\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003]\u0004\"a\t=\n\u0005e$#aA%oi\"91\u0010AA\u0001\n\u0003a\u0018A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0004{\u0006\u0005\u0001CA\u0012\u007f\u0013\tyHEA\u0002B]fD\u0001\"a\u0001{\u0003\u0003\u0005\ra^\u0001\u0004q\u0012\n\u0004\"CA\u0004\u0001\u0005\u0005I\u0011IA\u0005\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAA\u0006!\u0015\ti!a\u0005~\u001b\t\tyAC\u0002\u0002\u0012\u0011\n!bY8mY\u0016\u001cG/[8o\u0013\u0011\t)\"a\u0004\u0003\u0011%#XM]1u_JD\u0011\"!\u0007\u0001\u0003\u0003%\t!a\u0007\u0002\u0011\r\fg.R9vC2$B!!\b\u0002$A\u00191%a\b\n\u0007\u0005\u0005BEA\u0004C_>dW-\u00198\t\u0013\u0005\r\u0011qCA\u0001\u0002\u0004i\b\"CA\u0014\u0001\u0005\u0005I\u0011IA\u0015\u0003!A\u0017m\u001d5D_\u0012,G#A<\t\u0013\u00055\u0002!!A\u0005B\u0005=\u0012\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u00035D\u0011\"a\r\u0001\u0003\u0003%\t%!\u000e\u0002\r\u0015\fX/\u00197t)\u0011\ti\"a\u000e\t\u0013\u0005\r\u0011\u0011GA\u0001\u0002\u0004ix!CA\u001e\u0005\u0005\u0005\t\u0012AA\u001f\u0003-!\u0015\r^1TY>$\bk\\:\u0011\u0007\u0019\u000byD\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA!'\u0015\ty$a\u0011)!\u001d\t)%a\u0013/u\u0015k!!a\u0012\u000b\u0007\u0005%C%A\u0004sk:$\u0018.\\3\n\t\u00055\u0013q\t\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\u0014\u0004bB\"\u0002@\u0011\u0005\u0011\u0011\u000b\u000b\u0003\u0003{A!\"!\f\u0002@\u0005\u0005IQIA\u0018\u0011)\t9&a\u0010\u0002\u0002\u0013\u0005\u0015\u0011L\u0001\u0006CB\u0004H.\u001f\u000b\u0006\u000b\u0006m\u0013Q\f\u0005\u0007Y\u0005U\u0003\u0019\u0001\u0018\t\ra\n)\u00061\u0001;\u0011)\t\t'a\u0010\u0002\u0002\u0013\u0005\u00151M\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t)'!\u001d\u0011\u000b\r\n9'a\u001b\n\u0007\u0005%DE\u0001\u0004PaRLwN\u001c\t\u0006G\u00055dFO\u0005\u0004\u0003_\"#A\u0002+va2,'\u0007C\u0005\u0002t\u0005}\u0013\u0011!a\u0001\u000b\u0006\u0019\u0001\u0010\n\u0019\t\u0015\u0005]\u0014qHA\u0001\n\u0013\tI(A\u0006sK\u0006$'+Z:pYZ,GCAA>!\rq\u0017QP\u0005\u0004\u0003\u007fz'AB(cU\u0016\u001cG\u000f")
public class DataSlotPos extends DataSlotOption<BlockPos> implements DataSlotNBTOption<BlockPos>, Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotPos x$0) {
        return DataSlotPos$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotPos apply(final String name, final DataSlotContainer parent) {
        return DataSlotPos$.MODULE$.apply(name, parent);
    }
    
    public static Function1<Tuple2<String, DataSlotContainer>, DataSlotPos> tupled() {
        return (Function1<Tuple2<String, DataSlotContainer>, DataSlotPos>)DataSlotPos$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, DataSlotPos>> curried() {
        return (Function1<String, Function1<DataSlotContainer, DataSlotPos>>)DataSlotPos$.MODULE$.curried();
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotNBTOption$class.save(this, t, kind);
    }
    
    @Override
    public Option<BlockPos> loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return (Option<BlockPos>)DataSlotNBTOption$class.loadValue(this, t, kind);
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    @Override
    public TBlockPos$ nbtType() {
        return TBlockPos$.MODULE$;
    }
    
    public DataSlotPos copy(final String name, final DataSlotContainer parent) {
        return new DataSlotPos(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotPos";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotPos;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotPos) {
                final DataSlotPos dataSlotPos = (DataSlotPos)x$1;
                final String name = this.name();
                final String name2 = dataSlotPos.name();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0108;
                        }
                        final DataSlotContainer parent = this.parent();
                        final DataSlotContainer parent2 = dataSlotPos.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotPos.canEqual(this)) {
                            b = true;
                            break Label_0109;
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
    
    public DataSlotPos(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        DataSlotNBTOption$class.$init$(this);
        Product$class.$init$((Product)this);
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.WORLD() }));
    }
}
