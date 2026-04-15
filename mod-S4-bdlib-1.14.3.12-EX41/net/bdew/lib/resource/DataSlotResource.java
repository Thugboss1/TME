// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import net.bdew.lib.data.base.UpdateKind$;
import net.minecraft.nbt.NBTBase;
import scala.None$;
import net.minecraft.nbt.NBTTagCompound;
import scala.runtime.RichDouble$;
import scala.runtime.DoubleRef;
import scala.math.Ordering;
import net.bdew.lib.Misc$;
import scala.collection.Seq;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.runtime.TraitSetter;
import scala.Predef$;
import scala.runtime.BoxedUnit;
import scala.Some;
import scala.runtime.BoxesRunTime;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.Option;
import scala.Function1;
import net.bdew.lib.data.base.DataSlotContainer;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.DataSlot;

@ScalaSignature(bytes = "\u0006\u0001\t-b\u0001B\u0001\u0003\u0001-\u0011\u0001\u0003R1uCNcw\u000e\u001e*fg>,(oY3\u000b\u0005\r!\u0011\u0001\u0003:fg>,(oY3\u000b\u0005\u00151\u0011a\u00017jE*\u0011q\u0001C\u0001\u0005E\u0012,wOC\u0001\n\u0003\rqW\r^\u0002\u0001'\r\u0001AB\u0005\t\u0003\u001bAi\u0011A\u0004\u0006\u0002\u001f\u0005)1oY1mC&\u0011\u0011C\u0004\u0002\u0007\u0003:L(+\u001a4\u0011\u0005MAR\"\u0001\u000b\u000b\u0005U1\u0012\u0001\u00022bg\u0016T!a\u0006\u0003\u0002\t\u0011\fG/Y\u0005\u00033Q\u0011\u0001\u0002R1uCNcw\u000e\u001e\u0005\t7\u0001\u0011)\u0019!C\u00019\u0005!a.Y7f+\u0005i\u0002C\u0001\u0010\"\u001d\tiq$\u0003\u0002!\u001d\u00051\u0001K]3eK\u001aL!AI\u0012\u0003\rM#(/\u001b8h\u0015\t\u0001c\u0002\u0003\u0005&\u0001\t\u0005\t\u0015!\u0003\u001e\u0003\u0015q\u0017-\\3!\u0011!9\u0003A!b\u0001\n\u0003A\u0013A\u00029be\u0016tG/F\u0001*!\t\u0019\"&\u0003\u0002,)\t\tB)\u0019;b'2|GoQ8oi\u0006Lg.\u001a:\t\u00115\u0002!\u0011!Q\u0001\n%\nq\u0001]1sK:$\b\u0005\u0003\u00050\u0001\t\u0005\t\u0015!\u00031\u00031Ig.\u001b;DCB\f7-\u001b;z!\ti\u0011'\u0003\u00023\u001d\t\u0019\u0011J\u001c;\t\u0011Q\u0002!\u0011!Q\u0001\nU\nqbY1o\r&dG.\u0012=uKJt\u0017\r\u001c\t\u0003\u001bYJ!a\u000e\b\u0003\u000f\t{w\u000e\\3b]\"A\u0011\b\u0001B\u0001B\u0003%Q'\u0001\tdC:$%/Y5o\u000bb$XM\u001d8bY\"A1\b\u0001B\u0001B\u0003%A(A\u0005dC:\f5mY3qiB!Q\"P 6\u0013\tqdBA\u0005Gk:\u001cG/[8ocA\u0011\u0001)Q\u0007\u0002\u0005%\u0011!I\u0001\u0002\r%\u0016\u001cx.\u001e:dK.Kg\u000e\u001a\u0005\u0006\t\u0002!\t!R\u0001\u0007y%t\u0017\u000e\u001e \u0015\u000f\u0019;\u0005*\u0013&L\u0019B\u0011\u0001\t\u0001\u0005\u00067\r\u0003\r!\b\u0005\u0006O\r\u0003\r!\u000b\u0005\u0006_\r\u0003\r\u0001\r\u0005\bi\r\u0003\n\u00111\u00016\u0011\u001dI4\t%AA\u0002UBqaO\"\u0011\u0002\u0003\u0007A\bC\u0004\u0004\u0001\u0001\u0007I\u0011\u0001(\u0016\u0003=\u00032!\u0004)S\u0013\t\tfB\u0001\u0004PaRLwN\u001c\t\u0003\u0001NK!\u0001\u0016\u0002\u0003\u0011I+7o\\;sG\u0016DqA\u0016\u0001A\u0002\u0013\u0005q+\u0001\u0007sKN|WO]2f?\u0012*\u0017\u000f\u0006\u0002Y7B\u0011Q\"W\u0005\u00035:\u0011A!\u00168ji\"9A,VA\u0001\u0002\u0004y\u0015a\u0001=%c!1a\f\u0001Q!\n=\u000b\u0011B]3t_V\u00148-\u001a\u0011\t\u000f\u0001\u0004\u0001\u0019!C\u0001C\u0006A1-\u00199bG&$\u00180F\u00011\u0011\u001d\u0019\u0007\u00011A\u0005\u0002\u0011\fAbY1qC\u000eLG/_0%KF$\"\u0001W3\t\u000fq\u0013\u0017\u0011!a\u0001a!1q\r\u0001Q!\nA\n\u0011bY1qC\u000eLG/\u001f\u0011\t\u000f%\u0004!\u0019!C\u0001U\u0006A2/\u001a8e\u0007\u0006\u0004\u0018mY5us>sW\u000b\u001d3bi\u0016\\\u0015N\u001c3\u0016\u0003-\u00042\u0001\\9t\u001b\u0005i'B\u00018p\u0003%IW.\\;uC\ndWM\u0003\u0002q\u001d\u0005Q1m\u001c7mK\u000e$\u0018n\u001c8\n\u0005Il'aA*fiB\u0011Ao\u001e\b\u0003'UL!A\u001e\u000b\u0002\u0015U\u0003H-\u0019;f\u0017&tG-\u0003\u0002ys\n)a+\u00197vK&\u0011!P\u0004\u0002\f\u000b:,X.\u001a:bi&|g\u000e\u0003\u0004}\u0001\u0001\u0006Ia[\u0001\u001ag\u0016tGmQ1qC\u000eLG/_(o+B$\u0017\r^3LS:$\u0007\u0005C\u0003\u007f\u0001\u0011\u0005q0\u0001\u000bhKR,eMZ3di&4XmQ1qC\u000eLG/_\u000b\u0003\u0003\u0003\u00012!DA\u0002\u0013\r\t)A\u0004\u0002\u0007\t>,(\r\\3\t\u000f\u0005%\u0001\u0001\"\u0001\u0002\f\u0005aa-\u001b7m\u0013:$XM\u001d8bYRA\u0011\u0011AA\u0007\u0003#\t)\u0002C\u0004\u0002\u0010\u0005\u001d\u0001\u0019\u0001*\u0002\u0007I,7\u000fC\u0004\u0002\u0014\u0005\u001d\u0001\u0019A\u001b\u0002\u0013=tG.\u001f*pk:$\u0007bBA\f\u0003\u000f\u0001\r!N\u0001\u0007I>4\u0015\u000e\u001c7\t\u000f\u0005m\u0001\u0001\"\u0001\u0002\u001e\u0005iAM]1j]&sG/\u001a:oC2$raTA\u0010\u0003G\t)\u0003\u0003\u0005\u0002\"\u0005e\u0001\u0019AA\u0001\u0003!i\u0017\r\u001f#sC&t\u0007bBA\n\u00033\u0001\r!\u000e\u0005\b\u0003O\tI\u00021\u00016\u0003\u001d!w\u000e\u0012:bS:<q!a\u000b\u0001\u0011\u0003\ti#\u0001\u0007gYVLG\rS1oI2,'\u000f\u0005\u0003\u00020\u0005ER\"\u0001\u0001\u0007\u000f\u0005M\u0002\u0001#\u0001\u00026\taa\r\\;jI\"\u000bg\u000e\u001a7feN1\u0011\u0011GA\u001c\u0003\u000f\u0002B!!\u000f\u0002D5\u0011\u00111\b\u0006\u0005\u0003{\ty$\u0001\u0003mC:<'BAA!\u0003\u0011Q\u0017M^1\n\t\u0005\u0015\u00131\b\u0002\u0007\u001f\nTWm\u0019;\u0011\t\u0005%\u0013qK\u0007\u0003\u0003\u0017RA!!\u0014\u0002P\u0005Q1-\u00199bE&d\u0017\u000e^=\u000b\t\u0005E\u00131K\u0001\u0007M2,\u0018\u000eZ:\u000b\u0007\u0005U\u0003\"\u0001\bnS:,7M]1gi\u001a|'oZ3\n\t\u0005e\u00131\n\u0002\u000e\u0013\u001acW/\u001b3IC:$G.\u001a:\t\u000f\u0011\u000b\t\u0004\"\u0001\u0002^Q\u0011\u0011QF\u0004\t\u0003C\n\t\u0004#\u0001\u0002d\u0005qA/\u00198l!J|\u0007/\u001a:uS\u0016\u001c\b\u0003BA3\u0003Oj!!!\r\u0007\u0011\u0005%\u0014\u0011\u0007E\u0001\u0003W\u0012a\u0002^1oWB\u0013x\u000e]3si&,7o\u0005\u0004\u0002h\u0005]\u0012Q\u000e\t\u0005\u0003\u0013\ny'\u0003\u0003\u0002r\u0005-#\u0001F%GYVLG\rV1oWB\u0013x\u000e]3si&,7\u000fC\u0004E\u0003O\"\t!!\u001e\u0015\u0005\u0005\r\u0004\u0002CA=\u0003O\"\t%a\u001f\u0002\u000f\r\fgNR5mYR\tQ\u0007\u0003\u0005\u0002\u0000\u0005\u001dD\u0011IA>\u0003!\u0019\u0017M\u001c#sC&t\u0007\u0002CAB\u0003O\"\t%!\"\u0002!\r\fgNR5mY\u001acW/\u001b3UsB,GcA\u001b\u0002\b\"A\u0011\u0011RAA\u0001\u0004\tY)\u0001\u0006gYVLGm\u0015;bG.\u0004B!!$\u0002\u00106\u0011\u0011qJ\u0005\u0005\u0003#\u000byE\u0001\u0006GYVLGm\u0015;bG.D\u0001\"!&\u0002h\u0011\u0005\u0013qS\u0001\u0012G\u0006tGI]1j]\u001acW/\u001b3UsB,GcA\u001b\u0002\u001a\"A\u0011\u0011RAJ\u0001\u0004\tY\t\u0003\u0005\u0002\u001e\u0006\u001dD\u0011IAP\u0003-9W\r^\"p]R,g\u000e^:\u0015\u0005\u0005-\u0005\u0002CAR\u0003O\"\t%!*\u0002\u0017\u001d,GoQ1qC\u000eLG/\u001f\u000b\u0002a!A\u0011\u0011VA\u0019\t\u0003\nY+A\thKR$\u0016M\\6Qe>\u0004XM\u001d;jKN$\"!!,\u0011\u000b5\ty+!\u001c\n\u0007\u0005EfBA\u0003BeJ\f\u0017\u0010\u0003\u0005\u00026\u0006EB\u0011IA\\\u0003\u0015!'/Y5o)\u0019\tY)!/\u0002<\"91!a-A\u0002\u0005-\u0005bBA\u0014\u0003g\u0003\r!\u000e\u0005\t\u0003k\u000b\t\u0004\"\u0011\u0002@R1\u00111RAa\u0003\u0007Dq!!\t\u0002>\u0002\u0007\u0001\u0007C\u0004\u0002(\u0005u\u0006\u0019A\u001b\t\u0011\u0005\u001d\u0017\u0011\u0007C!\u0003\u0013\fAAZ5mYR)\u0001'a3\u0002N\"91!!2A\u0002\u0005-\u0005bBA\f\u0003\u000b\u0004\r!\u000e\u0005\b\u0003#\u0004A\u0011IAj\u0003\u0011aw.\u00193\u0015\u000ba\u000b).!;\t\u0011\u0005]\u0017q\u001aa\u0001\u00033\f\u0011\u0001\u001e\t\u0005\u00037\f)/\u0004\u0002\u0002^*!\u0011q\\Aq\u0003\rq'\r\u001e\u0006\u0004\u0003GD\u0011!C7j]\u0016\u001c'/\u00194u\u0013\u0011\t9/!8\u0003\u001d9\u0013E\u000bV1h\u0007>l\u0007o\\;oI\"9\u00111^Ah\u0001\u0004\u0019\u0018\u0001B6j]\u0012Dq!a<\u0001\t\u0003\n\t0\u0001\u0003tCZ,G#\u0002-\u0002t\u0006U\b\u0002CAl\u0003[\u0004\r!!7\t\u000f\u0005-\u0018Q\u001ea\u0001g\u001eI\u0011\u0011 \u0002\u0002\u0002#\u0005\u00111`\u0001\u0011\t\u0006$\u0018m\u00157piJ+7o\\;sG\u0016\u00042\u0001QA\u007f\r!\t!!!A\t\u0002\u0005}8cAA\u007f\u0019!9A)!@\u0005\u0002\t\rACAA~\u0011)\u00119!!@\u0012\u0002\u0013\u0005!\u0011B\u0001\u001cI1,7o]5oSR$sM]3bi\u0016\u0014H\u0005Z3gCVdG\u000f\n\u001b\u0016\u0005\t-!fA\u001b\u0003\u000e-\u0012!q\u0002\t\u0005\u0005#\u0011Y\"\u0004\u0002\u0003\u0014)!!Q\u0003B\f\u0003%)hn\u00195fG.,GMC\u0002\u0003\u001a9\t!\"\u00198o_R\fG/[8o\u0013\u0011\u0011iBa\u0005\u0003#Ut7\r[3dW\u0016$g+\u0019:jC:\u001cW\r\u0003\u0006\u0003\"\u0005u\u0018\u0013!C\u0001\u0005\u0013\t1\u0004\n7fgNLg.\u001b;%OJ,\u0017\r^3sI\u0011,g-Y;mi\u0012*\u0004B\u0003B\u0013\u0003{\f\n\u0011\"\u0001\u0003(\u0005YB\u0005\\3tg&t\u0017\u000e\u001e\u0013he\u0016\fG/\u001a:%I\u00164\u0017-\u001e7uIY*\"A!\u000b+\u0007q\u0012i\u0001")
public class DataSlotResource implements DataSlot
{
    private final String name;
    private final DataSlotContainer parent;
    public final boolean net$bdew$lib$resource$DataSlotResource$$canFillExternal;
    public final boolean net$bdew$lib$resource$DataSlotResource$$canDrainExternal;
    public final Function1<ResourceKind, Object> net$bdew$lib$resource$DataSlotResource$$canAccept;
    private Option<Resource> resource;
    private int capacity;
    private final Set<Enumeration.Value> sendCapacityOnUpdateKind;
    private volatile DataSlotResource$fluidHandler$ fluidHandler$module;
    private Set<Enumeration.Value> updateKind;
    
