// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.multiblock.tile.TileController;
import net.bdew.lib.multiblock.tile.TileModule;

@ScalaSignature(bytes = "\u0006\u0001\u00055g\u0001B\u0001\u0003\u0001.\u0011a\"T8ek2,7+\u001a7fGR|'O\u0003\u0002\u0004\t\u0005I1m\\7qkR,'o\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0016\u00071)Uf\u0005\u0003\u0001\u001bM1\u0002C\u0001\b\u0012\u001b\u0005y!\"\u0001\t\u0002\u000bM\u001c\u0017\r\\1\n\u0005Iy!AB!osJ+g\r\u0005\u0002\u000f)%\u0011Qc\u0004\u0002\b!J|G-^2u!\tqq#\u0003\u0002\u0019\u001f\ta1+\u001a:jC2L'0\u00192mK\"A!\u0004\u0001BK\u0002\u0013\u00051$\u0001\u0003lS:$W#\u0001\u000f\u0011\u0005u\u0001cB\u0001\b\u001f\u0013\tyr\"\u0001\u0004Qe\u0016$WMZ\u0005\u0003C\t\u0012aa\u0015;sS:<'BA\u0010\u0010\u0011!!\u0003A!E!\u0002\u0013a\u0012!B6j]\u0012\u0004\u0003\u0002\u0003\u0014\u0001\u0005+\u0007I\u0011A\u0014\u0002\u0007\rd7/F\u0001)!\ri\u0012fK\u0005\u0003U\t\u0012Qa\u00117bgN\u0004\"\u0001L\u0017\r\u0001\u0011)a\u0006\u0001b\u0001_\t\t1)\u0005\u00021gA\u0011a\"M\u0005\u0003e=\u0011qAT8uQ&tw\r\u0005\u00025s5\tQG\u0003\u00027o\u0005!A/\u001b7f\u0015\tAD!\u0001\u0006nk2$\u0018N\u00197pG.L!AO\u001b\u0003\u001dQKG.Z\"p]R\u0014x\u000e\u001c7fe\"AA\b\u0001B\tB\u0003%\u0001&\u0001\u0003dYN\u0004\u0003\u0002\u0003 \u0001\u0005+\u0007I\u0011A \u0002\u0011\r|W.\\1oIN,\u0012\u0001\u0011\t\u0005\u0003\n[C)D\u0001\u0003\u0013\t\u0019%A\u0001\u000bN_\u0012,H.Z\"p[6\fg\u000e\u001a%b]\u0012dWM\u001d\t\u0003Y\u0015#QA\u0012\u0001C\u0002\u001d\u0013\u0011!T\t\u0003a!\u0003\"\u0001N%\n\u0005)+$A\u0003+jY\u0016lu\u000eZ;mK\"AA\n\u0001B\tB\u0003%\u0001)A\u0005d_6l\u0017M\u001c3tA!)a\n\u0001C\u0001\u001f\u00061A(\u001b8jiz\"B\u0001U)S'B!\u0011\t\u0001#,\u0011\u0015QR\n1\u0001\u001d\u0011\u00151S\n1\u0001)\u0011\u0015qT\n1\u0001A\u0011\u0015)\u0006\u0001\"\u0001W\u0003\u001di\u0017\r^2iKN$\"a\u0016.\u0011\u00059A\u0016BA-\u0010\u0005\u001d\u0011un\u001c7fC:DQa\u0017+A\u0002\u0011\u000b!\u0001^3\t\u000fu\u0003\u0011\u0011!C\u0001=\u0006!1m\u001c9z+\ry&\r\u001a\u000b\u0005A\u00164\u0007\u000e\u0005\u0003B\u0001\u0005\u001c\u0007C\u0001\u0017c\t\u00151EL1\u0001H!\taC\rB\u0003/9\n\u0007q\u0006C\u0004\u001b9B\u0005\t\u0019\u0001\u000f\t\u000f\u0019b\u0006\u0013!a\u0001OB\u0019Q$K2\t\u000fyb\u0006\u0013!a\u0001SB!\u0011IQ2b\u0011\u001dY\u0007!%A\u0005\u00021\fabY8qs\u0012\"WMZ1vYR$\u0013'F\u0002nqf,\u0012A\u001c\u0016\u00039=\\\u0013\u0001\u001d\t\u0003cZl\u0011A\u001d\u0006\u0003gR\f\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005U|\u0011AC1o]>$\u0018\r^5p]&\u0011qO\u001d\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,G!\u0002$k\u0005\u00049E!\u0002\u0018k\u0005\u0004y\u0003bB>\u0001#\u0003%\t\u0001`\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0011ix0!\u0001\u0016\u0003yT#\u0001K8\u0005\u000b\u0019S(\u0019A$\u0005\u000b9R(\u0019A\u0018\t\u0013\u0005\u0015\u0001!%A\u0005\u0002\u0005\u001d\u0011AD2paf$C-\u001a4bk2$HeM\u000b\u0007\u0003\u0013\ti!a\u0004\u0016\u0005\u0005-!F\u0001!p\t\u00191\u00151\u0001b\u0001\u000f\u00121a&a\u0001C\u0002=B\u0011\"a\u0005\u0001\u0003\u0003%\t%!\u0006\u0002\u001bA\u0014x\u000eZ;diB\u0013XMZ5y+\t\t9\u0002\u0005\u0003\u0002\u001a\u0005\rRBAA\u000e\u0015\u0011\ti\"a\b\u0002\t1\fgn\u001a\u0006\u0003\u0003C\tAA[1wC&\u0019\u0011%a\u0007\t\u0013\u0005\u001d\u0002!!A\u0005\u0002\u0005%\u0012\u0001\u00049s_\u0012,8\r^!sSRLXCAA\u0016!\rq\u0011QF\u0005\u0004\u0003_y!aA%oi\"I\u00111\u0007\u0001\u0002\u0002\u0013\u0005\u0011QG\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\u0011\t9$!\u0010\u0011\u00079\tI$C\u0002\u0002<=\u00111!\u00118z\u0011)\ty$!\r\u0002\u0002\u0003\u0007\u00111F\u0001\u0004q\u0012\n\u0004\"CA\"\u0001\u0005\u0005I\u0011IA#\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014XCAA$!\u0019\tI%a\u0014\u000285\u0011\u00111\n\u0006\u0004\u0003\u001bz\u0011AC2pY2,7\r^5p]&!\u0011\u0011KA&\u0005!IE/\u001a:bi>\u0014\b\"CA+\u0001\u0005\u0005I\u0011AA,\u0003!\u0019\u0017M\\#rk\u0006dGcA,\u0002Z!Q\u0011qHA*\u0003\u0003\u0005\r!a\u000e\t\u0013\u0005u\u0003!!A\u0005B\u0005}\u0013\u0001\u00035bg\"\u001cu\u000eZ3\u0015\u0005\u0005-\u0002\"CA2\u0001\u0005\u0005I\u0011IA3\u0003!!xn\u0015;sS:<GCAA\f\u0011%\tI\u0007AA\u0001\n\u0003\nY'\u0001\u0004fcV\fGn\u001d\u000b\u0004/\u00065\u0004BCA \u0003O\n\t\u00111\u0001\u00028\u001dI\u0011\u0011\u000f\u0002\u0002\u0002#\u0005\u00111O\u0001\u000f\u001b>$W\u000f\\3TK2,7\r^8s!\r\t\u0015Q\u000f\u0004\t\u0003\t\t\t\u0011#\u0001\u0002xM!\u0011QO\u0007\u0017\u0011\u001dq\u0015Q\u000fC\u0001\u0003w\"\"!a\u001d\t\u0015\u0005\r\u0014QOA\u0001\n\u000b\n)\u0007\u0003\u0006\u0002\u0002\u0006U\u0014\u0011!CA\u0003\u0007\u000bQ!\u00199qYf,b!!\"\u0002\f\u0006=E\u0003CAD\u0003#\u000b\u0019*a&\u0011\r\u0005\u0003\u0011\u0011RAG!\ra\u00131\u0012\u0003\u0007\r\u0006}$\u0019A$\u0011\u00071\ny\t\u0002\u0004/\u0003\u007f\u0012\ra\f\u0005\u00075\u0005}\u0004\u0019\u0001\u000f\t\u000f\u0019\ny\b1\u0001\u0002\u0016B!Q$KAG\u0011\u001dq\u0014q\u0010a\u0001\u00033\u0003b!\u0011\"\u0002\u000e\u0006%\u0005BCAO\u0003k\n\t\u0011\"!\u0002 \u00069QO\\1qa2LXCBAQ\u0003s\u000b\u0019\f\u0006\u0003\u0002$\u0006m\u0006#\u0002\b\u0002&\u0006%\u0016bAAT\u001f\t1q\n\u001d;j_:\u0004\u0002BDAV9\u0005=\u0016QW\u0005\u0004\u0003[{!A\u0002+va2,7\u0007\u0005\u0003\u001eS\u0005E\u0006c\u0001\u0017\u00024\u00121a&a'C\u0002=\u0002b!\u0011\"\u00022\u0006]\u0006c\u0001\u0017\u0002:\u00121a)a'C\u0002\u001dC!\"!0\u0002\u001c\u0006\u0005\t\u0019AA`\u0003\rAH\u0005\r\t\u0007\u0003\u0002\t9,!-\t\u0015\u0005\r\u0017QOA\u0001\n\u0013\t)-A\u0006sK\u0006$'+Z:pYZ,GCAAd!\u0011\tI\"!3\n\t\u0005-\u00171\u0004\u0002\u0007\u001f\nTWm\u0019;")
public class ModuleSelector<M extends TileModule, C extends TileController> implements Product, Serializable
{
    private final String kind;
    private final Class<C> cls;
    private final ModuleCommandHandler<C, M> commands;
    
