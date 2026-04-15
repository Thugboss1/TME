// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import scala.Some;
import scala.Predef$;
import scala.None$;
import scala.collection.Seq;
import scala.Function1;
import net.bdew.lib.data.base.DataSlot;
import net.bdew.lib.data.base.DataSlot$class;
import scala.Function0;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.data.base.DataSlotVal$class;
import scala.Enumeration;
import scala.collection.immutable.Set;
import scala.reflect.ScalaSignature;
import scala.Option;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001\u00194Q!\u0001\u0002\u0002\u00025\u0011a\u0002R1uCNcw\u000e^(qi&|gN\u0003\u0002\u0004\t\u00051Q.\u001b=j]NT!!\u0002\u0004\u0002\t\u0011\fG/\u0019\u0006\u0003\u000f!\t1\u0001\\5c\u0015\tI!\"\u0001\u0003cI\u0016<(\"A\u0006\u0002\u00079,Go\u0001\u0001\u0016\u00059\u00013c\u0001\u0001\u0010+A\u0011\u0001cE\u0007\u0002#)\t!#A\u0003tG\u0006d\u0017-\u0003\u0002\u0015#\t1\u0011I\\=SK\u001a\u00042AF\r\u001c\u001b\u00059\"B\u0001\r\u0005\u0003\u0011\u0011\u0017m]3\n\u0005i9\"a\u0003#bi\u0006\u001cFn\u001c;WC2\u00042\u0001\u0005\u000f\u001f\u0013\ti\u0012C\u0001\u0004PaRLwN\u001c\t\u0003?\u0001b\u0001\u0001B\u0003\"\u0001\t\u0007!EA\u0001U#\t\u0019c\u0005\u0005\u0002\u0011I%\u0011Q%\u0005\u0002\b\u001d>$\b.\u001b8h!\t\u0001r%\u0003\u0002)#\t\u0019\u0011I\\=\t\u000b)\u0002A\u0011A\u0016\u0002\rqJg.\u001b;?)\u0005a\u0003cA\u0017\u0001=5\t!\u0001C\u00030\u0001\u0011\u0005\u0003'A\u0004eK\u001a\fW\u000f\u001c;\u0016\u0003Er!\u0001\u0005\u001a\n\u0005M\n\u0012\u0001\u0002(p]\u0016DQ!\u000e\u0001\u0005\u0002Y\n1a]3u)\t9$\b\u0005\u0002\u0011q%\u0011\u0011(\u0005\u0002\u0005+:LG\u000fC\u0003<i\u0001\u0007a$A\u0001w\u0011\u0015i\u0004\u0001\"\u0001?\u0003\u0015)hn]3u)\u00059\u0004\"\u0002!\u0001\t\u0003\n\u0015AB5t'\u0006lW\r\u0006\u0002C\u000bB\u0011\u0001cQ\u0005\u0003\tF\u0011qAQ8pY\u0016\fg\u000eC\u0003<\u007f\u0001\u00071\u0004C\u0003H\u0001\u0011\u0005\u0003*A\u0005%G>dwN\u001c\u0013fcR\u0011q'\u0013\u0005\u0006\u0015\u001a\u0003\raG\u0001\u0005i\"\fG\u000fC\u0003M\u0001\u0011\u0005S*\u0001\b%G>dwN\u001c\u0013cC:<G%Z9\u0015\u0005\ts\u0005\"\u0002&L\u0001\u0004Y\u0002\"\u0002)\u0001\t\u0003\n\u0016\u0001\u0004\u0013d_2|g\u000eJ3rI\u0015\fHC\u0001\"S\u0011\u0015Qu\n1\u0001\u001c\u0011\u0015!\u0006\u0001\"\u0011V\u0003\u0019)\b\u000fZ1uKR\u0019qGV,\t\u000bm\u001a\u0006\u0019A\u000e\t\u000fa\u001b\u0006\u0013!a\u0001\u0005\u00061an\u001c;jMfDqA\u0017\u0001\u0012\u0002\u0013\u00053,\u0001\tva\u0012\fG/\u001a\u0013eK\u001a\fW\u000f\u001c;%eU\tAL\u000b\u0002C;.\na\f\u0005\u0002`I6\t\u0001M\u0003\u0002bE\u0006IQO\\2iK\u000e\\W\r\u001a\u0006\u0003GF\t!\"\u00198o_R\fG/[8o\u0013\t)\u0007MA\tv]\u000eDWmY6fIZ\u000b'/[1oG\u0016\u0004")
public abstract class DataSlotOption<T> implements DataSlotVal<Option<T>>
{
    private Object net$bdew$lib$data$base$DataSlotVal$$realValue;
    private Set<Enumeration.Value> updateKind;
    
    @Override
    public Object net$bdew$lib$data$base$DataSlotVal$$realValue() {
        return this.net$bdew$lib$data$base$DataSlotVal$$realValue;
    }
    
    @Override
    public void net$bdew$lib$data$base$DataSlotVal$$realValue_$eq(final Object x$1) {
        this.net$bdew$lib$data$base$DataSlotVal$$realValue = x$1;
    }
    
    @Override
    public Object value() {
        return DataSlotVal$class.value(this);
    }
    
    @Override
    public final void load(final NBTTagCompound t, final Enumeration.Value kind) {
        DataSlotVal$class.load(this, t, kind);
    }
    
    @Override
    public void changed() {
        DataSlotVal$class.changed(this);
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
    
    public None$ default() {
        return None$.MODULE$;
    }
    
    public void set(final T v) {
        Predef$.MODULE$.require(v != null, (Function0)new DataSlotOption$$anonfun$set.DataSlotOption$$anonfun$set$1(this));
        this.update((Option<T>)new Some((Object)v), this.update$default$2());
    }
    
    public void unset() {
        this.update((Option<T>)None$.MODULE$, this.update$default$2());
    }
    
    @Override
    public boolean isSame(final Option<T> v) {
        Predef$.MODULE$.require(v != null, (Function0)new DataSlotOption$$anonfun$isSame.DataSlotOption$$anonfun$isSame$1(this));
        return DataSlotVal$class.isSame(this, v);
    }
    
    @Override
    public void $colon$eq(final Option<T> that) {
        Predef$.MODULE$.require(that != null, (Function0)new DataSlotOption$$anonfun$$colon$eq.DataSlotOption$$anonfun$$colon$eq$1(this));
        DataSlotVal$class.$colon$eq(this, that);
    }
    
    @Override
    public boolean $colon$bang$eq(final Option<T> that) {
        Predef$.MODULE$.require(that != null, (Function0)new DataSlotOption$$anonfun$$colon$bang$eq.DataSlotOption$$anonfun$$colon$bang$eq$1(this));
        return DataSlotVal$class.$colon$bang$eq(this, that);
    }
    
    @Override
    public boolean $colon$eq$eq(final Option<T> that) {
        Predef$.MODULE$.require(that != null, (Function0)new DataSlotOption$$anonfun$$colon$eq$eq.DataSlotOption$$anonfun$$colon$eq$eq$1(this));
        return DataSlotVal$class.$colon$eq$eq(this, that);
    }
    
    @Override
    public void update(final Option<T> v, final boolean notify) {
        Predef$.MODULE$.require(v != null, (Function0)new DataSlotOption$$anonfun$update.DataSlotOption$$anonfun$update$1(this));
        DataSlotVal$class.update(this, v, notify);
    }
    
    @Override
    public boolean update$default$2() {
        return true;
    }
    
    public DataSlotOption() {
        DataSlot$class.$init$(this);
        DataSlotVal$class.$init$(this);
    }
}
