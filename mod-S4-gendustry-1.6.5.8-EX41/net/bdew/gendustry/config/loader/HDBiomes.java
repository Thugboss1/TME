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
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005ub\u0001B\u0001\u0003\u00016\u0011\u0001\u0002\u0013#CS>lWm\u001d\u0006\u0003\u0007\u0011\ta\u0001\\8bI\u0016\u0014(BA\u0003\u0007\u0003\u0019\u0019wN\u001c4jO*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\u000b\u00197A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"!\u0006\f\u000e\u0003\tI!a\u0006\u0002\u0003!!Kg/\u001a#fMN#\u0018\r^3nK:$\bCA\b\u001a\u0013\tQ\u0002CA\u0004Qe>$Wo\u0019;\u0011\u0005=a\u0012BA\u000f\u0011\u00051\u0019VM]5bY&T\u0018M\u00197f\u0011!y\u0002A!f\u0001\n\u0003\u0001\u0013A\u00022j_6,7/F\u0001\"!\r\u0011#&\f\b\u0003G!r!\u0001J\u0014\u000e\u0003\u0015R!A\n\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005\t\u0012BA\u0015\u0011\u0003\u001d\u0001\u0018mY6bO\u0016L!a\u000b\u0017\u0003\t1K7\u000f\u001e\u0006\u0003SA\u0001\"AL\u0019\u000f\u0005=y\u0013B\u0001\u0019\u0011\u0003\u0019\u0001&/\u001a3fM&\u0011!g\r\u0002\u0007'R\u0014\u0018N\\4\u000b\u0005A\u0002\u0002\u0002C\u001b\u0001\u0005#\u0005\u000b\u0011B\u0011\u0002\u000f\tLw.\\3tA!)q\u0007\u0001C\u0001q\u00051A(\u001b8jiz\"\"!\u000f\u001e\u0011\u0005U\u0001\u0001\"B\u00107\u0001\u0004\t\u0003b\u0002\u001f\u0001\u0003\u0003%\t!P\u0001\u0005G>\u0004\u0018\u0010\u0006\u0002:}!9qd\u000fI\u0001\u0002\u0004\t\u0003b\u0002!\u0001#\u0003%\t!Q\u0001\u000fG>\u0004\u0018\u0010\n3fM\u0006,H\u000e\u001e\u00132+\u0005\u0011%FA\u0011DW\u0005!\u0005CA#K\u001b\u00051%BA$I\u0003%)hn\u00195fG.,GM\u0003\u0002J!\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005-3%!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\"9Q\nAA\u0001\n\u0003r\u0015!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070F\u0001P!\t\u0001V+D\u0001R\u0015\t\u00116+\u0001\u0003mC:<'\"\u0001+\u0002\t)\fg/Y\u0005\u0003eECqa\u0016\u0001\u0002\u0002\u0013\u0005\u0001,\u0001\u0007qe>$Wo\u0019;Be&$\u00180F\u0001Z!\ty!,\u0003\u0002\\!\t\u0019\u0011J\u001c;\t\u000fu\u0003\u0011\u0011!C\u0001=\u0006q\u0001O]8ek\u000e$X\t\\3nK:$HCA0c!\ty\u0001-\u0003\u0002b!\t\u0019\u0011I\\=\t\u000f\rd\u0016\u0011!a\u00013\u0006\u0019\u0001\u0010J\u0019\t\u000f\u0015\u0004\u0011\u0011!C!M\u0006y\u0001O]8ek\u000e$\u0018\n^3sCR|'/F\u0001h!\rA7nX\u0007\u0002S*\u0011!\u000eE\u0001\u000bG>dG.Z2uS>t\u0017B\u00017j\u0005!IE/\u001a:bi>\u0014\bb\u00028\u0001\u0003\u0003%\ta\\\u0001\tG\u0006tW)];bYR\u0011\u0001o\u001d\t\u0003\u001fEL!A\u001d\t\u0003\u000f\t{w\u000e\\3b]\"91-\\A\u0001\u0002\u0004y\u0006bB;\u0001\u0003\u0003%\tE^\u0001\tQ\u0006\u001c\bnQ8eKR\t\u0011\fC\u0004y\u0001\u0005\u0005I\u0011I=\u0002\u0011Q|7\u000b\u001e:j]\u001e$\u0012a\u0014\u0005\bw\u0002\t\t\u0011\"\u0011}\u0003\u0019)\u0017/^1mgR\u0011\u0001/ \u0005\bGj\f\t\u00111\u0001`\u000f!y(!!A\t\u0002\u0005\u0005\u0011\u0001\u0003%E\u0005&|W.Z:\u0011\u0007U\t\u0019A\u0002\u0005\u0002\u0005\u0005\u0005\t\u0012AA\u0003'\u0015\t\u0019!a\u0002\u001c!\u0019\tI!a\u0004\"s5\u0011\u00111\u0002\u0006\u0004\u0003\u001b\u0001\u0012a\u0002:v]RLW.Z\u0005\u0005\u0003#\tYAA\tBEN$(/Y2u\rVt7\r^5p]FBqaNA\u0002\t\u0003\t)\u0002\u0006\u0002\u0002\u0002!A\u00010a\u0001\u0002\u0002\u0013\u0015\u0013\u0010\u0003\u0006\u0002\u001c\u0005\r\u0011\u0011!CA\u0003;\tQ!\u00199qYf$2!OA\u0010\u0011\u0019y\u0012\u0011\u0004a\u0001C!Q\u00111EA\u0002\u0003\u0003%\t)!\n\u0002\u000fUt\u0017\r\u001d9msR!\u0011qEA\u0017!\u0011y\u0011\u0011F\u0011\n\u0007\u0005-\u0002C\u0001\u0004PaRLwN\u001c\u0005\n\u0003_\t\t#!AA\u0002e\n1\u0001\u001f\u00131\u0011)\t\u0019$a\u0001\u0002\u0002\u0013%\u0011QG\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u00028A\u0019\u0001+!\u000f\n\u0007\u0005m\u0012K\u0001\u0004PE*,7\r\u001e")
public class HDBiomes implements HiveDefStatement, Product, Serializable
{
    private final List<String> biomes;
    
