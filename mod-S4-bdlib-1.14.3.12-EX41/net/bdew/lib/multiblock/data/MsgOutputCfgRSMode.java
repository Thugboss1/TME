// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.data;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.Enumeration;
import scala.reflect.ScalaSignature;
import scala.Product;
import net.bdew.lib.multiblock.network.MsgOutputCfg;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015c\u0001B\u0001\u0003\u00016\u0011!#T:h\u001fV$\b/\u001e;DM\u001e\u00146+T8eK*\u00111\u0001B\u0001\u0005I\u0006$\u0018M\u0003\u0002\u0006\r\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0011\u0001a\u0002\u0006\u000e\u0011\u0005=\u0011R\"\u0001\t\u000b\u0005E!\u0011a\u00028fi^|'o[\u0005\u0003'A\u0011A\"T:h\u001fV$\b/\u001e;DM\u001e\u0004\"!\u0006\r\u000e\u0003YQ\u0011aF\u0001\u0006g\u000e\fG.Y\u0005\u00033Y\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u00167%\u0011AD\u0006\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t=\u0001\u0011)\u001a!C\u0001?\u00051q.\u001e;qkR,\u0012\u0001\t\t\u0003+\u0005J!A\t\f\u0003\u0007%sG\u000f\u0003\u0005%\u0001\tE\t\u0015!\u0003!\u0003\u001dyW\u000f\u001e9vi\u0002B\u0001B\n\u0001\u0003\u0016\u0004%\taJ\u0001\u0007eNlu\u000eZ3\u0016\u0003!\u0002\"!K\u0017\u000f\u0005)ZS\"\u0001\u0002\n\u00051\u0012\u0011A\u0002*T\u001b>$W-\u0003\u0002/_\t)a+\u00197vK&\u0011\u0001G\u0006\u0002\f\u000b:,X.\u001a:bi&|g\u000e\u0003\u00053\u0001\tE\t\u0015!\u0003)\u0003\u001d\u00118/T8eK\u0002BQ\u0001\u000e\u0001\u0005\u0002U\na\u0001P5oSRtDc\u0001\u001c8qA\u0011!\u0006\u0001\u0005\u0006=M\u0002\r\u0001\t\u0005\u0006MM\u0002\r\u0001\u000b\u0005\bu\u0001\t\t\u0011\"\u0001<\u0003\u0011\u0019w\u000e]=\u0015\u0007YbT\bC\u0004\u001fsA\u0005\t\u0019\u0001\u0011\t\u000f\u0019J\u0004\u0013!a\u0001Q!9q\bAI\u0001\n\u0003\u0001\u0015AD2paf$C-\u001a4bk2$H%M\u000b\u0002\u0003*\u0012\u0001EQ\u0016\u0002\u0007B\u0011A)S\u0007\u0002\u000b*\u0011aiR\u0001\nk:\u001c\u0007.Z2lK\u0012T!\u0001\u0013\f\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002K\u000b\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000f1\u0003\u0011\u0013!C\u0001\u001b\u0006q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T#\u0001(+\u0005!\u0012\u0005b\u0002)\u0001\u0003\u0003%\t%U\u0001\u000eaJ|G-^2u!J,g-\u001b=\u0016\u0003I\u0003\"a\u0015-\u000e\u0003QS!!\u0016,\u0002\t1\fgn\u001a\u0006\u0002/\u0006!!.\u0019<b\u0013\tIFK\u0001\u0004TiJLgn\u001a\u0005\b7\u0002\t\t\u0011\"\u0001 \u00031\u0001(o\u001c3vGR\f%/\u001b;z\u0011\u001di\u0006!!A\u0005\u0002y\u000ba\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002`EB\u0011Q\u0003Y\u0005\u0003CZ\u00111!\u00118z\u0011\u001d\u0019G,!AA\u0002\u0001\n1\u0001\u001f\u00132\u0011\u001d)\u0007!!A\u0005B\u0019\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002OB\u0019\u0001n[0\u000e\u0003%T!A\u001b\f\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002mS\nA\u0011\n^3sCR|'\u000fC\u0004o\u0001\u0005\u0005I\u0011A8\u0002\u0011\r\fg.R9vC2$\"\u0001]:\u0011\u0005U\t\u0018B\u0001:\u0017\u0005\u001d\u0011un\u001c7fC:DqaY7\u0002\u0002\u0003\u0007q\fC\u0004v\u0001\u0005\u0005I\u0011\t<\u0002\u0011!\f7\u000f[\"pI\u0016$\u0012\u0001\t\u0005\bq\u0002\t\t\u0011\"\u0011z\u0003!!xn\u0015;sS:<G#\u0001*\t\u000fm\u0004\u0011\u0011!C!y\u00061Q-];bYN$\"\u0001]?\t\u000f\rT\u0018\u0011!a\u0001?\u001eAqPAA\u0001\u0012\u0003\t\t!\u0001\nNg\u001e|U\u000f\u001e9vi\u000e3wMU*N_\u0012,\u0007c\u0001\u0016\u0002\u0004\u0019A\u0011AAA\u0001\u0012\u0003\t)aE\u0003\u0002\u0004\u0005\u001d!\u0004E\u0004\u0002\n\u0005=\u0001\u0005\u000b\u001c\u000e\u0005\u0005-!bAA\u0007-\u00059!/\u001e8uS6,\u0017\u0002BA\t\u0003\u0017\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c83\u0011\u001d!\u00141\u0001C\u0001\u0003+!\"!!\u0001\t\u0011a\f\u0019!!A\u0005FeD!\"a\u0007\u0002\u0004\u0005\u0005I\u0011QA\u000f\u0003\u0015\t\u0007\u000f\u001d7z)\u00151\u0014qDA\u0011\u0011\u0019q\u0012\u0011\u0004a\u0001A!1a%!\u0007A\u0002!B!\"!\n\u0002\u0004\u0005\u0005I\u0011QA\u0014\u0003\u001d)h.\u00199qYf$B!!\u000b\u00026A)Q#a\u000b\u00020%\u0019\u0011Q\u0006\f\u0003\r=\u0003H/[8o!\u0015)\u0012\u0011\u0007\u0011)\u0013\r\t\u0019D\u0006\u0002\u0007)V\u0004H.\u001a\u001a\t\u0013\u0005]\u00121EA\u0001\u0002\u00041\u0014a\u0001=%a!Q\u00111HA\u0002\u0003\u0003%I!!\u0010\u0002\u0017I,\u0017\r\u001a*fg>dg/\u001a\u000b\u0003\u0003\u007f\u00012aUA!\u0013\r\t\u0019\u0005\u0016\u0002\u0007\u001f\nTWm\u0019;")
public class MsgOutputCfgRSMode extends MsgOutputCfg implements Product
{
    private final int output;
    private final Enumeration.Value rsMode;
    
