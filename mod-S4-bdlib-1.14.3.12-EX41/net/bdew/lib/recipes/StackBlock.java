// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.recipes;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple3;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005%c\u0001B\u0001\u0003\u0001.\u0011!b\u0015;bG.\u0014En\\2l\u0015\t\u0019A!A\u0004sK\u000eL\u0007/Z:\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\u0011\u0001A\u0002\u0005\f\u0011\u00055qQ\"\u0001\u0002\n\u0005=\u0011!\u0001C*uC\u000e\\'+\u001a4\u0011\u0005E!R\"\u0001\n\u000b\u0003M\tQa]2bY\u0006L!!\u0006\n\u0003\u000fA\u0013x\u000eZ;diB\u0011\u0011cF\u0005\u00031I\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001B\u0007\u0001\u0003\u0016\u0004%\taG\u0001\u0004[>$W#\u0001\u000f\u0011\u0005u\u0001cBA\t\u001f\u0013\ty\"#\u0001\u0004Qe\u0016$WMZ\u0005\u0003C\t\u0012aa\u0015;sS:<'BA\u0010\u0013\u0011!!\u0003A!E!\u0002\u0013a\u0012\u0001B7pI\u0002B\u0001B\n\u0001\u0003\u0016\u0004%\taG\u0001\u0005]\u0006lW\r\u0003\u0005)\u0001\tE\t\u0015!\u0003\u001d\u0003\u0015q\u0017-\\3!\u0011!Q\u0003A!f\u0001\n\u0003Y\u0013\u0001B7fi\u0006,\u0012\u0001\f\t\u0003#5J!A\f\n\u0003\u0007%sG\u000f\u0003\u00051\u0001\tE\t\u0015!\u0003-\u0003\u0015iW\r^1!\u0011\u0015\u0011\u0004\u0001\"\u00014\u0003\u0019a\u0014N\\5u}Q!A'\u000e\u001c8!\ti\u0001\u0001C\u0003\u001bc\u0001\u0007A\u0004C\u0003'c\u0001\u0007A\u0004C\u0003+c\u0001\u0007A\u0006C\u0004:\u0001\u0005\u0005I\u0011\u0001\u001e\u0002\t\r|\u0007/\u001f\u000b\u0005imbT\bC\u0004\u001bqA\u0005\t\u0019\u0001\u000f\t\u000f\u0019B\u0004\u0013!a\u00019!9!\u0006\u000fI\u0001\u0002\u0004a\u0003bB \u0001#\u0003%\t\u0001Q\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\t%F\u0001\u000fCW\u0005\u0019\u0005C\u0001#J\u001b\u0005)%B\u0001$H\u0003%)hn\u00195fG.,GM\u0003\u0002I%\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005)+%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9A\nAI\u0001\n\u0003\u0001\u0015AD2paf$C-\u001a4bk2$HE\r\u0005\b\u001d\u0002\t\n\u0011\"\u0001P\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIM*\u0012\u0001\u0015\u0016\u0003Y\tCqA\u0015\u0001\u0002\u0002\u0013\u00053+A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002)B\u0011QKW\u0007\u0002-*\u0011q\u000bW\u0001\u0005Y\u0006twMC\u0001Z\u0003\u0011Q\u0017M^1\n\u0005\u00052\u0006b\u0002/\u0001\u0003\u0003%\taK\u0001\raJ|G-^2u\u0003JLG/\u001f\u0005\b=\u0002\t\t\u0011\"\u0001`\u00039\u0001(o\u001c3vGR,E.Z7f]R$\"\u0001Y2\u0011\u0005E\t\u0017B\u00012\u0013\u0005\r\te.\u001f\u0005\bIv\u000b\t\u00111\u0001-\u0003\rAH%\r\u0005\bM\u0002\t\t\u0011\"\u0011h\u0003=\u0001(o\u001c3vGRLE/\u001a:bi>\u0014X#\u00015\u0011\u0007%d\u0007-D\u0001k\u0015\tY'#\u0001\u0006d_2dWm\u0019;j_:L!!\u001c6\u0003\u0011%#XM]1u_JDqa\u001c\u0001\u0002\u0002\u0013\u0005\u0001/\u0001\u0005dC:,\u0015/^1m)\t\tH\u000f\u0005\u0002\u0012e&\u00111O\u0005\u0002\b\u0005>|G.Z1o\u0011\u001d!g.!AA\u0002\u0001DqA\u001e\u0001\u0002\u0002\u0013\u0005s/\u0001\u0005iCND7i\u001c3f)\u0005a\u0003bB=\u0001\u0003\u0003%\tE_\u0001\ti>\u001cFO]5oOR\tA\u000bC\u0004}\u0001\u0005\u0005I\u0011I?\u0002\r\u0015\fX/\u00197t)\t\th\u0010C\u0004ew\u0006\u0005\t\u0019\u00011\b\u0013\u0005\u0005!!!A\t\u0002\u0005\r\u0011AC*uC\u000e\\'\t\\8dWB\u0019Q\"!\u0002\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003\u000f\u0019R!!\u0002\u0002\nY\u0001\u0002\"a\u0003\u0002\u0012qaB\u0006N\u0007\u0003\u0003\u001bQ1!a\u0004\u0013\u0003\u001d\u0011XO\u001c;j[\u0016LA!a\u0005\u0002\u000e\t\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u001a\t\u000fI\n)\u0001\"\u0001\u0002\u0018Q\u0011\u00111\u0001\u0005\ts\u0006\u0015\u0011\u0011!C#u\"Q\u0011QDA\u0003\u0003\u0003%\t)a\b\u0002\u000b\u0005\u0004\b\u000f\\=\u0015\u000fQ\n\t#a\t\u0002&!1!$a\u0007A\u0002qAaAJA\u000e\u0001\u0004a\u0002B\u0002\u0016\u0002\u001c\u0001\u0007A\u0006\u0003\u0006\u0002*\u0005\u0015\u0011\u0011!CA\u0003W\tq!\u001e8baBd\u0017\u0010\u0006\u0003\u0002.\u0005e\u0002#B\t\u00020\u0005M\u0012bAA\u0019%\t1q\n\u001d;j_:\u0004b!EA\u001b9qa\u0013bAA\u001c%\t1A+\u001e9mKNB\u0011\"a\u000f\u0002(\u0005\u0005\t\u0019\u0001\u001b\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002@\u0005\u0015\u0011\u0011!C\u0005\u0003\u0003\n1B]3bIJ+7o\u001c7wKR\u0011\u00111\t\t\u0004+\u0006\u0015\u0013bAA$-\n1qJ\u00196fGR\u0004")
public class StackBlock extends StackRef implements Product, Serializable
{
    private final String mod;
    private final String name;
    private final int meta;
    
