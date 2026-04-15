// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.custom.hives;

import scala.Product$class;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import scala.collection.mutable.StringBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.Function1;
import scala.Option;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005uc\u0001B\u0001\u0003\u00016\u0011\u0001cQ8oI&$\u0018n\u001c8SKBd\u0017mY3\u000b\u0005\r!\u0011!\u00025jm\u0016\u001c(BA\u0003\u0007\u0003\u0019\u0019Wo\u001d;p[*\u0011q\u0001C\u0001\nO\u0016tG-^:uefT!!\u0003\u0006\u0002\t\t$Wm\u001e\u0006\u0002\u0017\u0005\u0019a.\u001a;\u0004\u0001M)\u0001A\u0004\u000b\u00197A\u0011qBE\u0007\u0002!)\t\u0011#A\u0003tG\u0006d\u0017-\u0003\u0002\u0014!\t1\u0011I\\=SK\u001a\u0004\"!\u0006\f\u000e\u0003\tI!a\u0006\u0002\u0003%!Kg/Z*qC^t7i\u001c8eSRLwN\u001c\t\u0003\u001feI!A\u0007\t\u0003\u000fA\u0013x\u000eZ;diB\u0011q\u0002H\u0005\u0003;A\u0011AbU3sS\u0006d\u0017N_1cY\u0016D\u0001b\b\u0001\u0003\u0016\u0004%\t\u0001I\u0001\u0007E2|7m[:\u0016\u0003\u0005\u0002\"!\u0006\u0012\n\u0005\r\u0012!a\u0003\"m_\u000e\\g)\u001b7uKJD\u0001\"\n\u0001\u0003\u0012\u0003\u0006I!I\u0001\bE2|7m[:!\u0011\u00159\u0003\u0001\"\u0001)\u0003\u0019a\u0014N\\5u}Q\u0011\u0011F\u000b\t\u0003+\u0001AQa\b\u0014A\u0002\u0005BQ\u0001\f\u0001\u0005B5\nq\"[:WC2LG\rT8dCRLwN\u001c\u000b\u0004]ER\u0004CA\b0\u0013\t\u0001\u0004CA\u0004C_>dW-\u00198\t\u000bIZ\u0003\u0019A\u001a\u0002\u000b]|'\u000f\u001c3\u0011\u0005QBT\"A\u001b\u000b\u0005I2$BA\u001c\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002:k\t)qk\u001c:mI\")1h\u000ba\u0001y\u0005\u0019\u0001o\\:\u0011\u0005u\u0012U\"\u0001 \u000b\u0005}\u0002\u0015\u0001B7bi\"T!!\u0011\u001c\u0002\tU$\u0018\u000e\\\u0005\u0003\u0007z\u0012\u0001B\u00117pG.\u0004vn\u001d\u0005\u0006\u000b\u0002!\tER\u0001\u000fO\u0016$H)Z:de&\u0004H/[8o+\u00059\u0005C\u0001%L\u001d\ty\u0011*\u0003\u0002K!\u00051\u0001K]3eK\u001aL!\u0001T'\u0003\rM#(/\u001b8h\u0015\tQ\u0005\u0003C\u0004P\u0001\u0005\u0005I\u0011\u0001)\u0002\t\r|\u0007/\u001f\u000b\u0003SECqa\b(\u0011\u0002\u0003\u0007\u0011\u0005C\u0004T\u0001E\u0005I\u0011\u0001+\u0002\u001d\r|\u0007/\u001f\u0013eK\u001a\fW\u000f\u001c;%cU\tQK\u000b\u0002\"-.\nq\u000b\u0005\u0002Y;6\t\u0011L\u0003\u0002[7\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u00039B\t!\"\u00198o_R\fG/[8o\u0013\tq\u0016LA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016Dq\u0001\u0019\u0001\u0002\u0002\u0013\u0005\u0013-A\u0007qe>$Wo\u0019;Qe\u00164\u0017\u000e_\u000b\u0002EB\u00111\r[\u0007\u0002I*\u0011QMZ\u0001\u0005Y\u0006twMC\u0001h\u0003\u0011Q\u0017M^1\n\u00051#\u0007b\u00026\u0001\u0003\u0003%\ta[\u0001\raJ|G-^2u\u0003JLG/_\u000b\u0002YB\u0011q\"\\\u0005\u0003]B\u00111!\u00138u\u0011\u001d\u0001\b!!A\u0005\u0002E\fa\u0002\u001d:pIV\u001cG/\u00127f[\u0016tG\u000f\u0006\u0002skB\u0011qb]\u0005\u0003iB\u00111!\u00118z\u0011\u001d1x.!AA\u00021\f1\u0001\u001f\u00132\u0011\u001dA\b!!A\u0005Be\fq\u0002\u001d:pIV\u001cG/\u0013;fe\u0006$xN]\u000b\u0002uB\u00191P :\u000e\u0003qT!! \t\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0002\u0000y\nA\u0011\n^3sCR|'\u000fC\u0005\u0002\u0004\u0001\t\t\u0011\"\u0001\u0002\u0006\u0005A1-\u00198FcV\fG\u000eF\u0002/\u0003\u000fA\u0001B^A\u0001\u0003\u0003\u0005\rA\u001d\u0005\n\u0003\u0017\u0001\u0011\u0011!C!\u0003\u001b\t\u0001\u0002[1tQ\u000e{G-\u001a\u000b\u0002Y\"I\u0011\u0011\u0003\u0001\u0002\u0002\u0013\u0005\u00131C\u0001\ti>\u001cFO]5oOR\t!\rC\u0005\u0002\u0018\u0001\t\t\u0011\"\u0011\u0002\u001a\u00051Q-];bYN$2ALA\u000e\u0011!1\u0018QCA\u0001\u0002\u0004\u0011x!CA\u0010\u0005\u0005\u0005\t\u0012AA\u0011\u0003A\u0019uN\u001c3ji&|gNU3qY\u0006\u001cW\rE\u0002\u0016\u0003G1\u0001\"\u0001\u0002\u0002\u0002#\u0005\u0011QE\n\u0006\u0003G\t9c\u0007\t\u0007\u0003S\ty#I\u0015\u000e\u0005\u0005-\"bAA\u0017!\u00059!/\u001e8uS6,\u0017\u0002BA\u0019\u0003W\u0011\u0011#\u00112tiJ\f7\r\u001e$v]\u000e$\u0018n\u001c82\u0011\u001d9\u00131\u0005C\u0001\u0003k!\"!!\t\t\u0015\u0005E\u00111EA\u0001\n\u000b\n\u0019\u0002\u0003\u0006\u0002<\u0005\r\u0012\u0011!CA\u0003{\tQ!\u00199qYf$2!KA \u0011\u0019y\u0012\u0011\ba\u0001C!Q\u00111IA\u0012\u0003\u0003%\t)!\u0012\u0002\u000fUt\u0017\r\u001d9msR!\u0011qIA'!\u0011y\u0011\u0011J\u0011\n\u0007\u0005-\u0003C\u0001\u0004PaRLwN\u001c\u0005\n\u0003\u001f\n\t%!AA\u0002%\n1\u0001\u001f\u00131\u0011)\t\u0019&a\t\u0002\u0002\u0013%\u0011QK\u0001\fe\u0016\fGMU3t_24X\r\u0006\u0002\u0002XA\u00191-!\u0017\n\u0007\u0005mCM\u0001\u0004PE*,7\r\u001e")
public class ConditionReplace implements HiveSpawnCondition, Product, Serializable
{
    private final BlockFilter blocks;
    