    public static <M extends TileModule, C extends TileController> Option<Tuple3<String, Class<C>, ModuleCommandHandler<C, M>>> unapply(final ModuleSelector<M, C> x$0) {
        return ModuleSelector$.MODULE$.unapply(x$0);
    }
    
    public static <M extends TileModule, C extends TileController> ModuleSelector<M, C> apply(final String kind, final Class<C> cls, final ModuleCommandHandler<C, M> commands) {
        return ModuleSelector$.MODULE$.apply(kind, cls, commands);
    }
    
    public String kind() {
        return this.kind;
    }
    
    public Class<C> cls() {
        return this.cls;
    }
    
    public ModuleCommandHandler<C, M> commands() {
        return this.commands;
    }
    
    public boolean matches(final M te) {
        return te.getCore().exists((Function1)new ModuleSelector$$anonfun$matches.ModuleSelector$$anonfun$matches$1(this));
    }
    
    public <M extends TileModule, C extends TileController> ModuleSelector<M, C> copy(final String kind, final Class<C> cls, final ModuleCommandHandler<C, M> commands) {
        return new ModuleSelector<M, C>(kind, cls, commands);
    }
    
    public <M extends TileModule, C extends TileController> String copy$default$1() {
        return this.kind();
    }
    
    public <M extends TileModule, C extends TileController> Class<C> copy$default$2() {
        return this.cls();
    }
    