    public static Function1<ResourceKind, Object> $lessinit$greater$default$6() {
        return DataSlotResource$.MODULE$.$lessinit$greater$default$6();
    }
    
    public static boolean $lessinit$greater$default$5() {
        return DataSlotResource$.MODULE$.$lessinit$greater$default$5();
    }
    
    public static boolean $lessinit$greater$default$4() {
        return DataSlotResource$.MODULE$.$lessinit$greater$default$4();
    }
    
    private DataSlotResource$fluidHandler$ fluidHandler$lzycompute() {
        synchronized (this) {
            if (this.fluidHandler$module == null) {
                this.fluidHandler$module = new IFluidHandler() {
                    private volatile DataSlotResource$fluidHandler$tankProperties$ tankProperties$module;
                    
                    private DataSlotResource$fluidHandler$tankProperties$ tankProperties$lzycompute() {
                        synchronized (this) {
                            if (this.tankProperties$module == null) {
                                this.tankProperties$module = new IFluidTankProperties() {
                                    private final /* synthetic */ DataSlotResource$fluidHandler$ $outer;
                                    
                                    public boolean canFill() {
                                        return this.$outer.net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer().net$bdew$lib$resource$DataSlotResource$$canFillExternal;
                                    }
                                    
                                    public boolean canDrain() {
                                        return this.$outer.net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer().net$bdew$lib$resource$DataSlotResource$$canDrainExternal;
                                    }
                                    
                                    public boolean canFillFluidType(final FluidStack fluidStack) {
                                        return this.canFill() && BoxesRunTime.unboxToBoolean(this.$outer.net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer().net$bdew$lib$resource$DataSlotResource$$canAccept.apply((Object)new FluidResource(fluidStack.getFluid())));
                                    }
                                    
                                    public boolean canDrainFluidType(final FluidStack fluidStack) {
                                        return this.canDrain() && BoxesRunTime.unboxToBoolean(this.$outer.net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer().net$bdew$lib$resource$DataSlotResource$$canAccept.apply((Object)new FluidResource(fluidStack.getFluid())));
                                    }
                                    
                                    public FluidStack getContents() {
                                        final Option<Resource> resource = this.$outer.net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer().resource();
                                        if (resource instanceof Some) {
                                            final Resource resource2 = (Resource)((Some)resource).x();
                                            if (resource2 != null) {
                                                final ResourceKind k = resource2.kind();
                                                final double amt = resource2.amount();
                                                if (k instanceof FluidResource) {
                                                    return new FluidStack(((FluidResource)k).fluid(), (int)amt);
                                                }
                                            }
                                        }
                                        return null;
                                    }
                                    
                                    public int getCapacity() {
                                        return (int)this.$outer.net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer().getEffectiveCapacity();
                                    }
                                };
                            }
                            final BoxedUnit unit = BoxedUnit.UNIT;
                            return this.tankProperties$module;
                        }
                    }
                    
                    public DataSlotResource$fluidHandler$tankProperties$ tankProperties() {
                        return (this.tankProperties$module == null) ? this.tankProperties$lzycompute() : this.tankProperties$module;
                    }
                    
                    public IFluidTankProperties[] getTankProperties() {
                        return new IFluidTankProperties[] { (IFluidTankProperties)this.tankProperties() };
                    }
                    
                    public FluidStack drain(final FluidStack resource, final boolean doDrain) {
                        return (this.tankProperties().getContents() != null && this.tankProperties().getContents().isFluidEqual(resource)) ? ((FluidStack)DataSlotResource.this.drainInternal(resource.amount, true, false).flatMap((Function1)new DataSlotResource$fluidHandler$$anonfun$drain.DataSlotResource$fluidHandler$$anonfun$drain$1(this, doDrain)).orNull(Predef$.MODULE$.$conforms())) : null;
                    }
                    
                    public FluidStack drain(final int maxDrain, final boolean doDrain) {
                        return (FluidStack)DataSlotResource.this.drainInternal(maxDrain, true, false).flatMap((Function1)new DataSlotResource$fluidHandler$$anonfun$drain.DataSlotResource$fluidHandler$$anonfun$drain$2(this, doDrain)).orNull(Predef$.MODULE$.$conforms());
                    }
                    
                    public int fill(final FluidStack resource, final boolean doFill) {
                        return BoxesRunTime.unboxToBoolean(DataSlotResource.this.net$bdew$lib$resource$DataSlotResource$$canAccept.apply((Object)new FluidResource(resource.getFluid()))) ? ((int)DataSlotResource.this.fillInternal(Resource$.MODULE$.from(resource), true, doFill)) : 0;
                    }
                    
                    public /* synthetic */ DataSlotResource net$bdew$lib$resource$DataSlotResource$fluidHandler$$$outer() {
                        return DataSlotResource.this;
                    }
                };
            }
            final BoxedUnit unit = BoxedUnit.UNIT;
            return this.fluidHandler$module;
        }
    }
    
