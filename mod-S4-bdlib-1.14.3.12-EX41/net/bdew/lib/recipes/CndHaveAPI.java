// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ma\u0001B\u0001\u0003\u0001.\u0011!b\u00118e\u0011\u00064X-\u0011)J\u0015\t\u0019A!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\u0011\u0001A\u0002\u0005\f\u0011\u00055qQ\"\u0001\u0002\n\u0005=\u0011!!C\"p]\u0012LG/[8o!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u001d\u0001&o\u001c3vGR\u0004\"!E\f\n\u0005a\u0011\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u000e\u0001\u0005+\u0007I\u0011A\u000e\u0002\u0007\u0005\u0004\u0018.F\u0001\u001d!\ti\u0002E\u0004\u0002\u0012=%\u0011qDE\u0001\u0007!J,G-\u001a4\n\u0005\u0005\u0012#AB*ue&twM\u0003\u0002 %!AA\u0005\u0001B\tB\u0003%A$\u0001\u0003ba&\u0004\u0003\"\u0002\u0014\u0001\t\u00039\u0013A\u0002\u001fj]&$h\b\u0006\u0002)SA\u0011Q\u0002\u0001\u0005\u00065\u0015\u0002\r\u0001\b\u0005\bW\u0001\t\t\u0011\"\u0001-\u0003\u0011\u0019w\u000e]=\u0015\u0005!j\u0003b\u0002\u000e+!\u0003\u0005\r\u0001\b\u0005\b_\u0001\t\n\u0011\"\u00011\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012!\r\u0016\u00039IZ\u0013a\r\t\u0003iej\u0011!\u000e\u0006\u0003m]\n\u0011\"\u001e8dQ\u0016\u001c7.\u001a3\u000b\u0005a\u0012\u0012AC1o]>$\u0018\r^5p]&\u0011!(\u000e\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,\u0007b\u0002\u001f\u0001\u0003\u0003%\t%P\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003y\u0002\"a\u0010#\u000e\u0003\u0001S!!\u0011\"\u0002\t1\fgn\u001a\u0006\u0002\u0007\u0006!!.\u0019<b\u0013\t\t\u0003\tC\u0004G\u0001\u0005\u0005I\u0011A$\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003!\u0003\"!E%\n\u0005)\u0013\"aA%oi\"9A\nAA\u0001\n\u0003i\u0015A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003\u001dF\u0003\"!E(\n\u0005A\u0013\"aA!os\"9!kSA\u0001\u0002\u0004A\u0015a\u0001=%c!9A\u000bAA\u0001\n\u0003*\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003Y\u00032a\u0016.O\u001b\u0005A&BA-\u0013\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u00037b\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\b;\u0002\t\t\u0011\"\u0001_\u0003!\u0019\u0017M\\#rk\u0006dGCA0c!\t\t\u0002-\u0003\u0002b%\t9!i\\8mK\u0006t\u0007b\u0002*]\u0003\u0003\u0005\rA\u0014\u0005\bI\u0002\t\t\u0011\"\u0011f\u0003!A\u0017m\u001d5D_\u0012,G#\u0001%\t\u000f\u001d\u0004\u0011\u0011!C!Q\u0006AAo\\*ue&tw\rF\u0001?\u0011\u001dQ\u0007!!A\u0005B-\fa!Z9vC2\u001cHCA0m\u0011\u001d\u0011\u0016.!AA\u00029;qA\u001c\u0002\u0002\u0002#\u0005q.\u0001\u0006D]\u0012D\u0015M^3B!&\u0003\"!\u00049\u0007\u000f\u0005\u0011\u0011\u0011!E\u0001cN\u0019\u0001O\u001d\f\u0011\tM4H\u0004K\u0007\u0002i*\u0011QOE\u0001\beVtG/[7f\u0013\t9HOA\tBEN$(/Y2u\rVt7\r^5p]FBQA\n9\u0005\u0002e$\u0012a\u001c\u0005\bOB\f\t\u0011\"\u0012i\u0011\u001da\b/!A\u0005\u0002v\fQ!\u00199qYf$\"\u0001\u000b@\t\u000biY\b\u0019\u0001\u000f\t\u0013\u0005\u0005\u0001/!A\u0005\u0002\u0006\r\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u000b\tY\u0001\u0005\u0003\u0012\u0003\u000fa\u0012bAA\u0005%\t1q\n\u001d;j_:D\u0001\"!\u0004\u0000\u0003\u0003\u0005\r\u0001K\u0001\u0004q\u0012\u0002\u0004\"CA\ta\u0006\u0005I\u0011BA\n\u0003-\u0011X-\u00193SKN|GN^3\u0015\u0005\u0005U\u0001cA \u0002\u0018%\u0019\u0011\u0011\u0004!\u0003\r=\u0013'.Z2u\u0001")
public class CndHaveAPI extends Condition implements Product, Serializable
{
    private final String api;
    
    public static Option<String> unapply(final CndHaveAPI x$0) {
        return CndHaveAPI$.MODULE$.unapply(x$0);
    }
    
    public static CndHaveAPI apply(final String api) {
        return CndHaveAPI$.MODULE$.apply(api);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<CndHaveAPI, A> function1) {
        return (Function1<String, A>)CndHaveAPI$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, CndHaveAPI> compose(final Function1<A, String> function1) {
        return (Function1<A, CndHaveAPI>)CndHaveAPI$.MODULE$.compose((Function1)function1);
    }
    
    public String api() {
        return this.api;
    }
    
    public CndHaveAPI copy(final String api) {
        return new CndHaveAPI(api);
    }
    
    public String copy$default$1() {
        return this.api();
    }
    
    public String productPrefix() {
        return "CndHaveAPI";
    }
    
    public int productArity() {
        return 1;
    }
    
    public Object productElement(final int x$1) {
        switch (x$1) {
            default: {
                throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            }
            case 0: {
                return this.api();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CndHaveAPI;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CndHaveAPI) {
                final CndHaveAPI cndHaveAPI = (CndHaveAPI)x$1;
                final String api = this.api();
                final String api2 = cndHaveAPI.api();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (api == null) {
                            if (api2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!api.equals(api2)) {
                            break Label_0076;
                        }
                        if (cndHaveAPI.canEqual(this)) {
                            b = true;
                            break Label_0077;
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
    
    public CndHaveAPI(final String api) {
        this.api = api;
        Product$class.$init$((Product)this);
    }
}
