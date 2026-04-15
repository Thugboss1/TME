// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile;

import scala.Product$class;
import scala.runtime.Statics;
import scala.runtime.ScalaRunTime$;
import scala.collection.Iterator;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import scala.collection.Seq;
import scala.math.Ordering;
import scala.runtime.BoxesRunTime;
import net.bdew.lib.Misc$;
import net.minecraftforge.fluids.FluidTankInfo;
import net.minecraftforge.fluids.FluidStack;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$;
import scala.Predef$;
import scala.runtime.RichDouble$;
import scala.Tuple3;
import scala.Option;
import scala.math.Numeric;
import net.bdew.lib.data.mixins.DataSlotNumeric;
import net.minecraftforge.fluids.Fluid;
import scala.reflect.ScalaSignature;
import scala.Serializable;
import scala.Product;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.IFluidTank;

@ScalaSignature(bytes = "\u0006\u0001\tEb\u0001B\u0001\u0003\u0001.\u0011A\u0002V1oW\u0016kW\u000f\\1u_JT!a\u0001\u0003\u0002\tQLG.\u001a\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0016\u00051\t5C\u0002\u0001\u000e+u\u0019\u0013\u0006\u0005\u0002\u000f'5\tqB\u0003\u0002\u0011#\u0005!A.\u00198h\u0015\u0005\u0011\u0012\u0001\u00026bm\u0006L!\u0001F\b\u0003\r=\u0013'.Z2u!\t12$D\u0001\u0018\u0015\tA\u0012$\u0001\u0004gYVLGm\u001d\u0006\u00035!\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0002\u001d/\tQ\u0011J\u00127vS\u0012$\u0016M\\6\u0011\u0005y\tS\"A\u0010\u000b\u0005\u0001:\u0012AC2ba\u0006\u0014\u0017\u000e\\5us&\u0011!e\b\u0002\u000e\u0013\u001acW/\u001b3IC:$G.\u001a:\u0011\u0005\u0011:S\"A\u0013\u000b\u0003\u0019\nQa]2bY\u0006L!\u0001K\u0013\u0003\u000fA\u0013x\u000eZ;diB\u0011AEK\u0005\u0003W\u0015\u0012AbU3sS\u0006d\u0017N_1cY\u0016D\u0001\"\f\u0001\u0003\u0016\u0004%\tAL\u0001\u0006M2,\u0018\u000eZ\u000b\u0002_A\u0011a\u0003M\u0005\u0003c]\u0011QA\u00127vS\u0012D\u0001b\r\u0001\u0003\u0012\u0003\u0006IaL\u0001\u0007M2,\u0018\u000e\u001a\u0011\t\u0011U\u0002!Q3A\u0005\u0002Y\n!\u0001Z:\u0016\u0003]\u00022\u0001O\u001f@\u001b\u0005I$B\u0001\u001e<\u0003\u0019i\u0017\u000e_5og*\u0011A\bB\u0001\u0005I\u0006$\u0018-\u0003\u0002?s\tyA)\u0019;b'2|GOT;nKJL7\r\u0005\u0002A\u00032\u0001A!\u0002\"\u0001\u0005\u0004\u0019%!\u0001+\u0012\u0005\u0011;\u0005C\u0001\u0013F\u0013\t1UEA\u0004O_RD\u0017N\\4\u0011\u0005\u0011B\u0015BA%&\u0005\r\te.\u001f\u0005\t\u0017\u0002\u0011\t\u0012)A\u0005o\u0005\u0019Am\u001d\u0011\t\u00115\u0003!Q3A\u0005\u00029\u000b\u0001bY1qC\u000eLG/_\u000b\u0002\u001fB\u0011A\u0005U\u0005\u0003#\u0016\u00121!\u00138u\u0011!\u0019\u0006A!E!\u0002\u0013y\u0015!C2ba\u0006\u001c\u0017\u000e^=!\u0011!)\u0006AaA!\u0002\u00171\u0016AC3wS\u0012,gnY3%cA\u0019qkX \u000f\u0005akfBA-]\u001b\u0005Q&BA.\u000b\u0003\u0019a$o\\8u}%\ta%\u0003\u0002_K\u00059\u0001/Y2lC\u001e,\u0017B\u00011b\u0005\u001dqU/\\3sS\u000eT!AX\u0013\t\u000b\r\u0004A\u0011\u00013\u0002\rqJg.\u001b;?)\u0011)\u0017N[6\u0015\u0005\u0019D\u0007cA4\u0001\u007f5\t!\u0001C\u0003VE\u0002\u000fa\u000bC\u0003.E\u0002\u0007q\u0006C\u00036E\u0002\u0007q\u0007C\u0003NE\u0002\u0007q\nC\u0004n\u0001\t\u0007I\u0011\u00018\u0002\u00079,X.F\u0001W\u0011\u0019\u0001\b\u0001)A\u0005-\u0006!a.^7!\u0011\u0015\u0011\b\u0001\"\u0011t\u000399W\r\u001e$mk&$\u0017)\\8v]R$\u0012a\u0014\u0005\u0006k\u0002!\te]\u0001\fO\u0016$8)\u00199bG&$\u0018\u0010C\u0003x\u0001\u0011\u0005\u00030\u0001\u0005hKR4E.^5e)\u0005I\bC\u0001\f{\u0013\tYxC\u0001\u0006GYVLGm\u0015;bG.DQ! \u0001\u0005By\fqaZ3u\u0013:4w\u000eF\u0001\u0000!\r1\u0012\u0011A\u0005\u0004\u0003\u00079\"!\u0004$mk&$G+\u00198l\u0013:4w\u000eC\u0004\u0002\b\u0001!\t%!\u0003\u0002\u000b\u0011\u0014\u0018-\u001b8\u0015\u000be\fY!a\u0004\t\u000f\u00055\u0011Q\u0001a\u0001\u001f\u0006AQ.\u0019=Ee\u0006Lg\u000e\u0003\u0005\u0002\u0012\u0005\u0015\u0001\u0019AA\n\u0003\u001d!w\u000e\u0012:bS:\u00042\u0001JA\u000b\u0013\r\t9\"\n\u0002\b\u0005>|G.Z1o\u0011\u001d\tY\u0002\u0001C!\u0003;\tAAZ5mYR)q*a\b\u0002$!9\u0011\u0011EA\r\u0001\u0004I\u0018\u0001\u0003:fg>,(oY3\t\u0011\u0005\u0015\u0012\u0011\u0004a\u0001\u0003'\ta\u0001Z8GS2d\u0007bBA\u0004\u0001\u0011\u0005\u0013\u0011\u0006\u000b\u0006s\u0006-\u0012Q\u0006\u0005\b\u0003C\t9\u00031\u0001z\u0011!\t\t\"a\nA\u0002\u0005M\u0001bBA\u0019\u0001\u0011\u0005\u00131G\u0001\u0012O\u0016$H+\u00198l!J|\u0007/\u001a:uS\u0016\u001cHCAA\u001b!\u0015!\u0013qGA\u001e\u0013\r\tI$\n\u0002\u0006\u0003J\u0014\u0018-\u001f\t\u0004=\u0005u\u0012bAA ?\t!\u0012J\u00127vS\u0012$\u0016M\\6Qe>\u0004XM\u001d;jKND\u0011\"a\u0011\u0001\u0003\u0003%\t!!\u0012\u0002\t\r|\u0007/_\u000b\u0005\u0003\u000f\ny\u0005\u0006\u0005\u0002J\u0005U\u0013qKA.)\u0011\tY%!\u0015\u0011\t\u001d\u0004\u0011Q\n\t\u0004\u0001\u0006=CA\u0002\"\u0002B\t\u00071\tC\u0004V\u0003\u0003\u0002\u001d!a\u0015\u0011\t]{\u0016Q\n\u0005\t[\u0005\u0005\u0003\u0013!a\u0001_!IQ'!\u0011\u0011\u0002\u0003\u0007\u0011\u0011\f\t\u0005qu\ni\u0005\u0003\u0005N\u0003\u0003\u0002\n\u00111\u0001P\u0011%\ty\u0006AI\u0001\n\u0003\t\t'\u0001\bd_BLH\u0005Z3gCVdG\u000fJ\u0019\u0016\t\u0005\r\u0014\u0011P\u000b\u0003\u0003KR3aLA4W\t\tI\u0007\u0005\u0003\u0002l\u0005UTBAA7\u0015\u0011\ty'!\u001d\u0002\u0013Ut7\r[3dW\u0016$'bAA:K\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\t\u0005]\u0014Q\u000e\u0002\u0012k:\u001c\u0007.Z2lK\u00124\u0016M]5b]\u000e,GA\u0002\"\u0002^\t\u00071\tC\u0005\u0002~\u0001\t\n\u0011\"\u0001\u0002\u0000\u0005q1m\u001c9zI\u0011,g-Y;mi\u0012\u0012T\u0003BAA\u0003\u000b+\"!a!+\u0007]\n9\u0007\u0002\u0004C\u0003w\u0012\ra\u0011\u0005\n\u0003\u0013\u0003\u0011\u0013!C\u0001\u0003\u0017\u000babY8qs\u0012\"WMZ1vYR$3'\u0006\u0003\u0002\u000e\u0006EUCAAHU\ry\u0015q\r\u0003\u0007\u0005\u0006\u001d%\u0019A\"\t\u0013\u0005U\u0005!!A\u0005B\u0005]\u0015!\u00049s_\u0012,8\r\u001e)sK\u001aL\u00070\u0006\u0002\u0002\u001aB\u0019a\"a'\n\u0007\u0005uuB\u0001\u0004TiJLgn\u001a\u0005\t\u0003C\u0003\u0011\u0011!C\u0001\u001d\u0006a\u0001O]8ek\u000e$\u0018I]5us\"I\u0011Q\u0015\u0001\u0002\u0002\u0013\u0005\u0011qU\u0001\u000faJ|G-^2u\u000b2,W.\u001a8u)\r9\u0015\u0011\u0016\u0005\n\u0003W\u000b\u0019+!AA\u0002=\u000b1\u0001\u001f\u00132\u0011%\ty\u000bAA\u0001\n\u0003\n\t,A\bqe>$Wo\u0019;Ji\u0016\u0014\u0018\r^8s+\t\t\u0019\fE\u0003\u00026\u0006mv)\u0004\u0002\u00028*\u0019\u0011\u0011X\u0013\u0002\u0015\r|G\u000e\\3di&|g.\u0003\u0003\u0002>\u0006]&\u0001C%uKJ\fGo\u001c:\t\u0013\u0005\u0005\u0007!!A\u0005\u0002\u0005\r\u0017\u0001C2b]\u0016\u000bX/\u00197\u0015\t\u0005M\u0011Q\u0019\u0005\n\u0003W\u000by,!AA\u0002\u001dC\u0001\"!3\u0001\u0003\u0003%\te]\u0001\tQ\u0006\u001c\bnQ8eK\"I\u0011Q\u001a\u0001\u0002\u0002\u0013\u0005\u0013qZ\u0001\ti>\u001cFO]5oOR\u0011\u0011\u0011\u0014\u0005\n\u0003'\u0004\u0011\u0011!C!\u0003+\fa!Z9vC2\u001cH\u0003BA\n\u0003/D\u0011\"a+\u0002R\u0006\u0005\t\u0019A$\b\u0013\u0005m'!!A\t\u0002\u0005u\u0017\u0001\u0004+b].,U.\u001e7bi>\u0014\bcA4\u0002`\u001aA\u0011AAA\u0001\u0012\u0003\t\toE\u0003\u0002`\u0006\r\u0018\u0006E\u0002%\u0003KL1!a:&\u0005\u0019\te.\u001f*fM\"91-a8\u0005\u0002\u0005-HCAAo\u0011)\ti-a8\u0002\u0002\u0013\u0015\u0013q\u001a\u0005\u000b\u0003c\fy.!A\u0005\u0002\u0006M\u0018!B1qa2LX\u0003BA{\u0003{$\u0002\"a>\u0003\u0004\t\u0015!\u0011\u0002\u000b\u0005\u0003s\fy\u0010\u0005\u0003h\u0001\u0005m\bc\u0001!\u0002~\u00121!)a<C\u0002\rCq!VAx\u0001\b\u0011\t\u0001\u0005\u0003X?\u0006m\bBB\u0017\u0002p\u0002\u0007q\u0006C\u00046\u0003_\u0004\rAa\u0002\u0011\taj\u00141 \u0005\u0007\u001b\u0006=\b\u0019A(\t\u0015\t5\u0011q\\A\u0001\n\u0003\u0013y!A\u0004v]\u0006\u0004\b\u000f\\=\u0016\t\tE!1\u0005\u000b\u0005\u0005'\u0011)\u0003E\u0003%\u0005+\u0011I\"C\u0002\u0003\u0018\u0015\u0012aa\u00149uS>t\u0007c\u0002\u0013\u0003\u001c=\u0012ybT\u0005\u0004\u0005;)#A\u0002+va2,7\u0007\u0005\u00039{\t\u0005\u0002c\u0001!\u0003$\u00111!Ia\u0003C\u0002\rC!Ba\n\u0003\f\u0005\u0005\t\u0019\u0001B\u0015\u0003\rAH\u0005\r\t\u0005O\u0002\u0011\t\u0003\u0003\u0006\u0003.\u0005}\u0017\u0011!C\u0005\u0005_\t1B]3bIJ+7o\u001c7wKR\tQ\u0002")
public class TankEmulator<T> implements IFluidTank, IFluidHandler, Product, Serializable
{
    private final Fluid fluid;
    private final DataSlotNumeric<T> ds;
    private final int capacity;
    private final Numeric<T> num;
    