    @Override
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    @TraitSetter
    @Override
    public void updateKind_$eq(final Set<Enumeration.Value> x$1) {
        this.updateKind = x$1;
    }
    
    @Override
    public <T> T execWithChangeNotify(final Function0<T> f) {
        return (T)DataSlot$class.execWithChangeNotify(this, f);
    }
    
    @Override
    public <T> T execWithChangeNotifyConditional(final Function0<T> f, final Function1<T, Object> condition) {
        return (T)DataSlot$class.execWithChangeNotifyConditional(this, f, condition);
    }
    
    @Override
    public DataSlot setUpdate(final Seq<Enumeration.Value> vals) {
        return DataSlot$class.setUpdate(this, vals);
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public DataSlotContainer parent() {
        return this.parent;
    }
    
    public Option<Resource> resource() {
        return this.resource;
    }
    
    public void resource_$eq(final Option<Resource> x$1) {
        this.resource = x$1;
    }
    
    public int capacity() {
        return this.capacity;
    }
    
    public void capacity_$eq(final int x$1) {
        this.capacity = x$1;
    }
    
    public Set<Enumeration.Value> sendCapacityOnUpdateKind() {
        return this.sendCapacityOnUpdateKind;
    }
    
    public double getEffectiveCapacity() {
        return BoxesRunTime.unboxToDouble(this.resource().map((Function1)new DataSlotResource$$anonfun$getEffectiveCapacity.DataSlotResource$$anonfun$getEffectiveCapacity$2(this)).getOrElse((Function0)new DataSlotResource$$anonfun$getEffectiveCapacity.DataSlotResource$$anonfun$getEffectiveCapacity$1(this))) * this.capacity();
    }
    
    public double fillInternal(final Resource res, final boolean onlyRound, final boolean doFill) {
        Label_0050: {
            if (!this.resource().isEmpty()) {
                final ResourceKind kind = ((Resource)this.resource().get()).kind();
                final ResourceKind kind2 = res.kind();
                if (kind == null) {
                    if (kind2 == null) {
                        break Label_0050;
                    }
                }
                else if (kind.equals(kind2)) {
                    break Label_0050;
                }
                return 0.0;
            }
        }
        final double current = this.resource().isEmpty() ? 0.0 : ((Resource)this.resource().get()).amount();
        final DoubleRef canFill = DoubleRef.create(BoxesRunTime.unboxToDouble((Object)Misc$.MODULE$.clamp(BoxesRunTime.boxToDouble(res.amount()), BoxesRunTime.boxToDouble(0.0), BoxesRunTime.boxToDouble(this.capacity() * res.kind().capacityMultiplier() - current), (scala.math.Ordering<Double>)Ordering.Ordering$Double$.MODULE$)));
        if (onlyRound) {
            canFill.elem = RichDouble$.MODULE$.floor$extension(Predef$.MODULE$.doubleWrapper(canFill.elem));
        }
        if (doFill && canFill.elem > 0) {
            this.execWithChangeNotify((scala.Function0<Object>)new DataSlotResource$$anonfun$fillInternal.DataSlotResource$$anonfun$fillInternal$1(this, res, current, canFill));
        }
        else {
            final BoxedUnit unit = BoxedUnit.UNIT;
        }
        return canFill.elem;
    }
    
    public Option<Resource> drainInternal(final double maxDrain, final boolean onlyRound, final boolean doDrain) {
        return (Option<Resource>)this.resource().map((Function1)new DataSlotResource$$anonfun$drainInternal.DataSlotResource$$anonfun$drainInternal$1(this, maxDrain, onlyRound, doDrain));
    }
    
    public DataSlotResource$fluidHandler$ fluidHandler() {
        return (this.fluidHandler$module == null) ? this.fluidHandler$lzycompute() : this.fluidHandler$module;
    }
    
    @Override
    public void load(final NBTTagCompound t, final Enumeration.Value kind) {
        final NBTTagCompound tag = t.func_74775_l(this.name());
        this.resource_$eq((Option<Resource>)(tag.func_74764_b("resource") ? ResourceManager$.MODULE$.loadFromNBT(tag.func_74775_l("resource")) : None$.MODULE$));
        if (this.sendCapacityOnUpdateKind().contains((Object)kind)) {
            tag.func_74762_e("capacity");
        }
    }
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        final NBTTagCompound tag = new NBTTagCompound();
        this.resource().foreach((Function1)new DataSlotResource$$anonfun$save.DataSlotResource$$anonfun$save$1(this, tag));
        if (this.sendCapacityOnUpdateKind().contains((Object)kind)) {
            tag.func_74768_a("capacity", this.capacity());
        }
        t.func_74782_a(this.name(), (NBTBase)tag);
    }
    
    public DataSlotResource(final String name, final DataSlotContainer parent, final int initCapacity, final boolean canFillExternal, final boolean canDrainExternal, final Function1<ResourceKind, Object> canAccept) {
        this.name = name;
        this.parent = parent;
        this.net$bdew$lib$resource$DataSlotResource$$canFillExternal = canFillExternal;
        this.net$bdew$lib$resource$DataSlotResource$$canDrainExternal = canDrainExternal;
        this.net$bdew$lib$resource$DataSlotResource$$canAccept = canAccept;
        DataSlot$class.$init$(this);
        this.resource = (Option<Resource>)None$.MODULE$;
        this.capacity = initCapacity;
        this.sendCapacityOnUpdateKind = (Set<Enumeration.Value>)Predef$.MODULE$.Set().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI() }));
        this.setUpdate((Seq<Enumeration.Value>)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.SAVE(), UpdateKind$.MODULE$.GUI() }));
    }
}
