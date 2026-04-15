// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import scala.runtime.BoxedUnit;
import net.bdew.lib.data.base.UpdateKind$;
import scala.Predef$;
import scala.runtime.BoxesRunTime;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.minecraftforge.fluids.FluidStack;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.DataSlotTicking;
import net.minecraftforge.fluids.FluidTank;

@ScalaSignature(bytes = "\u0006\u0001\u0005=c!B\u0001\u0003\u0003\u0003Y!\u0001\u0005#bi\u0006\u001cFn\u001c;UC:\\')Y:f\u0015\t\u0019A!\u0001\u0003eCR\f'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0003\u0001\u0019Q9R\u0004\u0005\u0002\u000e%5\taB\u0003\u0002\u0010!\u00051a\r\\;jINT!!\u0005\u0005\u0002\u001d5Lg.Z2sC\u001a$hm\u001c:hK&\u00111C\u0004\u0002\n\r2,\u0018\u000e\u001a+b].\u0004\"!D\u000b\n\u0005Yq!AC%GYVLG\rV1oWB\u0011\u0001dG\u0007\u00023)\u0011!DD\u0001\u000bG\u0006\u0004\u0018MY5mSRL\u0018B\u0001\u000f\u001a\u00055Ie\t\\;jI\"\u000bg\u000e\u001a7feB\u0011a$I\u0007\u0002?)\u0011\u0001EA\u0001\u0005E\u0006\u001cX-\u0003\u0002#?\tyA)\u0019;b'2|G\u000fV5dW&tw\r\u0003\u0005%\u0001\t\u0005\t\u0015!\u0003&\u0003\t\u0019(\u0010\u0005\u0002'S5\tqEC\u0001)\u0003\u0015\u00198-\u00197b\u0013\tQsEA\u0002J]RDQ\u0001\f\u0001\u0005\u00025\na\u0001P5oSRtDC\u0001\u00181!\ty\u0003!D\u0001\u0003\u0011\u0015!3\u00061\u0001&\u0011%\u0011\u0004\u00011AA\u0002\u0013\u00051'\u0001\u0005pY\u0012\u001cF/Y2l+\u0005!\u0004CA\u00076\u0013\t1dB\u0001\u0006GYVLGm\u0015;bG.D\u0011\u0002\u000f\u0001A\u0002\u0003\u0007I\u0011A\u001d\u0002\u0019=dGm\u0015;bG.|F%Z9\u0015\u0005ij\u0004C\u0001\u0014<\u0013\tatE\u0001\u0003V]&$\bb\u0002 8\u0003\u0003\u0005\r\u0001N\u0001\u0004q\u0012\n\u0004B\u0002!\u0001A\u0003&A'A\u0005pY\u0012\u001cF/Y2lA!9!\t\u0001b\u0001\n\u0003\u0019\u0015\u0001G:f]\u0012\u001c\u0015\r]1dSRLxJ\\+qI\u0006$XmS5oIV\tA\tE\u0002F\u00152k\u0011A\u0012\u0006\u0003\u000f\"\u000b\u0011\"[7nkR\f'\r\\3\u000b\u0005%;\u0013AC2pY2,7\r^5p]&\u00111J\u0012\u0002\u0004'\u0016$\bCA'Q\u001d\tqb*\u0003\u0002P?\u0005QQ\u000b\u001d3bi\u0016\\\u0015N\u001c3\n\u0005E\u0013&!\u0002,bYV,\u0017BA*(\u0005-)e.^7fe\u0006$\u0018n\u001c8\t\rU\u0003\u0001\u0015!\u0003E\u0003e\u0019XM\u001c3DCB\f7-\u001b;z\u001f:,\u0006\u000fZ1uK.Kg\u000e\u001a\u0011\t\u000b]\u0003A\u0011\u0001-\u0002\r%\u001c8+Y7f)\rIFL\u0018\t\u0003MiK!aW\u0014\u0003\u000f\t{w\u000e\\3b]\")QL\u0016a\u0001i\u0005\u0011a/\r\u0005\u0006?Z\u0003\r\u0001N\u0001\u0003mJBQ!\u0019\u0001\u0005\u0002\t\fAa]1wKR\u0019!hY7\t\u000b\u0011\u0004\u0007\u0019A3\u0002\u0003Q\u0004\"AZ6\u000e\u0003\u001dT!\u0001[5\u0002\u00079\u0014GO\u0003\u0002k\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003Y\u001e\u0014aB\u0014\"U)\u0006<7i\\7q_VtG\rC\u0003oA\u0002\u0007A*A\u0001l\u0011\u0015\u0001\b\u0001\"\u0001r\u0003\u0011aw.\u00193\u0015\u0007i\u00128\u000fC\u0003e_\u0002\u0007Q\rC\u0003o_\u0002\u0007A\nC\u0003v\u0001\u0011\u0005c/\u0001\u0005tKR4E.^5e)\tQt\u000fC\u0003yi\u0002\u0007A'A\u0003gYVLG\rC\u0003{\u0001\u0011\u000530A\u0006tKR\u001c\u0015\r]1dSRLHC\u0001\u001e}\u0011\u0015i\u0018\u00101\u0001&\u0003!\u0019\u0017\r]1dSRL\bBB@\u0001\t\u0003\n\t!A\u0003ee\u0006Lg\u000eF\u00035\u0003\u0007\t9\u0001\u0003\u0004\u0002\u0006y\u0004\r!J\u0001\t[\u0006DHI]1j]\"1\u0011\u0011\u0002@A\u0002e\u000bq\u0001Z8Ee\u0006Lg\u000eC\u0004\u0002\u000e\u0001!\t%a\u0004\u0002\t\u0019LG\u000e\u001c\u000b\u0006K\u0005E\u0011Q\u0003\u0005\b\u0003'\tY\u00011\u00015\u0003!\u0011Xm]8ve\u000e,\u0007bBA\f\u0003\u0017\u0001\r!W\u0001\u0007I>4\u0015\u000e\u001c7\t\u0019\u0005m\u0001\u0001%A\u0001\u0002\u0003%\t!!\b\u0002\u001fA\u0014x\u000e^3di\u0016$GE\u001a7vS\u0012$2\u0001NA\u0010\u0011!q\u0014\u0011DA\u0001\u0002\u0004q\u0003BDA\u0012\u0001A\u0005\u0019\u0011!A\u0005\n\u0005\u0015\u0012\u0011F\u0001\u000fgV\u0004XM\u001d\u0013tKR4E.^5e)\rQ\u0014q\u0005\u0005\t}\u0005\u0005\u0012\u0011!a\u0001i%\u0011QO\u0005\u0005\u000f\u0003[\u0001\u0001\u0013aA\u0001\u0002\u0013%\u0011qFA\u001a\u0003E\u0019X\u000f]3sIM,GoQ1qC\u000eLG/\u001f\u000b\u0004u\u0005E\u0002\u0002\u0003 \u0002,\u0005\u0005\t\u0019A\u0013\n\u0005i\u0014\u0002BDA\u001c\u0001A\u0005\u0019\u0011!A\u0005\n\u0005e\u0012\u0011I\u0001\fgV\u0004XM\u001d\u0013ee\u0006Lg\u000eF\u00035\u0003w\ti\u0004\u0003\u0005?\u0003k\t\t\u00111\u0001&\u0011%\ty$!\u000e\u0002\u0002\u0003\u0007\u0011,A\u0002yIIJ!a \n\t\u001d\u0005\u0015\u0003\u0001%A\u0002\u0002\u0003%I!a\u0012\u0002N\u0005Q1/\u001e9fe\u00122\u0017\u000e\u001c7\u0015\u000b\u0015\nI%a\u0013\t\u0011y\n\u0019%!AA\u0002QB\u0011\"a\u0010\u0002D\u0005\u0005\t\u0019A-\n\u0007\u00055!\u0003")
public abstract class DataSlotTankBase extends FluidTank implements DataSlotTicking
{
    private FluidStack oldStack;
    private final Set<Enumeration.Value> sendCapacityOnUpdateKind;
    private Set<Enumeration.Value> updateKind;
    
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
    public void updateKind_$eq(final Set<Enumeration.Value> x$1) {
        this.updateKind = x$1;
    }
    