    public static <T> Option<Tuple3<Fluid, DataSlotNumeric<T>, Object>> unapply(final TankEmulator<T> x$0) {
        return TankEmulator$.MODULE$.unapply(x$0);
    }
    
    public static <T> TankEmulator<T> apply(final Fluid fluid, final DataSlotNumeric<T> ds, final int capacity, final Numeric<T> evidence$1) {
        return TankEmulator$.MODULE$.apply(fluid, ds, capacity, evidence$1);
    }
    
    public Fluid fluid() {
        return this.fluid;
    }
    
    public DataSlotNumeric<T> ds() {
        return this.ds;
    }
    
    public int capacity() {
        return this.capacity;
    }
    
    public Numeric<T> num() {
        return this.num;
    }
    
    public int getFluidAmount() {
        return (int)RichDouble$.MODULE$.floor$extension(Predef$.MODULE$.doubleWrapper(this.num().toDouble((Object)DataSlotVal$.MODULE$.slot2val(this.ds()))));
    }
    
    public int getCapacity() {
        return this.capacity();
    }
    
    public FluidStack getFluid() {
        return (this.getFluidAmount() > 0) ? new FluidStack(this.fluid(), this.getFluidAmount()) : null;
    }
    
    public FluidTankInfo getInfo() {
        return new FluidTankInfo((IFluidTank)this);
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        final int canDrain = BoxesRunTime.unboxToInt((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToInteger(maxDrain), BoxesRunTime.boxToInteger(0), BoxesRunTime.boxToInteger(this.getFluidAmount()), (scala.math.Ordering<Integer>)Ordering.Ordering$Int$.MODULE$));
        FluidStack fluidStack;
        if (canDrain > 0) {
            if (doDrain) {
                this.ds().$minus$eq(canDrain);
            }
            fluidStack = new FluidStack(this.fluid(), canDrain);
        }
        else {
            fluidStack = null;
        }
        return fluidStack;
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        if (resource != null) {
            final Fluid fluid = resource.getFluid();
            final Fluid fluid2 = this.fluid();
            if (fluid == null) {
                if (fluid2 != null) {
                    return 0;
                }
            }
            else if (!fluid.equals(fluid2)) {
                return 0;
            }
            if (resource.amount > 0) {
                final int canFill = BoxesRunTime.unboxToInt(Misc$.MODULE$.min((scala.collection.Seq<Object>)Predef$.MODULE$.wrapIntArray(new int[] { resource.amount, this.getCapacity() - this.getFluidAmount() }), (scala.math.Ordering<Object>)Ordering.Ordering$Int$.MODULE$));
                if (doFill) {
                    this.ds().$plus$eq(canFill);
                }
                return canFill;
            }
        }
        return 0;
    }
    
    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
        if (resource != null) {
            final Fluid fluid = resource.getFluid();
            final Fluid fluid2 = this.fluid();
            if (fluid == null) {
                if (fluid2 != null) {
                    return null;
                }
            }
            else if (!fluid.equals(fluid2)) {
                return null;
            }
            return this.drain(resource.amount, doDrain);
        }
        return null;
    }
    
    public IFluidTankProperties[] getTankProperties() {
        return new IFluidTankProperties[] { (IFluidTankProperties)new TankEmulator$$anon.TankEmulator$$anon$1(this) };
    }
    
    public <T> TankEmulator<T> copy(final Fluid fluid, final DataSlotNumeric<T> ds, final int capacity, final Numeric<T> evidence$1) {
        return new TankEmulator<T>(fluid, ds, capacity, evidence$1);
    }
    
    public <T> Fluid copy$default$1() {
        return this.fluid();
    }
    
    public <T> DataSlotNumeric<T> copy$default$2() {
        return this.ds();
    }
    
    public <T> int copy$default$3() {
        return this.capacity();
    }
    
    public String productPrefix() {
        return "TankEmulator";
    }
    
    public int productArity() {
        return 3;
    }
    
    public Object productElement(final int x$1) {
        return switch (x$1) {
            default -> throw new IndexOutOfBoundsException(BoxesRunTime.boxToInteger(x$1).toString());
            case 2 -> BoxesRunTime.boxToInteger(this.capacity());
            case 1 -> this.ds();
            case 0 -> this.fluid();
        };
    }
    
    public Iterator<Object> productIterator() {
        return (Iterator<Object>)ScalaRunTime$.MODULE$.typedProductIterator((Product)this);
    }
    
    public boolean canEqual(final Object x$1) {
        return x$1 instanceof TankEmulator;
    }
    
    @Override
    public int hashCode() {
        return Statics.finalizeHash(Statics.mix(Statics.mix(Statics.mix(-889275714, Statics.anyHash((Object)this.fluid())), Statics.anyHash((Object)this.ds())), this.capacity()), 3);
    }
    
    @Override
    public String toString() {
        return ScalaRunTime$.MODULE$._toString((Product)this);
    }
    
    @Override
    public boolean equals(final Object x$1) {
        if (this != x$1) {
            if (x$1 instanceof TankEmulator) {
                final TankEmulator tankEmulator = (TankEmulator)x$1;
                final Fluid fluid = this.fluid();
                final Fluid fluid2 = tankEmulator.fluid();
                boolean b = false;
                Label_0121: {
                    Label_0120: {
                        if (fluid == null) {
                            if (fluid2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!fluid.equals(fluid2)) {
                            break Label_0120;
                        }
                        final DataSlotNumeric<T> ds = this.ds();
                        final DataSlotNumeric ds2 = tankEmulator.ds();
                        if (ds == null) {
                            if (ds2 != null) {
                                break Label_0120;
                            }
                        }
                        else if (!ds.equals(ds2)) {
                            break Label_0120;
                        }
                        if (this.capacity() == tankEmulator.capacity() && tankEmulator.canEqual(this)) {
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
    
    public TankEmulator(final Fluid fluid, final DataSlotNumeric<T> ds, final int capacity, final Numeric<T> evidence$1) {
        this.fluid = fluid;
        this.ds = ds;
        this.capacity = capacity;
        Product$class.$init$((Product)this);
        this.num = (Numeric<T>)Predef$.MODULE$.implicitly((Object)evidence$1);
    }
}
