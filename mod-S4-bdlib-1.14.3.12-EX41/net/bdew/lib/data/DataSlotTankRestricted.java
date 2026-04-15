// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.Product$class;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import scala.runtime.BoxesRunTime;
import net.minecraftforge.fluids.FluidStack;
import scala.Function1;
import scala.Tuple6;
import scala.Option;
import net.minecraftforge.fluids.Fluid;
import net.bdew.lib.data.base.DataSlotContainerTicking;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;

@ScalaSignature(bytes = "\u0006\u0001\u0005%h\u0001B\u0001\u0003\u0001.\u0011a\u0003R1uCNcw\u000e\u001e+b].\u0014Vm\u001d;sS\u000e$X\r\u001a\u0006\u0003\u0007\u0011\tA\u0001Z1uC*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0019B\u0001\u0001\u0007\u0011-A\u0011QBD\u0007\u0002\u0005%\u0011qB\u0001\u0002\u0011\t\u0006$\u0018m\u00157piR\u000bgn\u001b\"bg\u0016\u0004\"!\u0005\u000b\u000e\u0003IQ\u0011aE\u0001\u0006g\u000e\fG.Y\u0005\u0003+I\u0011q\u0001\u0015:pIV\u001cG\u000f\u0005\u0002\u0012/%\u0011\u0001D\u0005\u0002\r'\u0016\u0014\u0018.\u00197ju\u0006\u0014G.\u001a\u0005\t5\u0001\u0011)\u001a!C\u00017\u0005!a.Y7f+\u0005a\u0002CA\u000f!\u001d\t\tb$\u0003\u0002 %\u00051\u0001K]3eK\u001aL!!\t\u0012\u0003\rM#(/\u001b8h\u0015\ty\"\u0003\u0003\u0005%\u0001\tE\t\u0015!\u0003\u001d\u0003\u0015q\u0017-\\3!\u0011!1\u0003A!f\u0001\n\u00039\u0013A\u00029be\u0016tG/F\u0001)!\tIC&D\u0001+\u0015\tY#!\u0001\u0003cCN,\u0017BA\u0017+\u0005a!\u0015\r^1TY>$8i\u001c8uC&tWM\u001d+jG.Lgn\u001a\u0005\t_\u0001\u0011\t\u0012)A\u0005Q\u00059\u0001/\u0019:f]R\u0004\u0003\u0002C\u0019\u0001\u0005#\u0007I\u0011\u0001\u001a\u0002\tML'0Z\u000b\u0002gA\u0011\u0011\u0003N\u0005\u0003kI\u00111!\u00138u\u0011!9\u0004A!a\u0001\n\u0003A\u0014\u0001C:ju\u0016|F%Z9\u0015\u0005eb\u0004CA\t;\u0013\tY$C\u0001\u0003V]&$\bbB\u001f7\u0003\u0003\u0005\raM\u0001\u0004q\u0012\n\u0004\u0002C \u0001\u0005#\u0005\u000b\u0015B\u001a\u0002\u000bML'0\u001a\u0011\t\u0011\u0005\u0003!Q3A\u0005\u0002\t\u000b1BZ5mi\u0016\u0014h\t\\;jIV\t1\t\u0005\u0002E\u00136\tQI\u0003\u0002G\u000f\u00061a\r\\;jINT!\u0001\u0013\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u0011!*\u0012\u0002\u0006\r2,\u0018\u000e\u001a\u0005\t\u0019\u0002\u0011\t\u0012)A\u0005\u0007\u0006aa-\u001b7uKJ4E.^5eA!Aa\n\u0001BK\u0002\u0013\u0005q*A\bdC:4\u0015\u000e\u001c7FqR,'O\\1m+\u0005\u0001\u0006CA\tR\u0013\t\u0011&CA\u0004C_>dW-\u00198\t\u0011Q\u0003!\u0011#Q\u0001\nA\u000b\u0001cY1o\r&dG.\u0012=uKJt\u0017\r\u001c\u0011\t\u0011Y\u0003!Q3A\u0005\u0002=\u000b\u0001cY1o\tJ\f\u0017N\\#yi\u0016\u0014h.\u00197\t\u0011a\u0003!\u0011#Q\u0001\nA\u000b\u0011cY1o\tJ\f\u0017N\\#yi\u0016\u0014h.\u00197!\u0011\u0015Q\u0006\u0001\"\u0001\\\u0003\u0019a\u0014N\\5u}Q9A,\u00180`A\u0006\u0014\u0007CA\u0007\u0001\u0011\u0015Q\u0012\f1\u0001\u001d\u0011\u00151\u0013\f1\u0001)\u0011\u0015\t\u0014\f1\u00014\u0011\u0015\t\u0015\f1\u0001D\u0011\u001dq\u0015\f%AA\u0002ACqAV-\u0011\u0002\u0003\u0007\u0001\u000bC\u0003e\u0001\u0011\u0005S-\u0001\tdC:4\u0015\u000e\u001c7GYVLG\rV=qKR\u0011\u0001K\u001a\u0005\u0006O\u000e\u0004\r\u0001[\u0001\u0006M2,\u0018\u000e\u001a\t\u0003\t&L!A[#\u0003\u0015\u0019cW/\u001b3Ti\u0006\u001c7\u000eC\u0003m\u0001\u0011\u0005Q.\u0001\u0007gS2d\u0017J\u001c;fe:\fG\u000eF\u00024]BDQa\\6A\u0002M\na!Y7pk:$\b\"B9l\u0001\u0004\u0001\u0016A\u00023p\r&dG\u000eC\u0004t\u0001\u0005\u0005I\u0011\u0001;\u0002\t\r|\u0007/\u001f\u000b\b9V4x\u000f_={\u0011\u001dQ\"\u000f%AA\u0002qAqA\n:\u0011\u0002\u0003\u0007\u0001\u0006C\u00042eB\u0005\t\u0019A\u001a\t\u000f\u0005\u0013\b\u0013!a\u0001\u0007\"9aJ\u001dI\u0001\u0002\u0004\u0001\u0006b\u0002,s!\u0003\u0005\r\u0001\u0015\u0005\by\u0002\t\n\u0011\"\u0001~\u00039\u0019w\u000e]=%I\u00164\u0017-\u001e7uIE*\u0012A \u0016\u00039}\\#!!\u0001\u0011\t\u0005\r\u0011QB\u0007\u0003\u0003\u000bQA!a\u0002\u0002\n\u0005IQO\\2iK\u000e\\W\r\u001a\u0006\u0004\u0003\u0017\u0011\u0012AC1o]>$\u0018\r^5p]&!\u0011qBA\u0003\u0005E)hn\u00195fG.,GMV1sS\u0006t7-\u001a\u0005\n\u0003'\u0001\u0011\u0013!C\u0001\u0003+\tabY8qs\u0012\"WMZ1vYR$#'\u0006\u0002\u0002\u0018)\u0012\u0001f \u0005\n\u00037\u0001\u0011\u0013!C\u0001\u0003;\tabY8qs\u0012\"WMZ1vYR$3'\u0006\u0002\u0002 )\u00121g \u0005\n\u0003G\u0001\u0011\u0013!C\u0001\u0003K\tabY8qs\u0012\"WMZ1vYR$C'\u0006\u0002\u0002()\u00121i \u0005\n\u0003W\u0001\u0011\u0013!C\u0001\u0003[\tabY8qs\u0012\"WMZ1vYR$S'\u0006\u0002\u00020)\u0012\u0001k \u0005\n\u0003g\u0001\u0011\u0013!C\u0001\u0003[\tabY8qs\u0012\"WMZ1vYR$c\u0007C\u0005\u00028\u0001\t\t\u0011\"\u0011\u0002:\u0005i\u0001O]8ek\u000e$\bK]3gSb,\"!a\u000f\u0011\t\u0005u\u0012qI\u0007\u0003\u0003\u007fQA!!\u0011\u0002D\u0005!A.\u00198h\u0015\t\t)%\u0001\u0003kCZ\f\u0017bA\u0011\u0002@!A\u00111\n\u0001\u0002\u0002\u0013\u0005!'\u0001\u0007qe>$Wo\u0019;Be&$\u0018\u0010C\u0005\u0002P\u0001\t\t\u0011\"\u0001\u0002R\u0005q\u0001O]8ek\u000e$X\t\\3nK:$H\u0003BA*\u00033\u00022!EA+\u0013\r\t9F\u0005\u0002\u0004\u0003:L\b\u0002C\u001f\u0002N\u0005\u0005\t\u0019A\u001a\t\u0013\u0005u\u0003!!A\u0005B\u0005}\u0013a\u00049s_\u0012,8\r^%uKJ\fGo\u001c:\u0016\u0005\u0005\u0005\u0004CBA2\u0003S\n\u0019&\u0004\u0002\u0002f)\u0019\u0011q\r\n\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002l\u0005\u0015$\u0001C%uKJ\fGo\u001c:\t\u0013\u0005=\u0004!!A\u0005\u0002\u0005E\u0014\u0001C2b]\u0016\u000bX/\u00197\u0015\u0007A\u000b\u0019\bC\u0005>\u0003[\n\t\u00111\u0001\u0002T!I\u0011q\u000f\u0001\u0002\u0002\u0013\u0005\u0013\u0011P\u0001\tQ\u0006\u001c\bnQ8eKR\t1\u0007C\u0005\u0002~\u0001\t\t\u0011\"\u0011\u0002\u0000\u0005AAo\\*ue&tw\r\u0006\u0002\u0002<!I\u00111\u0011\u0001\u0002\u0002\u0013\u0005\u0013QQ\u0001\u0007KF,\u0018\r\\:\u0015\u0007A\u000b9\tC\u0005>\u0003\u0003\u000b\t\u00111\u0001\u0002T\u001dI\u00111\u0012\u0002\u0002\u0002#\u0005\u0011QR\u0001\u0017\t\u0006$\u0018m\u00157piR\u000bgn\u001b*fgR\u0014\u0018n\u0019;fIB\u0019Q\"a$\u0007\u0011\u0005\u0011\u0011\u0011!E\u0001\u0003#\u001bR!a$\u0002\u0014Z\u00012\"!&\u0002\u001crA3g\u0011)Q96\u0011\u0011q\u0013\u0006\u0004\u00033\u0013\u0012a\u0002:v]RLW.Z\u0005\u0005\u0003;\u000b9JA\tBEN$(/Y2u\rVt7\r^5p]ZBqAWAH\t\u0003\t\t\u000b\u0006\u0002\u0002\u000e\"Q\u0011QPAH\u0003\u0003%)%a \t\u0015\u0005\u001d\u0016qRA\u0001\n\u0003\u000bI+A\u0003baBd\u0017\u0010F\u0007]\u0003W\u000bi+a,\u00022\u0006M\u0016Q\u0017\u0005\u00075\u0005\u0015\u0006\u0019\u0001\u000f\t\r\u0019\n)\u000b1\u0001)\u0011\u0019\t\u0014Q\u0015a\u0001g!1\u0011)!*A\u0002\rC\u0001BTAS!\u0003\u0005\r\u0001\u0015\u0005\t-\u0006\u0015\u0006\u0013!a\u0001!\"Q\u0011\u0011XAH\u0003\u0003%\t)a/\u0002\u000fUt\u0017\r\u001d9msR!\u0011QXAe!\u0015\t\u0012qXAb\u0013\r\t\tM\u0005\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u0013E\t)\r\b\u00154\u0007B\u0003\u0016bAAd%\t1A+\u001e9mKZB\u0011\"a3\u00028\u0006\u0005\t\u0019\u0001/\u0002\u0007a$\u0003\u0007\u0003\u0006\u0002P\u0006=\u0015\u0013!C\u0001\u0003[\t1\u0004\n7fgNLg.\u001b;%OJ,\u0017\r^3sI\u0011,g-Y;mi\u0012*\u0004BCAj\u0003\u001f\u000b\n\u0011\"\u0001\u0002.\u0005YB\u0005\\3tg&t\u0017\u000e\u001e\u0013he\u0016\fG/\u001a:%I\u00164\u0017-\u001e7uIYB!\"a6\u0002\u0010F\u0005I\u0011AA\u0017\u0003=\t\u0007\u000f\u001d7zI\u0011,g-Y;mi\u0012*\u0004BCAn\u0003\u001f\u000b\n\u0011\"\u0001\u0002.\u0005y\u0011\r\u001d9ms\u0012\"WMZ1vYR$c\u0007\u0003\u0006\u0002`\u0006=\u0015\u0011!C\u0005\u0003C\f1B]3bIJ+7o\u001c7wKR\u0011\u00111\u001d\t\u0005\u0003{\t)/\u0003\u0003\u0002h\u0006}\"AB(cU\u0016\u001cG\u000f")
public class DataSlotTankRestricted extends DataSlotTankBase implements Product, Serializable
{
    private final String name;
    private final DataSlotContainerTicking parent;
    private int size;
    private final Fluid filterFluid;
    private final boolean canFillExternal;
    private final boolean canDrainExternal;
    