    public <T> T execWithChangeNotify(final Function0<T> f) {
        return (T)DataSlot$class.execWithChangeNotify(this, f);
    }
    
    public <T> T execWithChangeNotifyConditional(final Function0<T> f, final Function1<T, Object> condition) {
        return (T)DataSlot$class.execWithChangeNotifyConditional(this, f, condition);
    }
    
    public DataSlot setUpdate(final Seq<Enumeration.Value> vals) {
        return DataSlot$class.setUpdate(this, vals);
    }
    
    public FluidStack oldStack() {
        return this.oldStack;
    }
    
    public void oldStack_$eq(final FluidStack x$1) {
        this.oldStack = x$1;
    }
    
    public Set<Enumeration.Value> sendCapacityOnUpdateKind() {
        return this.sendCapacityOnUpdateKind;
    }
    
    public boolean isSame(final FluidStack v1, final FluidStack v2) {
        return (v1 == null && v2 == null) || (v1 != null && v2 != null && v1.isFluidStackIdentical(v2));
    }
    
    public void save(final NBTTagCompound t, final Enumeration.Value k) {
        final NBTTagCompound tag = new NBTTagCompound();
        this.writeToNBT(tag);
        if (this.sendCapacityOnUpdateKind().contains((Object)k)) {
            tag.func_74768_a("size", this.getCapacity());
        }
        t.func_74782_a(this.name(), (NBTBase)tag);
    }
    
