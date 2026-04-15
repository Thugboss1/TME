// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ea\u0001B\u0001\u0003\u00016\u00111BR!E\t>l\u0017N\\1oi*\u00111\u0001B\u0001\u0007Y>\fG-\u001a:\u000b\u0005\u00151\u0011AB2p]\u001aLwM\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0003\u0001\u001dQA2\u0004\u0005\u0002\u0010%5\t\u0001CC\u0001\u0012\u0003\u0015\u00198-\u00197b\u0013\t\u0019\u0002C\u0001\u0004B]f\u0014VM\u001a\t\u0003+Yi\u0011AA\u0005\u0003/\t\u0011\u0001D\u00127po\u0016\u0014\u0018\t\u001c7fY\u0016$UMZ*uCR,W.\u001a8u!\ty\u0011$\u0003\u0002\u001b!\t9\u0001K]8ek\u000e$\bCA\b\u001d\u0013\ti\u0002C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005 \u0001\tU\r\u0011\"\u0001!\u0003!!w.\\5oC:$X#A\u0011\u0011\u0005=\u0011\u0013BA\u0012\u0011\u0005\u001d\u0011un\u001c7fC:D\u0001\"\n\u0001\u0003\u0012\u0003\u0006I!I\u0001\nI>l\u0017N\\1oi\u0002BQa\n\u0001\u0005\u0002!\na\u0001P5oSRtDCA\u0015+!\t)\u0002\u0001C\u0003 M\u0001\u0007\u0011\u0005C\u0004-\u0001\u0005\u0005I\u0011A\u0017\u0002\t\r|\u0007/\u001f\u000b\u0003S9BqaH\u0016\u0011\u0002\u0003\u0007\u0011\u0005C\u00041\u0001E\u0005I\u0011A\u0019\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\t!G\u000b\u0002\"g-\nA\u0007\u0005\u00026u5\taG\u0003\u00028q\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0003sA\t!\"\u00198o_R\fG/[8o\u0013\tYdGA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq!\u0010\u0001\u0002\u0002\u0013\u0005c(A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002\u007fA\u0011\u0001)R\u0007\u0002\u0003*\u0011!iQ\u0001\u0005Y\u0006twMC\u0001E\u0003\u0011Q\u0017M^1\n\u0005\u0019\u000b%AB*ue&tw\rC\u0004I\u0001\u0005\u0005I\u0011A%\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003)\u0003\"aD&\n\u00051\u0003\"aA%oi\"9a\nAA\u0001\n\u0003y\u0015A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003!N\u0003\"aD)\n\u0005I\u0003\"aA!os\"9A+TA\u0001\u0002\u0004Q\u0015a\u0001=%c!9a\u000bAA\u0001\n\u0003:\u0016a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003a\u00032!\u0017/Q\u001b\u0005Q&BA.\u0011\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003;j\u0013\u0001\"\u0013;fe\u0006$xN\u001d\u0005\b?\u0002\t\t\u0011\"\u0001a\u0003!\u0019\u0017M\\#rk\u0006dGCA\u0011b\u0011\u001d!f,!AA\u0002ACqa\u0019\u0001\u0002\u0002\u0013\u0005C-\u0001\u0005iCND7i\u001c3f)\u0005Q\u0005b\u00024\u0001\u0003\u0003%\teZ\u0001\ti>\u001cFO]5oOR\tq\bC\u0004j\u0001\u0005\u0005I\u0011\t6\u0002\r\u0015\fX/\u00197t)\t\t3\u000eC\u0004UQ\u0006\u0005\t\u0019\u0001)\b\u000f5\u0014\u0011\u0011!E\u0001]\u0006Ya)\u0011#E_6Lg.\u00198u!\t)rNB\u0004\u0002\u0005\u0005\u0005\t\u0012\u00019\u0014\u0007=\f8\u0004\u0005\u0003sk\u0006JS\"A:\u000b\u0005Q\u0004\u0012a\u0002:v]RLW.Z\u0005\u0003mN\u0014\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c82\u0011\u00159s\u000e\"\u0001y)\u0005q\u0007b\u00024p\u0003\u0003%)e\u001a\u0005\bw>\f\t\u0011\"!}\u0003\u0015\t\u0007\u000f\u001d7z)\tIS\u0010C\u0003 u\u0002\u0007\u0011\u0005\u0003\u0005\u0000_\u0006\u0005I\u0011QA\u0001\u0003\u001d)h.\u00199qYf$B!a\u0001\u0002\nA!q\"!\u0002\"\u0013\r\t9\u0001\u0005\u0002\u0007\u001fB$\u0018n\u001c8\t\u0011\u0005-a0!AA\u0002%\n1\u0001\u001f\u00131\u0011%\tya\\A\u0001\n\u0013\t\t\"A\u0006sK\u0006$'+Z:pYZ,GCAA\n!\r\u0001\u0015QC\u0005\u0004\u0003/\t%AB(cU\u0016\u001cG\u000f")
public class FADDominant implements FlowerAlleleDefStatement, Product, Serializable
{
    private final boolean dominant;
    
    public static Option<Object> unapply(final FADDominant x$0) {
        return FADDominant$.MODULE$.unapply(x$0);
    }
    
    public static FADDominant apply(final boolean dominant) {
        return FADDominant$.MODULE$.apply(dominant);
    }
    
    public static <A> Function1<Object, A> andThen(final Function1<FADDominant, A> function1) {
        return (Function1<Object, A>)FADDominant$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, FADDominant> compose(final Function1<A, Object> function1) {
        return (Function1<A, FADDominant>)FADDominant$.MODULE$.compose((Function1)function1);
    }
    
    public boolean dominant() {
        return this.dominant;
    }
    
    public FADDominant copy(final boolean dominant) {
        return new FADDominant(dominant);
    }
    
    public boolean copy$default$1() {
        return this.dominant();
    }
    
    public String productPrefix() {
        return "FADDominant";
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
                return BoxesRunTime.boxToBoolean(this.dominant());
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof FADDominant;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(-889275714, this.dominant() ? 1231 : 1237), 1);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof FADDominant) {
                final FADDominant fadDominant = (FADDominant)x$1;
                if (this.dominant() == fadDominant.dominant() && fadDominant.canEqual(this)) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
    
    public FADDominant(final boolean dominant) {
        this.dominant = dominant;
        Product$class.$init$((Product)this);
    }
}