    public static Option<Tuple3<String, String, Object>> unapply(final StackBlock x$0) {
        return StackBlock$.MODULE$.unapply(x$0);
    }
    
    public static StackBlock apply(final String mod, final String name, final int meta) {
        return StackBlock$.MODULE$.apply(mod, name, meta);
    }
    
    public static Function1<Tuple3<String, String, Object>, StackBlock> tupled() {
        return (Function1<Tuple3<String, String, Object>, StackBlock>)StackBlock$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<String, Function1<Object, StackBlock>>> curried() {
        return (Function1<String, Function1<String, Function1<Object, StackBlock>>>)StackBlock$.MODULE$.curried();
    }
    
    public String mod() {
        return this.mod;
    }
    
    public String name() {
        return this.name;
    }
    
    public int meta() {
        return this.meta;
    }
    
    public StackBlock copy(final String mod, final String name, final int meta) {
        return new StackBlock(mod, name, meta);
    }
    
    public String copy$default$1() {
        return this.mod();
    }
    
    public String copy$default$2() {
        return this.name();
    }
    
    public int copy$default$3() {
        return this.meta();
    }
    
    public String productPrefix() {
        return "StackBlock";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.meta());
            case 1 -> this.name();
            case 0 -> this.mod();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof StackBlock;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.mod())), Statics.anyHash((Object)this.name())), this.meta()), 3);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof StackBlock) {
                final StackBlock stackBlock = (StackBlock)x$1;
                final String mod = this.mod();
                final String mod2 = stackBlock.mod();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (mod == null) {
                            if (mod2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!mod.equals(mod2)) {
                            break Label_0120;
                        }
                        final String name = this.name();
                        final String name2 = stackBlock.name();
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0120;
                        }
                        if (this.meta() == stackBlock.meta() && stackBlock.canEqual(this)) {
                            b = true;
                            break Label_0121;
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
    
    public StackBlock(final String mod, final String name, final int meta) {
        this.mod = mod;
        this.name = name;
        this.meta = meta;
        Product$class.$init$((Product)this);
    }
}