    public static Option<List<String>> unapply(final HDBiomes x$0) {
        return HDBiomes$.MODULE$.unapply(x$0);
    }
    
    public static HDBiomes apply(final List<String> biomes) {
        return HDBiomes$.MODULE$.apply(biomes);
    }
    
    public static <A> Function1<List<String>, A> andThen(final Function1<HDBiomes, A> function1) {
        return (Function1<List<String>, A>)HDBiomes$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, HDBiomes> compose(final Function1<A, List<String>> function1) {
        return (Function1<A, HDBiomes>)HDBiomes$.MODULE$.compose((Function1)function1);
    }
    
    public List<String> biomes() {
        return this.biomes;
    }
    
    public HDBiomes copy(final List<String> biomes) {
        return new HDBiomes(biomes);
    }
    
    public List<String> copy$default$1() {
        return this.biomes();
    }
    
    public String productPrefix() {
        return "HDBiomes";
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
                return this.biomes();
            }
        }
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof HDBiomes;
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
            if (x$1 instanceof HDBiomes) {
                final HDBiomes hdBiomes = (HDBiomes)x$1;
                final List<String> biomes = this.biomes();
                final List<String> biomes2 = hdBiomes.biomes();
                boolean b = false;
                Label_0077: {
                    Label_0076: {
                        if (biomes == null) {
                            if (biomes2 != null) {
                                break Label_0076;
                            }
                        }
                        else if (!biomes.equals(biomes2)) {
                            break Label_0076;
                        }
                        if (hdBiomes.canEqual(this)) {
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
    
    public HDBiomes(final List<String> biomes) {
        this.biomes = biomes;
        Product$class.$init$((Product)this);
    }
}
