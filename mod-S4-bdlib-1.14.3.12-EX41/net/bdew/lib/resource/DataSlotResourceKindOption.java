// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.collection.Seq;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Predef$;
import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.data.mixins.DataSlotOption;

@ScalaSignature(bytes = "\u0006\u0001\u0005Ue\u0001B\u0001\u0003\u0001.\u0011!\u0004R1uCNcw\u000e\u001e*fg>,(oY3LS:$w\n\u001d;j_:T!a\u0001\u0003\u0002\u0011I,7o\\;sG\u0016T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011\u0003\u0002\u0001\r1y\u00012!\u0004\n\u0015\u001b\u0005q!BA\b\u0011\u0003\u0019i\u0017\u000e_5og*\u0011\u0011\u0003B\u0001\u0005I\u0006$\u0018-\u0003\u0002\u0014\u001d\tqA)\u0019;b'2|Go\u00149uS>t\u0007CA\u000b\u0017\u001b\u0005\u0011\u0011BA\f\u0003\u00051\u0011Vm]8ve\u000e,7*\u001b8e!\tIB$D\u0001\u001b\u0015\u0005Y\u0012!B:dC2\f\u0017BA\u000f\u001b\u0005\u001d\u0001&o\u001c3vGR\u0004\"!G\u0010\n\u0005\u0001R\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u0012\u0001\u0005+\u0007I\u0011A\u0012\u0002\t9\fW.Z\u000b\u0002IA\u0011Q\u0005\u000b\b\u00033\u0019J!a\n\u000e\u0002\rA\u0013X\rZ3g\u0013\tI#F\u0001\u0004TiJLgn\u001a\u0006\u0003OiA\u0001\u0002\f\u0001\u0003\u0012\u0003\u0006I\u0001J\u0001\u0006]\u0006lW\r\t\u0005\t]\u0001\u0011)\u001a!C\u0001_\u00051\u0001/\u0019:f]R,\u0012\u0001\r\t\u0003cQj\u0011A\r\u0006\u0003gA\tAAY1tK&\u0011QG\r\u0002\u0012\t\u0006$\u0018m\u00157pi\u000e{g\u000e^1j]\u0016\u0014\b\u0002C\u001c\u0001\u0005#\u0005\u000b\u0011\u0002\u0019\u0002\u000fA\f'/\u001a8uA!)\u0011\b\u0001C\u0001u\u00051A(\u001b8jiz\"2a\u000f\u001f>!\t)\u0002\u0001C\u0003#q\u0001\u0007A\u0005C\u0003/q\u0001\u0007\u0001\u0007C\u0003@\u0001\u0011\u0005\u0003)\u0001\u0003tCZ,GcA!E\u001dB\u0011\u0011DQ\u0005\u0003\u0007j\u0011A!\u00168ji\")QI\u0010a\u0001\r\u0006\tA\u000f\u0005\u0002H\u00196\t\u0001J\u0003\u0002J\u0015\u0006\u0019aN\u0019;\u000b\u0005-C\u0011!C7j]\u0016\u001c'/\u00194u\u0013\ti\u0005J\u0001\bO\u0005R#\u0016mZ\"p[B|WO\u001c3\t\u000b=s\u0004\u0019\u0001)\u0002\t-Lg\u000e\u001a\t\u0003#Rs!!\r*\n\u0005M\u0013\u0014AC+qI\u0006$XmS5oI&\u0011QK\u0016\u0002\u0006-\u0006dW/Z\u0005\u0003/j\u00111\"\u00128v[\u0016\u0014\u0018\r^5p]\")\u0011\f\u0001C!5\u0006IAn\\1e-\u0006dW/\u001a\u000b\u00047z{\u0006cA\r])%\u0011QL\u0007\u0002\u0007\u001fB$\u0018n\u001c8\t\u000b\u0015C\u0006\u0019\u0001$\t\u000b=C\u0006\u0019\u0001)\t\u000f\u0005\u0004\u0011\u0011!C\u0001E\u0006!1m\u001c9z)\rY4\r\u001a\u0005\bE\u0001\u0004\n\u00111\u0001%\u0011\u001dq\u0003\r%AA\u0002ABqA\u001a\u0001\u0012\u0002\u0013\u0005q-\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003!T#\u0001J5,\u0003)\u0004\"a\u001b9\u000e\u00031T!!\u001c8\u0002\u0013Ut7\r[3dW\u0016$'BA8\u001b\u0003)\tgN\\8uCRLwN\\\u0005\u0003c2\u0014\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001d\u0019\b!%A\u0005\u0002Q\fabY8qs\u0012\"WMZ1vYR$#'F\u0001vU\t\u0001\u0014\u000eC\u0004x\u0001\u0005\u0005I\u0011\t=\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\u0005I\bC\u0001>\u0000\u001b\u0005Y(B\u0001?~\u0003\u0011a\u0017M\\4\u000b\u0003y\fAA[1wC&\u0011\u0011f\u001f\u0005\n\u0003\u0007\u0001\u0011\u0011!C\u0001\u0003\u000b\tA\u0002\u001d:pIV\u001cG/\u0011:jif,\"!a\u0002\u0011\u0007e\tI!C\u0002\u0002\fi\u00111!\u00138u\u0011%\ty\u0001AA\u0001\n\u0003\t\t\"\u0001\bqe>$Wo\u0019;FY\u0016lWM\u001c;\u0015\t\u0005M\u0011\u0011\u0004\t\u00043\u0005U\u0011bAA\f5\t\u0019\u0011I\\=\t\u0015\u0005m\u0011QBA\u0001\u0002\u0004\t9!A\u0002yIEB\u0011\"a\b\u0001\u0003\u0003%\t%!\t\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\"!a\t\u0011\r\u0005\u0015\u00121FA\n\u001b\t\t9CC\u0002\u0002*i\t!bY8mY\u0016\u001cG/[8o\u0013\u0011\ti#a\n\u0003\u0011%#XM]1u_JD\u0011\"!\r\u0001\u0003\u0003%\t!a\r\u0002\u0011\r\fg.R9vC2$B!!\u000e\u0002<A\u0019\u0011$a\u000e\n\u0007\u0005e\"DA\u0004C_>dW-\u00198\t\u0015\u0005m\u0011qFA\u0001\u0002\u0004\t\u0019\u0002C\u0005\u0002@\u0001\t\t\u0011\"\u0011\u0002B\u0005A\u0001.Y:i\u0007>$W\r\u0006\u0002\u0002\b!I\u0011Q\t\u0001\u0002\u0002\u0013\u0005\u0013qI\u0001\ti>\u001cFO]5oOR\t\u0011\u0010C\u0005\u0002L\u0001\t\t\u0011\"\u0011\u0002N\u00051Q-];bYN$B!!\u000e\u0002P!Q\u00111DA%\u0003\u0003\u0005\r!a\u0005\b\u0013\u0005M#!!A\t\u0002\u0005U\u0013A\u0007#bi\u0006\u001cFn\u001c;SKN|WO]2f\u0017&tGm\u00149uS>t\u0007cA\u000b\u0002X\u0019A\u0011AAA\u0001\u0012\u0003\tIfE\u0003\u0002X\u0005mc\u0004E\u0004\u0002^\u0005\rD\u0005M\u001e\u000e\u0005\u0005}#bAA15\u00059!/\u001e8uS6,\u0017\u0002BA3\u0003?\u0012\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c83\u0011\u001dI\u0014q\u000bC\u0001\u0003S\"\"!!\u0016\t\u0015\u0005\u0015\u0013qKA\u0001\n\u000b\n9\u0005\u0003\u0006\u0002p\u0005]\u0013\u0011!CA\u0003c\nQ!\u00199qYf$RaOA:\u0003kBaAIA7\u0001\u0004!\u0003B\u0002\u0018\u0002n\u0001\u0007\u0001\u0007\u0003\u0006\u0002z\u0005]\u0013\u0011!CA\u0003w\nq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002~\u0005\u0015\u0005\u0003B\r]\u0003\u007f\u0002R!GAAIAJ1!a!\u001b\u0005\u0019!V\u000f\u001d7fe!I\u0011qQA<\u0003\u0003\u0005\raO\u0001\u0004q\u0012\u0002\u0004BCAF\u0003/\n\t\u0011\"\u0003\u0002\u000e\u0006Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ty\tE\u0002{\u0003#K1!a%|\u0005\u0019y%M[3di\u0002")
public class DataSlotResourceKindOption extends DataSlotOption<ResourceKind> implements Product, Serializable
{
    private final String name;
    private final DataSlotContainer parent;
    