    public static boolean apply$default$6() {
        return DataSlotTankRestricted$.MODULE$.apply$default$6();
    }
    
    public static boolean apply$default$5() {
        return DataSlotTankRestricted$.MODULE$.apply$default$5();
    }
    
    public static boolean $lessinit$greater$default$6() {
        return DataSlotTankRestricted$.MODULE$.$lessinit$greater$default$6();
    }
    
    public static boolean $lessinit$greater$default$5() {
        return DataSlotTankRestricted$.MODULE$.$lessinit$greater$default$5();
    }
    
    public static Option<Tuple6<String, DataSlotContainerTicking, Object, Fluid, Object, Object>> unapply(final DataSlotTankRestricted x$0) {
        return DataSlotTankRestricted$.MODULE$.unapply(x$0);
    }
    
    public static DataSlotTankRestricted apply(final String name, final DataSlotContainerTicking parent, final int size, final Fluid filterFluid, final boolean canFillExternal, final boolean canDrainExternal) {
        return DataSlotTankRestricted$.MODULE$.apply(name, parent, size, filterFluid, canFillExternal, canDrainExternal);
    }
    
    public static Function1<Tuple6<String, DataSlotContainerTicking, Object, Fluid, Object, Object>, DataSlotTankRestricted> tupled() {
        return (Function1<Tuple6<String, DataSlotContainerTicking, Object, Fluid, Object, Object>, DataSlotTankRestricted>)DataSlotTankRestricted$.MODULE$.tupled();
    }
    
