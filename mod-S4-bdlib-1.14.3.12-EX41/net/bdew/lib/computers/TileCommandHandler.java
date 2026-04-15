// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.Product;
import scala.runtime.Nothing$;
import scala.Predef;
import scala.Array$;
import scala.Predef$;
import scala.reflect.ClassTag$;
import scala.runtime.BoxedUnit;
import scala.Some;
import scala.runtime.BoxesRunTime;
import scala.None$;
import scala.Tuple2;
import scala.Option;
import scala.Function1;
import scala.runtime.AbstractFunction2;
import scala.Serializable;
import scala.collection.immutable.Map;
import scala.reflect.ScalaSignature;
import net.minecraft.tileentity.TileEntity;

@ScalaSignature(bytes = "\u0006\u0001\u0005eg\u0001B\u0001\u0003\u0001-\u0011!\u0003V5mK\u000e{W.\\1oI\"\u000bg\u000e\u001a7fe*\u00111\u0001B\u0001\nG>l\u0007/\u001e;feNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001QC\u0001\u0007\u001b'\t\u0001Q\u0002\u0005\u0002\u000f#5\tqBC\u0001\u0011\u0003\u0015\u00198-\u00197b\u0013\t\u0011rB\u0001\u0004B]f\u0014VM\u001a\u0005\u0006)\u0001!\t!F\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003Y\u00012a\u0006\u0001\u0019\u001b\u0005\u0011\u0001CA\r\u001b\u0019\u0001!Qa\u0007\u0001C\u0002q\u0011\u0011\u0001V\t\u0003;\u0001\u0002\"A\u0004\u0010\n\u0005}y!a\u0002(pi\"Lgn\u001a\t\u0003C\u0019j\u0011A\t\u0006\u0003G\u0011\n!\u0002^5mK\u0016tG/\u001b;z\u0015\t)\u0003\"A\u0005nS:,7M]1gi&\u0011qE\t\u0002\u000b)&dW-\u00128uSRLh\u0001B\u0015\u0001\u0001*\u0012q\u0001S1oI2,'o\u0005\u0003)\u001b-r\u0003C\u0001\b-\u0013\tisBA\u0004Qe>$Wo\u0019;\u0011\u00059y\u0013B\u0001\u0019\u0010\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!\u0011\u0004F!f\u0001\n\u0003\u0019\u0014!B1qa2LX#\u0001\u001b\u0011\t9)tGO\u0005\u0003m=\u0011\u0011BR;oGRLwN\\\u0019\u0011\u0007]A\u0004$\u0003\u0002:\u0005\tY1)\u00197m\u0007>tG/\u001a=u!\t92(\u0003\u0002=\u0005\t1!+Z:vYRD\u0001B\u0010\u0015\u0003\u0012\u0003\u0006I\u0001N\u0001\u0007CB\u0004H.\u001f\u0011\t\u0011\u0001C#Q3A\u0005\u0002\u0005\u000b\u0001\"[:ESJ,7\r^\u000b\u0002\u0005B\u0011abQ\u0005\u0003\t>\u0011qAQ8pY\u0016\fg\u000e\u0003\u0005GQ\tE\t\u0015!\u0003C\u0003%I7\u000fR5sK\u000e$\b\u0005C\u0003\u0015Q\u0011\u0005\u0001\nF\u0002J\u00172\u0003\"A\u0013\u0015\u000e\u0003\u0001AQAM$A\u0002QBQ\u0001Q$A\u0002\tCqA\u0014\u0015\u0002\u0002\u0013\u0005q*\u0001\u0003d_BLHcA%Q#\"9!'\u0014I\u0001\u0002\u0004!\u0004b\u0002!N!\u0003\u0005\rA\u0011\u0005\b'\"\n\n\u0011\"\u0001U\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012!\u0016\u0016\u0003iY[\u0013a\u0016\t\u00031vk\u0011!\u0017\u0006\u00035n\u000b\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005q{\u0011AC1o]>$\u0018\r^5p]&\u0011a,\u0017\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u00021)#\u0003%\t!Y\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00133+\u0005\u0011'F\u0001\"W\u0011\u001d!\u0007&!A\u0005B\u0015\fQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#\u00014\u0011\u0005\u001ddW\"\u00015\u000b\u0005%T\u0017\u0001\u00027b]\u001eT\u0011a[\u0001\u0005U\u00064\u0018-\u0003\u0002nQ\n11\u000b\u001e:j]\u001eDqa\u001c\u0015\u0002\u0002\u0013\u0005\u0001/\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001r!\tq!/\u0003\u0002t\u001f\t\u0019\u0011J\u001c;\t\u000fUD\u0013\u0011!C\u0001m\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HCA<{!\tq\u00010\u0003\u0002z\u001f\t\u0019\u0011I\\=\t\u000fm$\u0018\u0011!a\u0001c\u0006\u0019\u0001\u0010J\u0019\t\u000fuD\u0013\u0011!C!}\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001\u0000!\u0015\t\t!a\u0002x\u001b\t\t\u0019AC\u0002\u0002\u0006=\t!bY8mY\u0016\u001cG/[8o\u0013\u0011\tI!a\u0001\u0003\u0011%#XM]1u_JD\u0011\"!\u0004)\u0003\u0003%\t!a\u0004\u0002\u0011\r\fg.R9vC2$2AQA\t\u0011!Y\u00181BA\u0001\u0002\u00049\b\"CA\u000bQ\u0005\u0005I\u0011IA\f\u0003!A\u0017m\u001d5D_\u0012,G#A9\t\u0013\u0005m\u0001&!A\u0005B\u0005u\u0011\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\u0019D\u0011\"!\t)\u0003\u0003%\t%a\t\u0002\r\u0015\fX/\u00197t)\r\u0011\u0015Q\u0005\u0005\tw\u0006}\u0011\u0011!a\u0001o\u001eI\u0011\u0011\u0006\u0001\u0002\u0002#\u0005\u00111F\u0001\b\u0011\u0006tG\r\\3s!\rQ\u0015Q\u0006\u0004\tS\u0001\t\t\u0011#\u0001\u00020M)\u0011QFA\u0019]A9\u00111GA\u001di\tKUBAA\u001b\u0015\r\t9dD\u0001\beVtG/[7f\u0013\u0011\tY$!\u000e\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t'\u0007C\u0004\u0015\u0003[!\t!a\u0010\u0015\u0005\u0005-\u0002BCA\u000e\u0003[\t\t\u0011\"\u0012\u0002\u001e!I!'!\f\u0002\u0002\u0013\u0005\u0015Q\t\u000b\u0006\u0013\u0006\u001d\u0013\u0011\n\u0005\u0007e\u0005\r\u0003\u0019\u0001\u001b\t\r\u0001\u000b\u0019\u00051\u0001C\u0011)\ti%!\f\u0002\u0002\u0013\u0005\u0015qJ\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\t\t&!\u0018\u0011\u000b9\t\u0019&a\u0016\n\u0007\u0005UsB\u0001\u0004PaRLwN\u001c\t\u0006\u001d\u0005eCGQ\u0005\u0004\u00037z!A\u0002+va2,'\u0007C\u0005\u0002`\u0005-\u0013\u0011!a\u0001\u0013\u0006\u0019\u0001\u0010\n\u0019\t\u0015\u0005\r\u0014QFA\u0001\n\u0013\t)'A\u0006sK\u0006$'+Z:pYZ,GCAA4!\r9\u0017\u0011N\u0005\u0004\u0003WB'AB(cU\u0016\u001cG\u000fC\u0005\u0002p\u0001\u0001\r\u0011\"\u0001\u0002r\u0005A1m\\7nC:$7/\u0006\u0002\u0002tA9\u0011QOA>\u0003\u007fJUBAA<\u0015\u0011\tI(a\u0001\u0002\u0013%lW.\u001e;bE2,\u0017\u0002BA?\u0003o\u00121!T1q!\u0011\t\t)a\"\u000f\u00079\t\u0019)C\u0002\u0002\u0006>\ta\u0001\u0015:fI\u00164\u0017bA7\u0002\n*\u0019\u0011QQ\b\t\u0013\u00055\u0005\u00011A\u0005\u0002\u0005=\u0015\u0001D2p[6\fg\u000eZ:`I\u0015\fH\u0003BAI\u0003/\u00032ADAJ\u0013\r\t)j\u0004\u0002\u0005+:LG\u000fC\u0005|\u0003\u0017\u000b\t\u00111\u0001\u0002t!A\u00111\u0014\u0001!B\u0013\t\u0019(A\u0005d_6l\u0017M\u001c3tA!9\u0011q\u0014\u0001\u0005\u0002\u0005\u0005\u0016aB2p[6\fg\u000e\u001a\u000b\u0007\u0003G\u000bI+!,\u0015\t\u0005E\u0015Q\u0015\u0005\b\u0003O\u000bi\n1\u00015\u0003\u00051\u0007\u0002CAV\u0003;\u0003\r!a \u0002\t9\fW.\u001a\u0005\n\u0003_\u000bi\n%AA\u0002\t\u000ba\u0001Z5sK\u000e$\bbBAZ\u0001\u0011\u0005\u0011QW\u0001\u0004KJ\u0014HcA\u000f\u00028\"A\u00111WAY\u0001\u0004\ty\b\u0003\u0006\u0002<\u0002A)\u0019!C\u0001\u0003{\u000bAbY8n[\u0006tGMT1nKN,\"!a0\u0011\u000b9\t\t-a \n\u0007\u0005\rwBA\u0003BeJ\f\u0017\u0010\u0003\u0006\u0002H\u0002A\t\u0011)Q\u0005\u0003\u007f\u000bQbY8n[\u0006tGMT1nKN\u0004\u0003BCAf\u0001!\u0015\r\u0011\"\u0001\u0002N\u0006Y\u0011\u000e\u001a+p\u0007>lW.\u00198e+\t\ty\rE\u0004\u0002v\u0005m\u0014/a \t\u0015\u0005M\u0007\u0001#A!B\u0013\ty-\u0001\u0007jIR{7i\\7nC:$\u0007\u0005\u0003\u0005\u0002X\u0002\t\n\u0011\"\u0001b\u0003E\u0019w.\\7b]\u0012$C-\u001a4bk2$HE\r")
public class TileCommandHandler<T extends TileEntity>
{
    private Map<String, Handler> commands;
    private String[] commandNames;
    private Map<Object, String> idToCommand;
    private volatile TileCommandHandler$Handler$ Handler$module;
    private volatile byte bitmap$0;
    
