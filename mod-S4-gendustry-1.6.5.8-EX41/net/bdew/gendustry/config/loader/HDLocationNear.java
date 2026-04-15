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

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011a\u0002\u0013#M_\u000e\fG/[8o\u001d\u0016\f'O\u0003\u0002\u0004\t\u00051An\\1eKJT!!\u0002\u0004\u0002\r\r|gNZ5h\u0015\t9\u0001\"A\u0005hK:$Wo\u001d;ss*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\u0015\u0001a\u0002\u0006\r\u001c!\ty!#D\u0001\u0011\u0015\u0005\t\u0012!B:dC2\f\u0017BA\n\u0011\u0005\u0019\te.\u001f*fMB\u0011QCF\u0007\u0002\u0005%\u0011qC\u0001\u0002\u0011\u0011&4X\rR3g\u0007>tG-\u001b;j_:\u0004\"aD\r\n\u0005i\u0001\"a\u0002)s_\u0012,8\r\u001e\t\u0003\u001fqI!!\b\t\u0003\u0019M+'/[1mSj\f'\r\\3\t\u0011}\u0001!Q3A\u0005\u0002\u0001\naA\u00197pG.\u001cX#A\u0011\u0011\u0005U\u0011\u0013BA\u0012\u0003\u00059\u0011En\\2l\r&dG/\u001a:EK\u001aD\u0001\"\n\u0001\u0003\u0012\u0003\u0006I!I\u0001\bE2|7m[:!\u0011\u00159\u0003\u0001\"\u0001)\u0003\u0019a\u0014N\\5u}Q\u0011\u0011F\u000b\t\u0003+\u0001AQa\b\u0014A\u0002\u0005Bq\u0001\f\u0001\u0002\u0002\u0013\u0005Q&\u0001\u0003d_BLHCA\u0015/\u0011\u001dy2\u0006%AA\u0002\u0005Bq\u0001\r\u0001\u0012\u0002\u0013\u0005\u0011'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003IR#!I\u001a,\u0003Q\u0002\"!\u000e\u001e\u000e\u0003YR!a\u000e\u001d\u0002\u0013Ut7\r[3dW\u0016$'BA\u001d\u0011\u0003)\tgN\\8uCRLwN\\\u0005\u0003wY\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001di\u0004!!A\u0005By\nQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#A \u0011\u0005\u0001+U\"A!\u000b\u0005\t\u001b\u0015\u0001\u00027b]\u001eT\u0011\u0001R\u0001\u0005U\u00064\u0018-\u0003\u0002G\u0003\n11\u000b\u001e:j]\u001eDq\u0001\u0013\u0001\u0002\u0002\u0013\u0005\u0011*\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001K!\ty1*\u0003\u0002M!\t\u0019\u0011J\u001c;\t\u000f9\u0003\u0011\u0011!C\u0001\u001f\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HC\u0001)T!\ty\u0011+\u0003\u0002S!\t\u0019\u0011I\\=\t\u000fQk\u0015\u0011!a\u0001\u0015\u0006\u0019\u0001\u0010J\u0019\t\u000fY\u0003\u0011\u0011!C!/\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001Y!\rIF\fU\u0007\u00025*\u00111\fE\u0001\u000bG>dG.Z2uS>t\u0017BA/[\u0005!IE/\u001a:bi>\u0014\bbB0\u0001\u0003\u0003%\t\u0001Y\u0001\tG\u0006tW)];bYR\u0011\u0011\r\u001a\t\u0003\u001f\tL!a\u0019\t\u0003\u000f\t{w\u000e\\3b]\"9AKXA\u0001\u0002\u0004\u0001\u0006b\u00024\u0001\u0003\u0003%\teZ\u0001\tQ\u0006\u001c\bnQ8eKR\t!\nC\u0004j\u0001\u0005\u0005I\u0011\t6\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012a\u0010\u0005\bY\u0002\t\t\u0011\"\u0011n\u0003\u0019)\u0017/^1mgR\u0011\u0011M\u001c\u0005\b).\f\t\u00111\u0001Q\u000f\u001d\u0001(!!A\t\u0002E\fa\u0002\u0013#M_\u000e\fG/[8o\u001d\u0016\f'\u000f\u0005\u0002\u0016e\u001a9\u0011AAA\u0001\u0012\u0003\u00198c\u0001:u7A!Q\u000f_\u0011*\u001b\u00051(BA<\u0011\u0003\u001d\u0011XO\u001c;j[\u0016L!!\u001f<\u0003#\u0005\u00137\u000f\u001e:bGR4UO\\2uS>t\u0017\u0007C\u0003(e\u0012\u00051\u0010F\u0001r\u0011\u001dI'/!A\u0005F)DqA :\u0002\u0002\u0013\u0005u0A\u0003baBd\u0017\u0010F\u0002*\u0003\u0003AQaH?A\u0002\u0005B\u0011\"!\u0002s\u0003\u0003%\t)a\u0002\u0002\u000fUt\u0017\r\u001d9msR!\u0011\u0011BA\b!\u0011y\u00111B\u0011\n\u0007\u00055\u0001C\u0001\u0004PaRLwN\u001c\u0005\n\u0003#\t\u0019!!AA\u0002%\n1\u0001\u001f\u00131\u0011%\t)B]A\u0001\n\u0013\t9\"A\u0006sK\u0006$'+Z:pYZ,GCAA\r!\r\u0001\u00151D\u0005\u0004\u0003;\t%AB(cU\u0016\u001cG\u000f")
public class HDLocationNear implements HiveDefCondition, Product, Serializable
{
    private final BlockFilterDef blocks;
    
    public static Option<BlockFilterDef> unapply(final HDLocationNear x$0) {
        return HDLocationNear$.MODULE$.unapply(x$0);
    }
    
    public static HDLocationNear apply(final BlockFilterDef blocks) {
        return HDLocationNear$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilterDef, A> andThen(final Function1<HDLocationNear, A> function1) {
        return (Function1<BlockFilterDef, A>)HDLocationNear$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDLocationNear> compose(final Function1<A, BlockFilterDef> function1) {
        return (Function1<A, HDLocationNear>)HDLocationNear$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilterDef blocks() {
        return this.blocks;
    }
    
    public HDLocationNear copy(final BlockFilterDef blocks) {
        return new HDLocationNear(blocks);
    }
    
    public BlockFilterDef copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "HDLocationNear";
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
                return this.blocks();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDLocationNear;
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
            if (x$1 instanceof HDLocationNear) {
                final HDLocationNear hdLocationNear = (HDLocationNear)x$1;
                final BlockFilterDef blocks = this.blocks();
                final BlockFilterDef blocks2 = hdLocationNear.blocks();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (blocks == null) {
                            if (blocks2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!blocks.equals(blocks2)) {
                            break Label_0076;
                        }
                        if (hdLocationNear.canEqual(this)) {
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
    
    public HDLocationNear(final BlockFilterDef blocks) {
        this.blocks = blocks;
        Product$class.$init$((Product)this);
    }
}
