// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.StackRef;

@ScalaSignature(bytes = "\u0006\u0001\u0005%b\u0001B\u0001\u0003\u00016\u0011ab\u0015;bG.DuN\\3z\tJ|\u0007O\u0003\u0002\u0004\t\u00051An\\1eKJT!!\u0002\u0004\u0002\r\r|gNZ5h\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001aB\u0006\u000f\u0011\u0005=!R\"\u0001\t\u000b\u0005E\u0011\u0012a\u0002:fG&\u0004Xm\u001d\u0006\u0003'!\t1\u0001\\5c\u0013\t)\u0002C\u0001\u0005Ti\u0006\u001c7NU3g!\t9\"$D\u0001\u0019\u0015\u0005I\u0012!B:dC2\f\u0017BA\u000e\u0019\u0005\u001d\u0001&o\u001c3vGR\u0004\"aF\u000f\n\u0005yA\"\u0001D*fe&\fG.\u001b>bE2,\u0007\u0002\u0003\u0011\u0001\u0005+\u0007I\u0011A\u0011\u0002\t9\fW.Z\u000b\u0002EA\u00111E\n\b\u0003/\u0011J!!\n\r\u0002\rA\u0013X\rZ3g\u0013\t9\u0003F\u0001\u0004TiJLgn\u001a\u0006\u0003KaA\u0001B\u000b\u0001\u0003\u0012\u0003\u0006IAI\u0001\u0006]\u0006lW\r\t\u0005\u0006Y\u0001!\t!L\u0001\u0007y%t\u0017\u000e\u001e \u0015\u00059\u0002\u0004CA\u0018\u0001\u001b\u0005\u0011\u0001\"\u0002\u0011,\u0001\u0004\u0011\u0003b\u0002\u001a\u0001\u0003\u0003%\taM\u0001\u0005G>\u0004\u0018\u0010\u0006\u0002/i!9\u0001%\rI\u0001\u0002\u0004\u0011\u0003b\u0002\u001c\u0001#\u0003%\taN\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005A$F\u0001\u0012:W\u0005Q\u0004CA\u001eA\u001b\u0005a$BA\u001f?\u0003%)hn\u00195fG.,GM\u0003\u0002@1\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005\u0005c$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"91\tAA\u0001\n\u0003\"\u0015!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001F!\t15*D\u0001H\u0015\tA\u0015*\u0001\u0003mC:<'\"\u0001&\u0002\t)\fg/Y\u0005\u0003O\u001dCq!\u0014\u0001\u0002\u0002\u0013\u0005a*\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001P!\t9\u0002+\u0003\u0002R1\t\u0019\u0011J\u001c;\t\u000fM\u0003\u0011\u0011!C\u0001)\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HCA+Y!\t9b+\u0003\u0002X1\t\u0019\u0011I\\=\t\u000fe\u0013\u0016\u0011!a\u0001\u001f\u0006\u0019\u0001\u0010J\u0019\t\u000fm\u0003\u0011\u0011!C!9\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001^!\rq\u0016-V\u0007\u0002?*\u0011\u0001\rG\u0001\u000bG>dG.Z2uS>t\u0017B\u00012`\u0005!IE/\u001a:bi>\u0014\bb\u00023\u0001\u0003\u0003%\t!Z\u0001\tG\u0006tW)];bYR\u0011a-\u001b\t\u0003/\u001dL!\u0001\u001b\r\u0003\u000f\t{w\u000e\\3b]\"9\u0011lYA\u0001\u0002\u0004)\u0006bB6\u0001\u0003\u0003%\t\u0005\\\u0001\tQ\u0006\u001c\bnQ8eKR\tq\nC\u0004o\u0001\u0005\u0005I\u0011I8\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u0012\u0005\bc\u0002\t\t\u0011\"\u0011s\u0003\u0019)\u0017/^1mgR\u0011am\u001d\u0005\b3B\f\t\u00111\u0001V\u000f\u001d)(!!A\t\u0002Y\fab\u0015;bG.DuN\\3z\tJ|\u0007\u000f\u0005\u00020o\u001a9\u0011AAA\u0001\u0012\u0003A8cA<z9A!!0 \u0012/\u001b\u0005Y(B\u0001?\u0019\u0003\u001d\u0011XO\u001c;j[\u0016L!A`>\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007\u0003\u0004-o\u0012\u0005\u0011\u0011\u0001\u000b\u0002m\"9an^A\u0001\n\u000bz\u0007\"CA\u0004o\u0006\u0005I\u0011QA\u0005\u0003\u0015\t\u0007\u000f\u001d7z)\rq\u00131\u0002\u0005\u0007A\u0005\u0015\u0001\u0019\u0001\u0012\t\u0013\u0005=q/!A\u0005\u0002\u0006E\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003'\tI\u0002\u0005\u0003\u0018\u0003+\u0011\u0013bAA\f1\t1q\n\u001d;j_:D\u0011\"a\u0007\u0002\u000e\u0005\u0005\t\u0019\u0001\u0018\u0002\u0007a$\u0003\u0007C\u0005\u0002 ]\f\t\u0011\"\u0003\u0002\"\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\t\u0019\u0003E\u0002G\u0003KI1!a\nH\u0005\u0019y%M[3di\u0002")
public class StackHoneyDrop extends StackRef implements Product, Serializable
{
    private final String name;
    
    public static Option<String> unapply(final StackHoneyDrop x$0) {
        return StackHoneyDrop$.MODULE$.unapply(x$0);
    }
    
    public static StackHoneyDrop apply(final String name) {
        return StackHoneyDrop$.MODULE$.apply(name);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<StackHoneyDrop, A> function1) {
        return (Function1<String, A>)StackHoneyDrop$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, StackHoneyDrop> compose(final Function1<A, String> function1) {
        return (Function1<A, StackHoneyDrop>)StackHoneyDrop$.MODULE$.compose((Function1)function1);
    }
    
    public String name() {
        return this.name;
    }
    
    public StackHoneyDrop copy(final String name) {
        return new StackHoneyDrop(name);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public String productPrefix() {
        return "StackHoneyDrop";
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
                return this.name();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackHoneyDrop;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackHoneyDrop) {
                final StackHoneyDrop stackHoneyDrop = (StackHoneyDrop)x$1;
                final String name = this.name();
                final String name2 = stackHoneyDrop.name();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0076;
                        }
                        if (stackHoneyDrop.canEqual(this)) {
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
    
    public StackHoneyDrop(final String name) {
        this.name = name;
        Product$class.$init$((Product)this);
    }
}
