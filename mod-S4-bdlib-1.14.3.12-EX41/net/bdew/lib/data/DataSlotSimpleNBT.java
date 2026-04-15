// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import net.bdew.lib.nbt.Type$;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.bdew.lib.data.base.DataSlotVal;
import net.bdew.lib.data.base.DataSlotVal$class;
import net.bdew.lib.data.mixins.DataSlotNBT$class;
import net.minecraft.nbt.NBTTagCompound;
import scala.Enumeration;
import scala.collection.immutable.Set;
import net.bdew.lib.nbt.Type;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.mixins.DataSlotNBT;

@ScalaSignature(bytes = "\u0006\u0001Y2Q!\u0001\u0002\u0002\u0002-\u0011\u0011\u0003R1uCNcw\u000e^*j[BdWM\u0014\"U\u0015\t\u0019A!\u0001\u0003eCR\f'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001!\u0006\u0002\r7M\u0019\u0001!D\n\u0011\u00059\tR\"A\b\u000b\u0003A\tQa]2bY\u0006L!AE\b\u0003\r\u0005s\u0017PU3g!\r!r#G\u0007\u0002+)\u0011aCA\u0001\u0007[&D\u0018N\\:\n\u0005a)\"a\u0003#bi\u0006\u001cFn\u001c;O\u0005R\u0003\"AG\u000e\r\u0001\u0011)A\u0004\u0001b\u0001;\t\tA+\u0005\u0002\u001fCA\u0011abH\u0005\u0003A=\u0011qAT8uQ&tw\r\u0005\u0002\u000fE%\u00111e\u0004\u0002\u0004\u0003:L\b\u0002C\u0013\u0001\u0005\u0007\u0005\u000b1\u0002\u0014\u0002\u0015\u00154\u0018\u000eZ3oG\u0016$\u0013\u0007E\u0002(Uei\u0011\u0001\u000b\u0006\u0003S\u0011\t1A\u001c2u\u0013\tY\u0003F\u0001\u0003UsB,\u0007\"B\u0017\u0001\t\u0003q\u0013A\u0002\u001fj]&$h\bF\u00010)\t\u0001$\u0007E\u00022\u0001ei\u0011A\u0001\u0005\u0006K1\u0002\u001dA\n\u0005\u0006i\u0001!\t%N\u0001\b]\n$H+\u001f9f+\u00051\u0003")
public abstract class DataSlotSimpleNBT<T> implements DataSlotNBT<T>
{
    private final Type<T> evidence$1;
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    @Override
    public void save(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotNBT$class.save(this, t, kind);
    }
    
    @Override
    public T loadValue(final NBTTagCompound t, final Enumeration.Value kind) {
        return (T)DataSlotNBT$class.loadValue(this, t, kind);
    }
    
    @Override
    public T net$bdew$lib$data$base$DataSlotVal$$realValue() {
        return (T)this.net$bdew$lib$data$base$DataSlotVal$$realValue;
    }
    
    @Override
    public void net$bdew$lib$data$base$DataSlotVal$$realValue_$eq(final T x$1) {
        this.net$bdew$lib$data$base$DataSlotVal$$realValue = x$1;
    }
    
    @Override
    public T value() {
        return (T)DataSlotVal$class.value(this);
    }
    
    @Override
    public boolean isSame(final T v) {
        return DataSlotVal$class.isSame(this, v);
    }
    
    @Override
    public void $colon$eq(final T that) {
        DataSlotVal$class.$colon$eq(this, that);
    }
    
    @Override
    public boolean $colon$bang$eq(final T that) {
        return DataSlotVal$class.$colon$bang$eq(this, that);
    }
    
    @Override
    public boolean $colon$eq$eq(final T that) {
        return DataSlotVal$class.$colon$eq$eq(this, that);
    }
    
    @Override
    public final void load(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotVal$class.load(this, t, kind);
    }
    
    @Override
    public void update(final T v, final boolean notify) {
        DataSlotVal$class.update(this, v, notify);
    }
    
    @Override
    public void changed() {
        DataSlotVal$class.changed(this);
    }
    
    @Override
    public boolean update$default$2() {
        return DataSlotVal$class.update$default$2(this);
    }
    
    @Override
    public Set<Enumeration.Value> updateKind() {
        return this.updateKind;
    }
    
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
    public Type<T> nbtType() {
        return Type$.MODULE$.apply(this.evidence$1);
    }
    
    public DataSlotSimpleNBT(final Type<T> evidence$1) {
        this.evidence$1 = evidence$1;
        DataSlot$class.$init$(this);
        DataSlotVal$class.$init$(this);
        DataSlotNBT$class.$init$(this);
    }
}