    public <M extends TileModule, C extends TileController> ModuleCommandHandler<C, M> copy$default$3() {
        return this.commands();
    }
    
    public String productPrefix() {
        return "ModuleSelector";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> this.commands();
            case 1 -> this.cls();
            case 0 -> this.kind();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof ModuleSelector;
    }
    
    @Override
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof ModuleSelector) {
                final ModuleSelector moduleSelector = (ModuleSelector)x$1;
                final String kind = this.kind();
                final String kind2 = moduleSelector.kind();
                boolean b = false;
                Label_0141: {
                    Label_0140: {
                        if (kind == null) {
                            if (kind2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!kind.equals(kind2)) {
                            break Label_0140;
                        }
                        final Class<C> cls = this.cls();
                        final Class cls2 = moduleSelector.cls();
                        if (cls == null) {
                            if (cls2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!cls.equals(cls2)) {
                            break Label_0140;
                        }
                        final ModuleCommandHandler<C, M> commands = this.commands();
                        final ModuleCommandHandler commands2 = moduleSelector.commands();
                        if (commands == null) {
                            if (commands2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!commands.equals(commands2)) {
                            break Label_0140;
                        }
                        if (moduleSelector.canEqual(this)) {
                            b = true;
                            break Label_0141;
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
    
    public ModuleSelector(final String kind, final Class<C> cls, final ModuleCommandHandler<C, M> commands) {
        this.kind = kind;
        this.cls = cls;
        this.commands = commands;
        Product$class.$init$((Product)this);
    }
}