    public void load(final NBTTagCompound t, final Enumeration.Value k) {
        this.setFluid(null);
        final NBTTagCompound tag = t.func_74775_l(this.name());
        this.readFromNBT(tag);
        if (this.sendCapacityOnUpdateKind().contains((Object)k)) {
            this.setCapacity(tag.func_74762_e("size"));
        }
    }
    
    public void setFluid(final FluidStack fluid) {
        this.execWithChangeNotify((scala.Function0<Object>)new DataSlotTankBase$$anonfun$setFluid.DataSlotTankBase$$anonfun$setFluid$1(this, fluid));
    }
    
    public void setCapacity(final int capacity) {
        this.execWithChangeNotify((scala.Function0<Object>)new DataSlotTankBase$$anonfun$setCapacity.DataSlotTankBase$$anonfun$setCapacity$1(this, capacity));
    }
    
    public FluidStack drain(final int maxDrain, final boolean doDrain) {
        return doDrain ? this.execWithChangeNotifyConditional((scala.Function0<FluidStack>)new DataSlotTankBase$$anonfun$drain.DataSlotTankBase$$anonfun$drain$1(this, maxDrain), (scala.Function1<FluidStack, Object>)new DataSlotTankBase$$anonfun$drain.DataSlotTankBase$$anonfun$drain$2(this)) : super.drain(maxDrain, false);
    }
    
    public int fill(final FluidStack resource, final boolean doFill) {
        return doFill ? BoxesRunTime.unboxToInt(this.execWithChangeNotifyConditional((scala.Function0<Object>)new DataSlotTankBase$$anonfun$fill.DataSlotTankBase$$anonfun$fill$1(this, resource), (scala.Function1<Object, Object>)new DataSlotTankBase$$anonfun$fill.DataSlotTankBase$$anonfun$fill$2(this))) : super.fill(resource, false);
    }
    
    public DataSlotTankBase(final int sz) {
        super(sz);
        DataSlot$class.$init$(this);
        this.updateKind_$eq((Set<Enumeration.Value>)Predef$.MODULE$.Set().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI(), UpdateKind$.MODULE$.SAVE() })));
        this.sendCapacityOnUpdateKind = (Set<Enumeration.Value>)Predef$.MODULE$.Set().apply((Seq)Predef$.MODULE$.wrapRefArray((Object[])new Enumeration.Value[] { UpdateKind$.MODULE$.GUI() }));
        this.parent().serverTick().listen((Function0<BoxedUnit>)new DataSlotTankBase$$anonfun.DataSlotTankBase$$anonfun$1(this));
    }
}