    public static Option<Tuple2<String, DataSlotContainer>> unapply(final DataSlotResourceKindOption x$0) {
        return DataSlotResourceKindOption$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotResourceKindOption apply(final String name, final DataSlotContainer parent) {
        return DataSlotResourceKindOption$.MODULE$.apply(name, parent);
    }
    
    public static Function1<Tuple2<String, DataSlotContainer>, DataSlotResourceKindOption> tupled() {
        return (Function1<Tuple2<String, DataSlotContainer>, DataSlotResourceKindOption>)DataSlotResourceKindOption$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<DataSlotContainer, DataSlotResourceKindOption>> curried() {
        return (Function1<String, Function1<DataSlotContainer, DataSlotResourceKindOption>>)DataSlotResourceKindOption$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        ((Option)this.value()).foreach((Function1)new DataSlotResourceKindOption$$anonfun$save.DataSlotResourceKindOption$$anonfun$save$1(this, t));
    }
    
    public Option<ResourceKind> loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        Object module$;
        if (t.func_74764_b(this.name())) {
            final NBTTagCompound tag = t.func_74775_l(this.name());
            module$ = (tag.func_74764_b("kind") ? ResourceManager$.MODULE$.resourceHelpers().get((Object)tag.func_74779_i("kind")).flatMap((Function1)new DataSlotResourceKindOption$$anonfun$loadValue.DataSlotResourceKindOption$$anonfun$loadValue$1(this, tag)) : None$.MODULE$);
        }
        else {
            module$ = None$.MODULE$;
        }
        return (Option<ResourceKind>)module$;
    }
    
    public DataSlotResourceKindOption copy(final String name, final DataSlotContainer parent) {
        return new DataSlotResourceKindOption(name, parent);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainer copy$default$2() {
        return this.parent();
    }
    
    public String productPrefix() {
        return "DataSlotResourceKindOption";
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
        return x$1 instanceof DataSlotResourceKindOption;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotResourceKindOption) {
                final DataSlotResourceKindOption dataSlotResourceKindOption = (DataSlotResourceKindOption)x$1;
                final String name = this.name();
                final String name2 = dataSlotResourceKindOption.name();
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
                        final DataSlotContainer parent2 = dataSlotResourceKindOption.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0108;
                        }
                        if (dataSlotResourceKindOption.canEqual(this)) {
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
    
    public DataSlotResourceKindOption(final String name, final DataSlotContainer parent) {
        this.name = name;
        this.parent = parent;
        Product$class.$init$((Product)this);
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI() }));
    }
}