    private TileCommandHandler$Handler$ Handler$lzycompute() {
        synchronized (this) {
            if (this.Handler$module == null) {
                this.Handler$module = new Serializable() {
                    public final String toString() {
                        return "Handler";
                    }
                    
                    public Handler apply(final Function1<CallContext<T>, Result> apply, final boolean isDirect) {
                        return new Handler(apply, isDirect);
                    }
                    
                    public Option<Tuple2<Function1<CallContext<T>, Result>, Object>> unapply(final Handler x$0) {
                        return (Option<Tuple2<Function1<CallContext<T>, Result>, Object>>)((x$0 == null) ? None$.MODULE$ : new Some((Object)new Tuple2((Object)x$0.apply(), (Object)BoxesRunTime.boxToBoolean(x$0.isDirect()))));
                    }
                    
                    private Object readResolve() {
                        return TileCommandHandler.this.Handler();
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.Handler$module;
        }
    }
    
    private String[] commandNames$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x1) == 0) {
                this.commandNames = (String[])this.commands().keys().toArray(ClassTag$.MODULE$.apply((Class)String.class));
                this.bitmap$0 |= 0x1;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.commandNames;
        }
    }
    
    private Map idToCommand$lzycompute() {
        synchronized (this) {
            if ((byte)(this.bitmap$0 & 0x2) == 0) {
                this.idToCommand = (Map<Object, String>)Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])Predef$.MODULE$.refArrayOps((Object[])this.commandNames()).zipWithIndex(Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).map((Function1)new TileCommandHandler$$anonfun$idToCommand.TileCommandHandler$$anonfun$idToCommand$1(this), Array$.MODULE$.canBuildFrom(ClassTag$.MODULE$.apply((Class)Tuple2.class)))).toMap(Predef$.MODULE$.$conforms());
                this.bitmap$0 |= 0x2;
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.idToCommand;
        }
    }
    
    public TileCommandHandler$Handler$ Handler() {
        return (this.Handler$module == null) ? this.Handler$lzycompute() : this.Handler$module;
    }
    
    public Map<String, Handler> commands() {
        return this.commands;
    }
    
    public void commands_$eq(final Map<String, Handler> x$1) {
        this.commands = x$1;
    }
    
    public void command(final String name, final boolean direct, final Function1<CallContext<T>, Result> f) {
        this.commands_$eq((Map<String, Handler>)this.commands().$plus(Predef.Predef$ArrowAssoc$.MODULE$.$minus$greater$extension(Predef$.MODULE$.ArrowAssoc((Object)name), (Object)new Handler(f, direct))));
    }
    
    public boolean command$default$2() {
        return false;
    }
    
    public Nothing$ err(final String err) {
        throw new ComputerException(err);
    }
    
    public String[] commandNames() {
        return ((byte)(this.bitmap$0 & 0x1) == 0) ? this.commandNames$lzycompute() : this.commandNames;
    }
    
    public Map<Object, String> idToCommand() {
        return (Map<Object, String>)(((byte)(this.bitmap$0 & 0x2) == 0) ? this.idToCommand$lzycompute() : this.idToCommand);
    }
    
    public TileCommandHandler() {
        this.commands = (Map<String, Handler>)Predef$.MODULE$.Map().empty();
    }
    
    public class Handler implements Product, Serializable
    {
        private final Function1<CallContext<T>, Result> apply;
        private final boolean isDirect;
        
        public Function1<CallContext<T>, Result> apply() {
            return this.apply;
        }
        
        public boolean isDirect() {
            return this.isDirect;
        }
        
        public Handler copy(final Function1<CallContext<T>, Result> apply, final boolean isDirect) {
            return this.net$bdew$lib$computers$TileCommandHandler$Handler$$$outer().new Handler(apply, isDirect);
        }
        
        public Function1<CallContext<T>, Result> copy$default$1() {
            return this.apply();
        }
        
        public boolean copy$default$2() {
            return this.isDirect();
        }
        
        public String productPrefix() {
            return "Handler";
        }
        
        public int productArity() {
            return 2;
        }
        
        public Object productElement(final int x$1) {
            return switch (x$1) {
                default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
                case 1 -> BoxesRunTime.boxToBoolean(this.isDirect());
                case 0 -> this.apply();
            };
        }
        
        public Iterator<Object> productIterator() {
            return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
        }
        
        public boolean canEqual(final Object x$1) {
            return x$1 instanceof Handler;
        }
        
        @Override
        public int hashCode() {
            return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.apply())), this.isDirect() ? 1231 : 1237), 2);
        }
        
        @Override
        public String toString() {
            return ScalaRunTime$.MODULE$._toString((Product)this);
        }
        
        @Override
        public boolean equals(final Object x$1) {
            if (this != x$1) {
                if (x$1 instanceof Handler && ((Handler)x$1).net$bdew$lib$computers$TileCommandHandler$Handler$$$outer() == this.net$bdew$lib$computers$TileCommandHandler$Handler$$$outer()) {
                    final Handler handler = (Handler)x$1;
                    final Function1<CallContext<T>, Result> apply = this.apply();
                    final Function1<CallContext<T>, Result> apply2 = handler.apply();
                    boolean b = false;
                    Label_0103: {
                        Label_0102: {
                            if (apply == null) {
                                if (apply2 != null) {
                                    break Label_0102;
                                }
                            }
                            else if (!apply.equals(apply2)) {
                                break Label_0102;
                            }
                            if (this.isDirect() == handler.isDirect() && handler.canEqual(this)) {
                                b = true;
                                break Label_0103;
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
        
        public /* synthetic */ TileCommandHandler net$bdew$lib$computers$TileCommandHandler$Handler$$$outer() {
            return TileCommandHandler.this;
        }
        
        public Handler(final Function1<CallContext<T>, Result> apply, final boolean isDirect) {
            this.apply = apply;
            this.isDirect = isDirect;
            if (TileCommandHandler.this == null) {
                throw null;
            }
            Product$class.$init$((Product)this);
        }
    }
}