    public static Function1 curried() {
        return DataSlotTankRestricted$.MODULE$.curried();
    }
    
    public String name() {
        return this.name;
    }
    
    public DataSlotContainerTicking parent() {
        return this.parent;
    }
    
    public int size() {
        return this.size;
    }
    
    public void size_$eq(final int x$1) {
        this.size = x$1;
    }
    
    public Fluid filterFluid() {
        return this.filterFluid;
    }
    
    public boolean canFillExternal() {
        return this.canFillExternal;
    }
    
    public boolean canDrainExternal() {
        return this.canDrainExternal;
    }
    
    public boolean canFillFluidType(final FluidStack fluid) {
        if (this.canFill && fluid != null) {
            final Fluid fluid2 = fluid.getFluid();
            final Fluid filterFluid = this.filterFluid();
            if (fluid2 == null) {
                if (filterFluid != null) {
                    return false;
                }
            }
            else if (!fluid2.equals(filterFluid)) {
                return false;
            }
            return true;
        }
        return false;
    }
    
    public int fillInternal(final int amount, final boolean doFill) {
        return super.fillInternal(new FluidStack(this.filterFluid(), amount), doFill);
    }
    
    public DataSlotTankRestricted copy(final String name, final DataSlotContainerTicking parent, final int size, final Fluid filterFluid, final boolean canFillExternal, final boolean canDrainExternal) {
        return new DataSlotTankRestricted(name, parent, size, filterFluid, canFillExternal, canDrainExternal);
    }
    
