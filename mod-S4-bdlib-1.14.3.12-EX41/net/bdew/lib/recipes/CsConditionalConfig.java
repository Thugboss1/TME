// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u0001.\u00111cQ:D_:$\u0017\u000e^5p]\u0006d7i\u001c8gS\u001eT!a\u0001\u0003\u0002\u000fI,7-\u001b9fg*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0010\u0007>tg-[4Ti\u0006$X-\\3oiB\u0011\u0011\u0003F\u0007\u0002%)\t1#A\u0003tG\u0006d\u0017-\u0003\u0002\u0016%\t9\u0001K]8ek\u000e$\bCA\t\u0018\u0013\tA\"C\u0001\u0007TKJL\u0017\r\\5{C\ndW\r\u0003\u0005\u001b\u0001\tU\r\u0011\"\u0001\u001c\u0003\u0011\u0019wN\u001c3\u0016\u0003q\u0001\"!D\u000f\n\u0005y\u0011!!C\"p]\u0012LG/[8o\u0011!\u0001\u0003A!E!\u0002\u0013a\u0012!B2p]\u0012\u0004\u0003\u0002\u0003\u0012\u0001\u0005+\u0007I\u0011A\u0012\u0002\u0007QDg.F\u0001%!\r)S\u0006\u0004\b\u0003M-r!a\n\u0016\u000e\u0003!R!!\u000b\u0006\u0002\rq\u0012xn\u001c;?\u0013\u0005\u0019\u0012B\u0001\u0017\u0013\u0003\u001d\u0001\u0018mY6bO\u0016L!AL\u0018\u0003\t1K7\u000f\u001e\u0006\u0003YIA\u0001\"\r\u0001\u0003\u0012\u0003\u0006I\u0001J\u0001\u0005i\"t\u0007\u0005\u0003\u00054\u0001\tU\r\u0011\"\u0001$\u0003\r)Gn\u001d\u0005\tk\u0001\u0011\t\u0012)A\u0005I\u0005!Q\r\\:!\u0011\u00159\u0004\u0001\"\u00019\u0003\u0019a\u0014N\\5u}Q!\u0011HO\u001e=!\ti\u0001\u0001C\u0003\u001bm\u0001\u0007A\u0004C\u0003#m\u0001\u0007A\u0005C\u00034m\u0001\u0007A\u0005C\u0004?\u0001\u0005\u0005I\u0011A \u0002\t\r|\u0007/\u001f\u000b\u0005s\u0001\u000b%\tC\u0004\u001b{A\u0005\t\u0019\u0001\u000f\t\u000f\tj\u0004\u0013!a\u0001I!91'\u0010I\u0001\u0002\u0004!\u0003b\u0002#\u0001#\u0003%\t!R\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u00051%F\u0001\u000fHW\u0005A\u0005CA%O\u001b\u0005Q%BA&M\u0003%)hn\u00195fG.,GM\u0003\u0002N%\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005=S%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9\u0011\u000bAI\u0001\n\u0003\u0011\u0016AD2paf$C-\u001a4bk2$HEM\u000b\u0002'*\u0012Ae\u0012\u0005\b+\u0002\t\n\u0011\"\u0001S\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIMBqa\u0016\u0001\u0002\u0002\u0013\u0005\u0003,A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u00023B\u0011!lX\u0007\u00027*\u0011A,X\u0001\u0005Y\u0006twMC\u0001_\u0003\u0011Q\u0017M^1\n\u0005\u0001\\&AB*ue&tw\rC\u0004c\u0001\u0005\u0005I\u0011A2\u0002\u0019A\u0014x\u000eZ;di\u0006\u0013\u0018\u000e^=\u0016\u0003\u0011\u0004\"!E3\n\u0005\u0019\u0014\"aA%oi\"9\u0001\u000eAA\u0001\n\u0003I\u0017A\u00049s_\u0012,8\r^#mK6,g\u000e\u001e\u000b\u0003U6\u0004\"!E6\n\u00051\u0014\"aA!os\"9anZA\u0001\u0002\u0004!\u0017a\u0001=%c!9\u0001\u000fAA\u0001\n\u0003\n\u0018a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0003I\u00042a\u001d<k\u001b\u0005!(BA;\u0013\u0003)\u0019w\u000e\u001c7fGRLwN\\\u0005\u0003oR\u0014\u0001\"\u0013;fe\u0006$xN\u001d\u0005\bs\u0002\t\t\u0011\"\u0001{\u0003!\u0019\u0017M\\#rk\u0006dGCA>\u007f!\t\tB0\u0003\u0002~%\t9!i\\8mK\u0006t\u0007b\u00028y\u0003\u0003\u0005\rA\u001b\u0005\n\u0003\u0003\u0001\u0011\u0011!C!\u0003\u0007\t\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002I\"I\u0011q\u0001\u0001\u0002\u0002\u0013\u0005\u0013\u0011B\u0001\ti>\u001cFO]5oOR\t\u0011\fC\u0005\u0002\u000e\u0001\t\t\u0011\"\u0011\u0002\u0010\u00051Q-];bYN$2a_A\t\u0011!q\u00171BA\u0001\u0002\u0004Qw!CA\u000b\u0005\u0005\u0005\t\u0012AA\f\u0003M\u00195oQ8oI&$\u0018n\u001c8bY\u000e{gNZ5h!\ri\u0011\u0011\u0004\u0004\t\u0003\t\t\t\u0011#\u0001\u0002\u001cM)\u0011\u0011DA\u000f-AA\u0011qDA\u00139\u0011\"\u0013(\u0004\u0002\u0002\")\u0019\u00111\u0005\n\u0002\u000fI,h\u000e^5nK&!\u0011qEA\u0011\u0005E\t%m\u001d;sC\u000e$h)\u001e8di&|gn\r\u0005\bo\u0005eA\u0011AA\u0016)\t\t9\u0002\u0003\u0006\u0002\b\u0005e\u0011\u0011!C#\u0003\u0013A!\"!\r\u0002\u001a\u0005\u0005I\u0011QA\u001a\u0003\u0015\t\u0007\u000f\u001d7z)\u001dI\u0014QGA\u001c\u0003sAaAGA\u0018\u0001\u0004a\u0002B\u0002\u0012\u00020\u0001\u0007A\u0005\u0003\u00044\u0003_\u0001\r\u0001\n\u0005\u000b\u0003{\tI\"!A\u0005\u0002\u0006}\u0012aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u0003\ni\u0005E\u0003\u0012\u0003\u0007\n9%C\u0002\u0002FI\u0011aa\u00149uS>t\u0007CB\t\u0002Jq!C%C\u0002\u0002LI\u0011a\u0001V;qY\u0016\u001c\u0004\"CA(\u0003w\t\t\u00111\u0001:\u0003\rAH\u0005\r\u0005\u000b\u0003'\nI\"!A\u0005\n\u0005U\u0013a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\u0016\u0011\u0007i\u000bI&C\u0002\u0002\\m\u0013aa\u00142kK\u000e$\b")
public class CsConditionalConfig extends ConfigStatement implements Product, Serializable
{
    private final Condition cond;
    private final List<ConfigStatement> thn;
    private final List<ConfigStatement> els;
    