    public static Option<BlockFilter> unapply(final ConditionReplace x$0) {
        return ConditionReplace$.MODULE$.unapply(x$0);
    }
    
    public static ConditionReplace apply(final BlockFilter blocks) {
        return ConditionReplace$.MODULE$.apply(blocks);
    }
    
    public static <A> Function1<BlockFilter, A> andThen(final Function1<ConditionReplace, A> function1) {
        return (Function1<BlockFilter, A>)ConditionReplace$.MODULE$.andThen((Function1)function1);
    }
    
    public static <A> Function1<A, ConditionReplace> compose(final Function1<A, BlockFilter> function1) {
        return (Function1<A, ConditionReplace>)ConditionReplace$.MODULE$.compose((Function1)function1);
    }
    
    public BlockFilter blocks() {
        return this.blocks;
    }
    
    @Override
    public boolean isValidLocation(final World world, final BlockPos pos) {
        return this.blocks().matches(world, pos);
    }
    
    @Override
    public String getDescription() {
        return new StringBuilder().append((Object)"Replacing ").append((Object)this.blocks().getDescription()).toString();
    }
    
    public ConditionReplace copy(final BlockFilter blocks) {
        return new ConditionReplace(blocks);
    }
    
    public BlockFilter copy$default$1() {
        return this.blocks();
    }
    
    public String productPrefix() {
        return "ConditionReplace";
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
        return x$1 instanceof ConditionReplace;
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
            if (x$1 instanceof ConditionReplace) {
                final ConditionReplace conditionReplace = (ConditionReplace)x$1;
                final BlockFilter blocks = this.blocks();
                final BlockFilter blocks2 = conditionReplace.blocks();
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
                        if (conditionReplace.canEqual(this)) {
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
    
    public ConditionReplace(final BlockFilter blocks) {
        this.blocks = blocks;
        Product$class.$init$((Product)this);
    }
}