    public String copy$default$1() {
        return this.name();
    }
    
    public DataSlotContainerTicking copy$default$2() {
        return this.parent();
    }
    
    public int copy$default$3() {
        return this.size();
    }
    
    public Fluid copy$default$4() {
        return this.filterFluid();
    }
    
    public boolean copy$default$5() {
        return this.canFillExternal();
    }
    
    public boolean copy$default$6() {
        return this.canDrainExternal();
    }
    
    public String productPrefix() {
        return "DataSlotTankRestricted";
    }
    
    public int productArity() {
        return 6;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 5 -> BoxesRunTime.boxToBoolean(this.canDrainExternal());
            case 4 -> BoxesRunTime.boxToBoolean(this.canFillExternal());
            case 3 -> this.filterFluid();
            case 2 -> BoxesRunTime.boxToInteger(this.size());
            case 1 -> this.parent();
            case 0 -> this.name();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof DataSlotTankRestricted;
    }
    
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.name())), Statics.anyHash((Object)this.parent())), this.size()), Statics.anyHash((Object)this.filterFluid())), this.canFillExternal() ? 1231 : 1237), this.canDrainExternal() ? 1231 : 1237), 6);
    }
    
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof DataSlotTankRestricted) {
                final DataSlotTankRestricted dataSlotTankRestricted = (DataSlotTankRestricted)x$1;
                final String name = this.name();
                final String name2 = dataSlotTankRestricted.name();
                boolean b = false;
                Label_0177: {
                    Label_0176: {
                        if (name == null) {
                            if (name2 != null) {
                                break Label_0176;
                            }
                        }
                        else if (!name.equals(name2)) {
                            break Label_0176;
                        }
                        final DataSlotContainerTicking parent = this.parent();
                        final DataSlotContainerTicking parent2 = dataSlotTankRestricted.parent();
                        if (parent == null) {
                            if (parent2 != null) {
                                break Label_0176;
                            }
                        }
                        else if (!parent.equals(parent2)) {
                            break Label_0176;
                        }
                        if (this.size() == dataSlotTankRestricted.size()) {
                            final Fluid filterFluid = this.filterFluid();
                            final Fluid filterFluid2 = dataSlotTankRestricted.filterFluid();
                            if (filterFluid == null) {
                                if (filterFluid2 != null) {
                                    break Label_0176;
                                }
                            }
                            else if (!filterFluid.equals(filterFluid2)) {
                                break Label_0176;
                            }
                            if (this.canFillExternal() == dataSlotTankRestricted.canFillExternal() && this.canDrainExternal() == dataSlotTankRestricted.canDrainExternal() && dataSlotTankRestricted.canEqual(this)) {
                                b = true;
                                break Label_0177;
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
    
    public DataSlotTankRestricted(final String name, final DataSlotContainerTicking parent, final int size, final Fluid filterFluid, final boolean canFillExternal, final boolean canDrainExternal) {
        this.name = name;
        this.parent = parent;
        this.size = size;
        this.filterFluid = filterFluid;
        this.canFillExternal = canFillExternal;
        this.canDrainExternal = canDrainExternal;
        super(size);
        Product$class.$init$((Product)this);
        super.canFill = canFillExternal;
        super.canDrain = canDrainExternal;
    }
}