    public static Option<Tuple3<Condition, List<ConfigStatement>, List<ConfigStatement>>> unapply(final CsConditionalConfig x$0) {
        return CsConditionalConfig$.MODULE$.unapply(x$0);
    }
    
    public static CsConditionalConfig apply(final Condition cond, final List<ConfigStatement> thn, final List<ConfigStatement> els) {
        return CsConditionalConfig$.MODULE$.apply(cond, thn, els);
    }
    
    public static Function1<Tuple3<Condition, List<ConfigStatement>, List<ConfigStatement>>, CsConditionalConfig> tupled() {
        return (Function1<Tuple3<Condition, List<ConfigStatement>, List<ConfigStatement>>, CsConditionalConfig>)CsConditionalConfig$.MODULE$.tupled();
    }
    
    public static Function1<Condition, Function1<List<ConfigStatement>, Function1<List<ConfigStatement>, CsConditionalConfig>>> curried() {
        return (Function1<Condition, Function1<List<ConfigStatement>, Function1<List<ConfigStatement>, CsConditionalConfig>>>)CsConditionalConfig$.MODULE$.curried();
    }
    
    public Condition cond() {
        return this.cond;
    }
    
    public List<ConfigStatement> thn() {
        return this.thn;
    }
    
    public List<ConfigStatement> els() {
        return this.els;
    }
    
    public CsConditionalConfig copy(final Condition cond, final List<ConfigStatement> thn, final List<ConfigStatement> els) {
        return new CsConditionalConfig(cond, thn, els);
    }
    
    public Condition copy$default$1() {
        return this.cond();
    }
    
    public List<ConfigStatement> copy$default$2() {
        return this.thn();
    }
    
    public List<ConfigStatement> copy$default$3() {
        return this.els();
    }
    
    public String productPrefix() {
        return "CsConditionalConfig";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> this.els();
            case 1 -> this.thn();
            case 0 -> this.cond();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CsConditionalConfig;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CsConditionalConfig) {
                final CsConditionalConfig csConditionalConfig = (CsConditionalConfig)x$1;
                final Condition cond = this.cond();
                final Condition cond2 = csConditionalConfig.cond();
                boolean b = false;
                Label_0141: {
                    Label_0140: {
                        if (cond == null) {
                            if (cond2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!cond.equals(cond2)) {
                            break Label_0140;
                        }
                        final List<ConfigStatement> thn = this.thn();
                        final List<ConfigStatement> thn2 = csConditionalConfig.thn();
                        if (thn == null) {
                            if (thn2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!thn.equals(thn2)) {
                            break Label_0140;
                        }
                        final List<ConfigStatement> els = this.els();
                        final List<ConfigStatement> els2 = csConditionalConfig.els();
                        if (els == null) {
                            if (els2 != null) {
                                break Label_0140;
                            }
                        }
                        else if (!els.equals(els2)) {
                            break Label_0140;
                        }
                        if (csConditionalConfig.canEqual(this)) {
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
    
    public CsConditionalConfig(final Condition cond, final List<ConfigStatement> thn, final List<ConfigStatement> els) {
        this.cond = cond;
        this.thn = thn;
        this.els = els;
        Product$class.$init$((Product)this);
    }
}
