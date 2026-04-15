// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config.loader;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.Function1;
import scala.Tuple2;
import scala.Option;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.bdew.lib.recipes.ConfigStatement;

@ScalaSignature(bytes = "\u0006\u0001\u0005\u0015d\u0001B\u0001\u0003\u00016\u0011\u0001cQ*ISZ,G)\u001a4j]&$\u0018n\u001c8\u000b\u0005\r!\u0011A\u00027pC\u0012,'O\u0003\u0002\u0006\r\u000511m\u001c8gS\u001eT!a\u0002\u0005\u0002\u0013\u001d,g\u000eZ;tiJL(BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\b\u00179A\u0011q\u0002F\u0007\u0002!)\u0011\u0011CE\u0001\be\u0016\u001c\u0017\u000e]3t\u0015\t\u0019\u0002\"A\u0002mS\nL!!\u0006\t\u0003\u001f\r{gNZ5h'R\fG/Z7f]R\u0004\"a\u0006\u000e\u000e\u0003aQ\u0011!G\u0001\u0006g\u000e\fG.Y\u0005\u00037a\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0018;%\u0011a\u0004\u0007\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\tA\u0001\u0011)\u001a!C\u0001C\u0005\u0011\u0011\u000eZ\u000b\u0002EA\u00111E\n\b\u0003/\u0011J!!\n\r\u0002\rA\u0013X\rZ3g\u0013\t9\u0003F\u0001\u0004TiJLgn\u001a\u0006\u0003KaA\u0001B\u000b\u0001\u0003\u0012\u0003\u0006IAI\u0001\u0004S\u0012\u0004\u0003\u0002\u0003\u0017\u0001\u0005+\u0007I\u0011A\u0017\u0002\u0015\u0011,g-\u001b8ji&|g.F\u0001/!\rysG\u000f\b\u0003aUr!!\r\u001b\u000e\u0003IR!a\r\u0007\u0002\rq\u0012xn\u001c;?\u0013\u0005I\u0012B\u0001\u001c\u0019\u0003\u001d\u0001\u0018mY6bO\u0016L!\u0001O\u001d\u0003\t1K7\u000f\u001e\u0006\u0003ma\u0001\"a\u000f\u001f\u000e\u0003\tI!!\u0010\u0002\u0003!!Kg/\u001a#fMN#\u0018\r^3nK:$\b\u0002C \u0001\u0005#\u0005\u000b\u0011\u0002\u0018\u0002\u0017\u0011,g-\u001b8ji&|g\u000e\t\u0005\u0006\u0003\u0002!\tAQ\u0001\u0007y%t\u0017\u000e\u001e \u0015\u0007\r#U\t\u0005\u0002<\u0001!)\u0001\u0005\u0011a\u0001E!)A\u0006\u0011a\u0001]!9q\tAA\u0001\n\u0003A\u0015\u0001B2paf$2aQ%K\u0011\u001d\u0001c\t%AA\u0002\tBq\u0001\f$\u0011\u0002\u0003\u0007a\u0006C\u0004M\u0001E\u0005I\u0011A'\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\taJ\u000b\u0002#\u001f.\n\u0001\u000b\u0005\u0002R-6\t!K\u0003\u0002T)\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003+b\t!\"\u00198o_R\fG/[8o\u0013\t9&KA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq!\u0017\u0001\u0012\u0002\u0013\u0005!,\u0001\bd_BLH\u0005Z3gCVdG\u000f\n\u001a\u0016\u0003mS#AL(\t\u000fu\u0003\u0011\u0011!C!=\u0006i\u0001O]8ek\u000e$\bK]3gSb,\u0012a\u0018\t\u0003A\u0016l\u0011!\u0019\u0006\u0003E\u000e\fA\u0001\\1oO*\tA-\u0001\u0003kCZ\f\u0017BA\u0014b\u0011\u001d9\u0007!!A\u0005\u0002!\fA\u0002\u001d:pIV\u001cG/\u0011:jif,\u0012!\u001b\t\u0003/)L!a\u001b\r\u0003\u0007%sG\u000fC\u0004n\u0001\u0005\u0005I\u0011\u00018\u0002\u001dA\u0014x\u000eZ;di\u0016cW-\\3oiR\u0011qN\u001d\t\u0003/AL!!\u001d\r\u0003\u0007\u0005s\u0017\u0010C\u0004tY\u0006\u0005\t\u0019A5\u0002\u0007a$\u0013\u0007C\u0004v\u0001\u0005\u0005I\u0011\t<\u0002\u001fA\u0014x\u000eZ;di&#XM]1u_J,\u0012a\u001e\t\u0004qn|W\"A=\u000b\u0005iD\u0012AC2pY2,7\r^5p]&\u0011A0\u001f\u0002\t\u0013R,'/\u0019;pe\"9a\u0010AA\u0001\n\u0003y\u0018\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005\u0005\u0011q\u0001\t\u0004/\u0005\r\u0011bAA\u00031\t9!i\\8mK\u0006t\u0007bB:~\u0003\u0003\u0005\ra\u001c\u0005\n\u0003\u0017\u0001\u0011\u0011!C!\u0003\u001b\t\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002S\"I\u0011\u0011\u0003\u0001\u0002\u0002\u0013\u0005\u00131C\u0001\ti>\u001cFO]5oOR\tq\fC\u0005\u0002\u0018\u0001\t\t\u0011\"\u0011\u0002\u001a\u00051Q-];bYN$B!!\u0001\u0002\u001c!A1/!\u0006\u0002\u0002\u0003\u0007qnB\u0005\u0002 \t\t\t\u0011#\u0001\u0002\"\u0005\u00012i\u0015%jm\u0016$UMZ5oSRLwN\u001c\t\u0004w\u0005\rb\u0001C\u0001\u0003\u0003\u0003E\t!!\n\u0014\u000b\u0005\r\u0012q\u0005\u000f\u0011\u000f\u0005%\u0012q\u0006\u0012/\u00076\u0011\u00111\u0006\u0006\u0004\u0003[A\u0012a\u0002:v]RLW.Z\u0005\u0005\u0003c\tYCA\tBEN$(/Y2u\rVt7\r^5p]JBq!QA\u0012\t\u0003\t)\u0004\u0006\u0002\u0002\"!Q\u0011\u0011CA\u0012\u0003\u0003%)%a\u0005\t\u0015\u0005m\u00121EA\u0001\n\u0003\u000bi$A\u0003baBd\u0017\u0010F\u0003D\u0003\u007f\t\t\u0005\u0003\u0004!\u0003s\u0001\rA\t\u0005\u0007Y\u0005e\u0002\u0019\u0001\u0018\t\u0015\u0005\u0015\u00131EA\u0001\n\u0003\u000b9%A\u0004v]\u0006\u0004\b\u000f\\=\u0015\t\u0005%\u0013Q\u000b\t\u0006/\u0005-\u0013qJ\u0005\u0004\u0003\u001bB\"AB(qi&|g\u000eE\u0003\u0018\u0003#\u0012c&C\u0002\u0002Ta\u0011a\u0001V;qY\u0016\u0014\u0004\"CA,\u0003\u0007\n\t\u00111\u0001D\u0003\rAH\u0005\r\u0005\u000b\u00037\n\u0019#!A\u0005\n\u0005u\u0013a\u0003:fC\u0012\u0014Vm]8mm\u0016$\"!a\u0018\u0011\u0007\u0001\f\t'C\u0002\u0002d\u0005\u0014aa\u00142kK\u000e$\b")
public class CSHiveDefinition extends ConfigStatement implements Product, Serializable
{
    private final String id;
    private final List<HiveDefStatement> definition;
    
