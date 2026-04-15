// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.computers;

import scala.Option;
import scala.collection.Iterator;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001):Q!\u0001\u0002\t\u0002-\tq\u0001\u0015(v[\n,'O\u0003\u0002\u0004\t\u0005I1m\\7qkR,'o\u001d\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0011\u00051iQ\"\u0001\u0002\u0007\u000b9\u0011\u0001\u0012A\b\u0003\u000fAsU/\u001c2feN\u0011Q\u0002\u0005\t\u0005\u0019E\u00192$\u0003\u0002\u0013\u0005\tY\u0001+\u0019:b[NKW\u000e\u001d7f!\t!\u0012$D\u0001\u0016\u0015\t1r#\u0001\u0003mC:<'\"\u0001\r\u0002\t)\fg/Y\u0005\u00035U\u0011a\u0001R8vE2,\u0007C\u0001\u000f \u001b\u0005i\"\"\u0001\u0010\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0001j\"a\u0002(pi\"Lgn\u001a\u0005\u0006E5!\taI\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0003-Aq!J\u0007\u0002\u0002\u0013%a%A\u0006sK\u0006$'+Z:pYZ,G#A\u0014\u0011\u0005QA\u0013BA\u0015\u0016\u0005\u0019y%M[3di\u0002")
public final class PNumber
{
    public static POption<Double> $qmark() {
        return ((ParamSimple<Double, T>)PNumber$.MODULE$).$qmark();
    }
    
    public static boolean equals(final Object x$1) {
        return PNumber$.MODULE$.equals(x$1);
    }
    
    public static String toString() {
        return PNumber$.MODULE$.toString();
    }
    
    public static int hashCode() {
        return PNumber$.MODULE$.hashCode();
    }
    
    public static boolean canEqual(final Object x$1) {
        return PNumber$.MODULE$.canEqual(x$1);
    }
    
    public static Iterator<Object> productIterator() {
        return PNumber$.MODULE$.productIterator();
    }
    
    public static Object productElement(final int x$1) {
        return PNumber$.MODULE$.productElement(x$1);
    }
    
    public static int productArity() {
        return PNumber$.MODULE$.productArity();
    }
    
    public static String productPrefix() {
        return PNumber$.MODULE$.productPrefix();
    }
    
    public static <R, T> Class<Double> copy$default$2() {
        return ((ParamSimple<Object, Object>)PNumber$.MODULE$).copy$default$2();
    }
    
    public static <R, T> String copy$default$1() {
        return ((ParamSimple<Object, Object>)PNumber$.MODULE$).copy$default$1();
    }
    
    public static <R, T> ParamSimple<R, T> copy(final String name, final Class<R> runtimeClass) {
        return PNumber$.MODULE$.copy(name, runtimeClass);
    }
    
    public static Option<Double> unapply(final Option<Object> v) {
        return ((ParamSimple<Double, T>)PNumber$.MODULE$).unapply(v);
    }
    
    public static Class<Double> runtimeClass() {
        return ((ParamSimple<Double, T>)PNumber$.MODULE$).runtimeClass();
    }
    
    public static String name() {
        return PNumber$.MODULE$.name();
    }
}
