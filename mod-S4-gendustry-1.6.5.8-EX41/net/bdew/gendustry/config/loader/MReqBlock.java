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
import net.bdew.lib.recipes.StackBlock;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005\rb\u0001B\u0001\u0003\u00016\u0011\u0011\"\u0014*fc\ncwnY6\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\b\u00131A\u0011q\u0002E\u0007\u0002\u0005%\u0011\u0011C\u0001\u0002\u0014\u001bV$\u0018\r^5p]J+\u0017/^5sK6,g\u000e\u001e\t\u0003'Yi\u0011\u0001\u0006\u0006\u0002+\u0005)1oY1mC&\u0011q\u0003\u0006\u0002\b!J|G-^2u!\t\u0019\u0012$\u0003\u0002\u001b)\ta1+\u001a:jC2L'0\u00192mK\"AA\u0004\u0001BK\u0002\u0013\u0005Q$A\u0003cY>\u001c7.F\u0001\u001f!\tyB%D\u0001!\u0015\t\t#%A\u0004sK\u000eL\u0007/Z:\u000b\u0005\rB\u0011a\u00017jE&\u0011Q\u0005\t\u0002\u000b'R\f7m\u001b\"m_\u000e\\\u0007\u0002C\u0014\u0001\u0005#\u0005\u000b\u0011\u0002\u0010\u0002\r\tdwnY6!\u0011\u0015I\u0003\u0001\"\u0001+\u0003\u0019a\u0014N\\5u}Q\u00111\u0006\f\t\u0003\u001f\u0001AQ\u0001\b\u0015A\u0002yAqA\f\u0001\u0002\u0002\u0013\u0005q&\u0001\u0003d_BLHCA\u00161\u0011\u001daR\u0006%AA\u0002yAqA\r\u0001\u0012\u0002\u0013\u00051'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\u0003QR#AH\u001b,\u0003Y\u0002\"a\u000e\u001f\u000e\u0003aR!!\u000f\u001e\u0002\u0013Ut7\r[3dW\u0016$'BA\u001e\u0015\u0003)\tgN\\8uCRLwN\\\u0005\u0003{a\u0012\u0011#\u001e8dQ\u0016\u001c7.\u001a3WCJL\u0017M\\2f\u0011\u001dy\u0004!!A\u0005B\u0001\u000bQ\u0002\u001d:pIV\u001cG\u000f\u0015:fM&DX#A!\u0011\u0005\t;U\"A\"\u000b\u0005\u0011+\u0015\u0001\u00027b]\u001eT\u0011AR\u0001\u0005U\u00064\u0018-\u0003\u0002I\u0007\n11\u000b\u001e:j]\u001eDqA\u0013\u0001\u0002\u0002\u0013\u00051*\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001M!\t\u0019R*\u0003\u0002O)\t\u0019\u0011J\u001c;\t\u000fA\u0003\u0011\u0011!C\u0001#\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HC\u0001*V!\t\u00192+\u0003\u0002U)\t\u0019\u0011I\\=\t\u000fY{\u0015\u0011!a\u0001\u0019\u0006\u0019\u0001\u0010J\u0019\t\u000fa\u0003\u0011\u0011!C!3\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001[!\rYfLU\u0007\u00029*\u0011Q\fF\u0001\u000bG>dG.Z2uS>t\u0017BA0]\u0005!IE/\u001a:bi>\u0014\bbB1\u0001\u0003\u0003%\tAY\u0001\tG\u0006tW)];bYR\u00111M\u001a\t\u0003'\u0011L!!\u001a\u000b\u0003\u000f\t{w\u000e\\3b]\"9a\u000bYA\u0001\u0002\u0004\u0011\u0006b\u00025\u0001\u0003\u0003%\t%[\u0001\tQ\u0006\u001c\bnQ8eKR\tA\nC\u0004l\u0001\u0005\u0005I\u0011\t7\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012!\u0011\u0005\b]\u0002\t\t\u0011\"\u0011p\u0003\u0019)\u0017/^1mgR\u00111\r\u001d\u0005\b-6\f\t\u00111\u0001S\u000f\u001d\u0011(!!A\t\u0002M\f\u0011\"\u0014*fc\ncwnY6\u0011\u0005=!haB\u0001\u0003\u0003\u0003E\t!^\n\u0004iZD\u0002\u0003B<{=-j\u0011\u0001\u001f\u0006\u0003sR\tqA];oi&lW-\u0003\u0002|q\n\t\u0012IY:ue\u0006\u001cGOR;oGRLwN\\\u0019\t\u000b%\"H\u0011A?\u0015\u0003MDqa\u001b;\u0002\u0002\u0013\u0015C\u000eC\u0005\u0002\u0002Q\f\t\u0011\"!\u0002\u0004\u0005)\u0011\r\u001d9msR\u00191&!\u0002\t\u000bqy\b\u0019\u0001\u0010\t\u0013\u0005%A/!A\u0005\u0002\u0006-\u0011aB;oCB\u0004H.\u001f\u000b\u0005\u0003\u001b\t\u0019\u0002\u0005\u0003\u0014\u0003\u001fq\u0012bAA\t)\t1q\n\u001d;j_:D\u0011\"!\u0006\u0002\b\u0005\u0005\t\u0019A\u0016\u0002\u0007a$\u0003\u0007C\u0005\u0002\u001aQ\f\t\u0011\"\u0003\u0002\u001c\u0005Y!/Z1e%\u0016\u001cx\u000e\u001c<f)\t\ti\u0002E\u0002C\u0003?I1!!\tD\u0005\u0019y%M[3di\u0002")
public class MReqBlock extends MutationRequirement implements Product, Serializable
{
    private final StackBlock block;
    
    public static Option<StackBlock> unapply(final MReqBlock x$0) {
        return MReqBlock$.MODULE$.unapply(x$0);
    }
    
    public static MReqBlock apply(final StackBlock block) {
        return MReqBlock$.MODULE$.apply(block);
    }
    
    public static <A> Function1<StackBlock, A> andThen(final Function1<MReqBlock, A> function1) {
        return (Function1<StackBlock, A>)MReqBlock$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, MReqBlock> compose(final Function1<A, StackBlock> function1) {
        return (Function1<A, MReqBlock>)MReqBlock$.MODULE$.compose((Function1)function1);
    }
    
    public StackBlock block() {
        return this.block;
    }
    
    public MReqBlock copy(final StackBlock block) {
        return new MReqBlock(block);
    }
    
    public StackBlock copy$default$1() {
        return this.block();
    }
    
    public String productPrefix() {
        return "MReqBlock";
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
                return this.block();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof MReqBlock;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof MReqBlock) {
                final MReqBlock mReqBlock = (MReqBlock)x$1;
                final StackBlock block = this.block();
                final StackBlock block2 = mReqBlock.block();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (block == null) {
                            if (block2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!block.equals(block2)) {
                            break Label_0076;
                        }
                        if (mReqBlock.canEqual(this)) {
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
    
    public MReqBlock(final StackBlock block) {
        this.block = block;
        Product$class.$init$((Product)this);
    }
}
