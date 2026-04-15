// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Option;
import scala.collection.Iterator;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u00019:Q!\u0001\u0002\t\u0002-\tq\u0001U*ue&twM\u0003\u0002\u0004\t\u0005I1m\\7qkR,'o\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0011\u00051iQ\"\u0001\u0002\u0007\u000b9\u0011\u0001\u0012A\b\u0003\u000fA\u001bFO]5oON\u0011Q\u0002\u0005\t\u0005\u0019E\u0019R$\u0003\u0002\u0013\u0005\tY\u0001+\u0019:b[NKW\u000e\u001d7f!\t!\"D\u0004\u0002\u001615\taCC\u0001\u0018\u0003\u0015\u00198-\u00197b\u0013\tIb#\u0001\u0004Qe\u0016$WMZ\u0005\u00037q\u0011aa\u0015;sS:<'BA\r\u0017!\t)b$\u0003\u0002 -\t9aj\u001c;iS:<\u0007\"B\u0011\u000e\t\u0003\u0011\u0013A\u0002\u001fj]&$h\bF\u0001\f\u0011\u001d!S\"!A\u0005\n\u0015\n1B]3bIJ+7o\u001c7wKR\ta\u0005\u0005\u0002(Y5\t\u0001F\u0003\u0002*U\u0005!A.\u00198h\u0015\u0005Y\u0013\u0001\u00026bm\u0006L!!\f\u0015\u0003\r=\u0013'.Z2u\u0001")
public final class PString
{
    public static POption<String> $qmark() {
        return ((ParamSimple<String, T>)PString$.MODULE$).$qmark();
    }
    
    public static boolean equals(final Object x$1) {
        return PString$.MODULE$.equals(x$1);
    }
    
    public static String toString() {
        return PString$.MODULE$.toString();
    }
    
    public static int hashCode() {
        return PString$.MODULE$.hashCode();
    }
    
    public static boolean canEqual(final Object x$1) {
        return PString$.MODULE$.canEqual(x$1);
    }
    
    public static Iterator<Object> productIterator() {
        return PString$.MODULE$.productIterator();
    }
    
    public static Object productElement(final int x$1) {
        return PString$.MODULE$.productElement(x$1);
    }
    
    public static int productArity() {
        return PString$.MODULE$.productArity();
    }
    
    public static String productPrefix() {
        return PString$.MODULE$.productPrefix();
    }
    
    public static <R, T> Class<String> copy$default$2() {
        return ((ParamSimple<Object, Object>)PString$.MODULE$).copy$default$2();
    }
    
    public static <R, T> String copy$default$1() {
        return ((ParamSimple<Object, Object>)PString$.MODULE$).copy$default$1();
    }
    
    public static <R, T> ParamSimple<R, T> copy(final String name, final Class<R> runtimeClass) {
        return PString$.MODULE$.copy(name, runtimeClass);
    }
    
    public static Option<String> unapply(final Option<Object> v) {
        return ((ParamSimple<String, T>)PString$.MODULE$).unapply(v);
    }
    
    public static Class<String> runtimeClass() {
        return ((ParamSimple<String, T>)PString$.MODULE$).runtimeClass();
    }
    
    public static String name() {
        return PString$.MODULE$.name();
    }
}