    public static Option<Tuple2<Object, Enumeration.Value>> unapply(final MsgOutputCfgRSMode x$0) {
        return MsgOutputCfgRSMode$.MODULE$.unapply(x$0);
    }
    
    public static MsgOutputCfgRSMode apply(final int output, final Enumeration.Value rsMode) {
        return MsgOutputCfgRSMode$.MODULE$.apply(output, rsMode);
    }
    
    public static Function1<Tuple2<Object, Enumeration.Value>, MsgOutputCfgRSMode> tupled() {
        return (Function1<Tuple2<Object, Enumeration.Value>, MsgOutputCfgRSMode>)MsgOutputCfgRSMode$.MODULE$.tupled();
    }
    
    public static Function1<Object, Function1<Enumeration.Value, MsgOutputCfgRSMode>> curried() {
        return (Function1<Object, Function1<Enumeration.Value, MsgOutputCfgRSMode>>)MsgOutputCfgRSMode$.MODULE$.curried();
    }
    
    @Override
    public int output() {
        return this.output;
    }
    
    public Enumeration.Value rsMode() {
        return this.rsMode;
    }
    
    public MsgOutputCfgRSMode copy(final int output, final Enumeration.Value rsMode) {
        return new MsgOutputCfgRSMode(output, rsMode);
    }
    
    public int copy$default$1() {
        return this.output();
    }
    
    public Enumeration.Value copy$default$2() {
        return this.rsMode();
    }
    
    public String productPrefix() {
        return "MsgOutputCfgRSMode";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.rsMode();
            case 0 -> BoxesRunTime.boxToInteger(this.output());
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof MsgOutputCfgRSMode;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(-889275714, this.output()), Statics.anyHash((Object)this.rsMode())), 2);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof MsgOutputCfgRSMode) {
                final MsgOutputCfgRSMode msgOutputCfgRSMode = (MsgOutputCfgRSMode)x$1;
                boolean b = false;
                Label_0089: {
                    Label_0088: {
                        if (this.output() == msgOutputCfgRSMode.output()) {
                            final Enumeration.Value rsMode = this.rsMode();
                            final Enumeration.Value rsMode2 = msgOutputCfgRSMode.rsMode();
                            if (rsMode == null) {
                                if (rsMode2 != null) {
                                    break Label_0088;
                                }
                            }
                            else if (!rsMode.equals(rsMode2)) {
                                break Label_0088;
                            }
                            if (msgOutputCfgRSMode.canEqual(this)) {
                                b = true;
                                break Label_0089;
                            }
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
    
    public MsgOutputCfgRSMode(final int output, final Enumeration.Value rsMode) {
        this.output = output;
        this.rsMode = rsMode;
        Product$class.$init$((Product)this);
    }
}
