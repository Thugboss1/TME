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

@ScalaSignature(bytes = "\u0006\u0001\u0005}a\u0001B\u0001\u0003\u00016\u0011\u0011\"\u0014*fc\nKw.\\3\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\b\u00131A\u0011q\u0002E\u0007\u0002\u0005%\u0011\u0011C\u0001\u0002\u0014\u001bV$\u0018\r^5p]J+\u0017/^5sK6,g\u000e\u001e\t\u0003'Yi\u0011\u0001\u0006\u0006\u0002+\u0005)1oY1mC&\u0011q\u0003\u0006\u0002\b!J|G-^2u!\t\u0019\u0012$\u0003\u0002\u001b)\ta1+\u001a:jC2L'0\u00192mK\"AA\u0004\u0001BK\u0002\u0013\u0005Q$A\u0003cS>lW-F\u0001\u001f!\ty\"E\u0004\u0002\u0014A%\u0011\u0011\u0005F\u0001\u0007!J,G-\u001a4\n\u0005\r\"#AB*ue&twM\u0003\u0002\")!Aa\u0005\u0001B\tB\u0003%a$\u0001\u0004cS>lW\r\t\u0005\u0006Q\u0001!\t!K\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0005)Z\u0003CA\b\u0001\u0011\u0015ar\u00051\u0001\u001f\u0011\u001di\u0003!!A\u0005\u00029\nAaY8qsR\u0011!f\f\u0005\b91\u0002\n\u00111\u0001\u001f\u0011\u001d\t\u0004!%A\u0005\u0002I\nabY8qs\u0012\"WMZ1vYR$\u0013'F\u00014U\tqBgK\u00016!\t14(D\u00018\u0015\tA\u0014(A\u0005v]\u000eDWmY6fI*\u0011!\bF\u0001\u000bC:tw\u000e^1uS>t\u0017B\u0001\u001f8\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\b}\u0001\t\t\u0011\"\u0011@\u00035\u0001(o\u001c3vGR\u0004&/\u001a4jqV\t\u0001\t\u0005\u0002B\r6\t!I\u0003\u0002D\t\u0006!A.\u00198h\u0015\u0005)\u0015\u0001\u00026bm\u0006L!a\t\"\t\u000f!\u0003\u0011\u0011!C\u0001\u0013\u0006a\u0001O]8ek\u000e$\u0018I]5usV\t!\n\u0005\u0002\u0014\u0017&\u0011A\n\u0006\u0002\u0004\u0013:$\bb\u0002(\u0001\u0003\u0003%\taT\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\t\u00016\u000b\u0005\u0002\u0014#&\u0011!\u000b\u0006\u0002\u0004\u0003:L\bb\u0002+N\u0003\u0003\u0005\rAS\u0001\u0004q\u0012\n\u0004b\u0002,\u0001\u0003\u0003%\teV\u0001\u0010aJ|G-^2u\u0013R,'/\u0019;peV\t\u0001\fE\u0002Z9Bk\u0011A\u0017\u0006\u00037R\t!bY8mY\u0016\u001cG/[8o\u0013\ti&L\u0001\u0005Ji\u0016\u0014\u0018\r^8s\u0011\u001dy\u0006!!A\u0005\u0002\u0001\f\u0001bY1o\u000bF,\u0018\r\u001c\u000b\u0003C\u0012\u0004\"a\u00052\n\u0005\r$\"a\u0002\"p_2,\u0017M\u001c\u0005\b)z\u000b\t\u00111\u0001Q\u0011\u001d1\u0007!!A\u0005B\u001d\f\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002\u0015\"9\u0011\u000eAA\u0001\n\u0003R\u0017\u0001\u0003;p'R\u0014\u0018N\\4\u0015\u0003\u0001Cq\u0001\u001c\u0001\u0002\u0002\u0013\u0005S.\u0001\u0004fcV\fGn\u001d\u000b\u0003C:Dq\u0001V6\u0002\u0002\u0003\u0007\u0001kB\u0004q\u0005\u0005\u0005\t\u0012A9\u0002\u00135\u0013V-\u001d\"j_6,\u0007CA\bs\r\u001d\t!!!A\t\u0002M\u001c2A\u001d;\u0019!\u0011)\bP\b\u0016\u000e\u0003YT!a\u001e\u000b\u0002\u000fI,h\u000e^5nK&\u0011\u0011P\u001e\u0002\u0012\u0003\n\u001cHO]1di\u001a+hn\u0019;j_:\f\u0004\"\u0002\u0015s\t\u0003YH#A9\t\u000f%\u0014\u0018\u0011!C#U\"9aP]A\u0001\n\u0003{\u0018!B1qa2LHc\u0001\u0016\u0002\u0002!)A$ a\u0001=!I\u0011Q\u0001:\u0002\u0002\u0013\u0005\u0015qA\u0001\bk:\f\u0007\u000f\u001d7z)\u0011\tI!a\u0004\u0011\tM\tYAH\u0005\u0004\u0003\u001b!\"AB(qi&|g\u000eC\u0005\u0002\u0012\u0005\r\u0011\u0011!a\u0001U\u0005\u0019\u0001\u0010\n\u0019\t\u0013\u0005U!/!A\u0005\n\u0005]\u0011a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!!\u0007\u0011\u0007\u0005\u000bY\"C\u0002\u0002\u001e\t\u0013aa\u00142kK\u000e$\b")
public class MReqBiome extends MutationRequirement implements Product, Serializable
{
    private final String biome;
    
    public static Option<String> unapply(final MReqBiome x$0) {
        return MReqBiome$.MODULE$.unapply(x$0);
    }
    
    public static MReqBiome apply(final String biome) {
        return MReqBiome$.MODULE$.apply(biome);
    }
    
    public static <A> Function1<String, A> andThen(final Function1<MReqBiome, A> function1) {
        return (Function1<String, A>)MReqBiome$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, MReqBiome> compose(final Function1<A, String> function1) {
        return (Function1<A, MReqBiome>)MReqBiome$.MODULE$.compose((Function1)function1);
    }
    
    public String biome() {
        return this.biome;
    }
    
    public MReqBiome copy(final String biome) {
        return new MReqBiome(biome);
    }
    
    public String copy$default$1() {
        return this.biome();
    }
    
    public String productPrefix() {
        return "MReqBiome";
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
                return this.biome();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof MReqBiome;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof MReqBiome) {
                final MReqBiome mReqBiome = (MReqBiome)x$1;
                final String biome = this.biome();
                final String biome2 = mReqBiome.biome();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (biome == null) {
                            if (biome2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!biome.equals(biome2)) {
                            break Label_0076;
                        }
                        if (mReqBiome.canEqual(this)) {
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
    
    public MReqBiome(final String biome) {
        this.biome = biome;
        Product$class.$init$((Product)this);
    }
}