    public static Option<Tuple2<String, List<HiveDefStatement>>> unapply(final CSHiveDefinition x$0) {
        return CSHiveDefinition$.MODULE$.unapply(x$0);
    }
    
    public static CSHiveDefinition apply(final String id, final List<HiveDefStatement> definition) {
        return CSHiveDefinition$.MODULE$.apply(id, definition);
    }
    
    public static Function1<Tuple2<String, List<HiveDefStatement>>, CSHiveDefinition> tupled() {
        return (Function1<Tuple2<String, List<HiveDefStatement>>, CSHiveDefinition>)CSHiveDefinition$.MODULE$.tupled();
    }
    
    public static Function1<String, Function1<List<HiveDefStatement>, CSHiveDefinition>> curried() {
        return (Function1<String, Function1<List<HiveDefStatement>, CSHiveDefinition>>)CSHiveDefinition$.MODULE$.curried();
    }
    
    public String id() {
        return this.id;
    }
    
    public List<HiveDefStatement> definition() {
        return this.definition;
    }
    
    public CSHiveDefinition copy(final String id, final List<HiveDefStatement> definition) {
        return new CSHiveDefinition(id, definition);
    }
    
    public String copy$default$1() {
        return this.id();
    }
    
    public List<HiveDefStatement> copy$default$2() {
        return this.definition();
    }
    
    public String productPrefix() {
        return "CSHiveDefinition";
    }
    
    public int productArity() {
        return 2;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 1 -> this.definition();
            case 0 -> this.id();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof CSHiveDefinition;
    }
    
    public int hashCode() {
        return ScalaRunTime$.MODULE$._hashCode((Product)this);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof CSHiveDefinition) {
                final CSHiveDefinition csHiveDefinition = (CSHiveDefinition)x$1;
                final String id = this.id();
                final String id2 = csHiveDefinition.id();
                boolean b = false;
                Label_0109: {
                    Label_0108: {
                        if (id == null) {
                            if (id2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!id.equals(id2)) {
                            break Label_0108;
                        }
                        final List<HiveDefStatement> definition = this.definition();
                        final List<HiveDefStatement> definition2 = csHiveDefinition.definition();
                        if (definition == null) {
                            if (definition2 != null) {
                                break Label_0108;
                            }
                        }
                        else if (!definition.equals(definition2)) {
                            break Label_0108;
                        }
                        if (csHiveDefinition.canEqual(this)) {
                            b = true;
                            break Label_0109;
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
    
    public CSHiveDefinition(final String id, final List<HiveDefStatement> definition) {
        this.id = id;
        this.definition = definition;
        Product$class.$init$((Product)this);
    }
}
