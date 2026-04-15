// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data;

import net.bdew.lib.nbt.Type;
import scala.math.Ordering;
import scala.Predef$;
import net.bdew.lib.data.mixins.DataSlotOrdered;
import net.bdew.lib.data.mixins.DataSlotOrdered$class;
import net.bdew.lib.data.mixins.DataSlotNumeric$class;
import scala.math.Numeric;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.mixins.DataSlotNumeric;

@ScalaSignature(bytes = "\u0006\u0001\u00153Q!\u0001\u0002\u0002\u0002-\u0011!\u0003R1uCNcw\u000e\u001e(v[\u0016\u0014\u0018n\u0019(C)*\u00111\u0001B\u0001\u0005I\u0006$\u0018M\u0003\u0002\u0006\r\u0005\u0019A.\u001b2\u000b\u0005\u001dA\u0011\u0001\u00022eK^T\u0011!C\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u0019M\u00192\u0001A\u0007 !\rqq\"E\u0007\u0002\u0005%\u0011\u0001C\u0001\u0002\u0012\t\u0006$\u0018m\u00157piNKW\u000e\u001d7f\u001d\n#\u0006C\u0001\n\u0014\u0019\u0001!Q\u0001\u0006\u0001C\u0002U\u0011\u0011\u0001V\t\u0003-q\u0001\"a\u0006\u000e\u000e\u0003aQ\u0011!G\u0001\u0006g\u000e\fG.Y\u0005\u00037a\u0011qAT8uQ&tw\r\u0005\u0002\u0018;%\u0011a\u0004\u0007\u0002\u0004\u0003:L\bc\u0001\u0011$#5\t\u0011E\u0003\u0002#\u0005\u00051Q.\u001b=j]NL!\u0001J\u0011\u0003\u001f\u0011\u000bG/Y*m_RtU/\\3sS\u000eD\u0001B\n\u0001\u0003\u0004\u0003\u0006YaJ\u0001\u000bKZLG-\u001a8dK\u0012\u0012\u0004c\u0001\u00151#9\u0011\u0011F\f\b\u0003U5j\u0011a\u000b\u0006\u0003Y)\ta\u0001\u0010:p_Rt\u0014\"A\r\n\u0005=B\u0012a\u00029bG.\fw-Z\u0005\u0003cI\u0012qAT;nKJL7M\u0003\u000201!AA\u0007\u0001B\u0002B\u0003-Q'\u0001\u0006fm&$WM\\2fIM\u00022AN\u001d\u0012\u001b\u00059$B\u0001\u001d\u0005\u0003\rq'\r^\u0005\u0003u]\u0012A\u0001V=qK\")A\b\u0001C\u0001{\u00051A(\u001b8jiz\"\u0012A\u0010\u000b\u0004\u007f\u0001\u000b\u0005c\u0001\b\u0001#!)ae\u000fa\u0002O!)Ag\u000fa\u0002k!)1\t\u0001C!\t\u00069a.^7fe&\u001cW#A\u0014")
public abstract class DataSlotNumericNBT<T> extends DataSlotSimpleNBT<T> implements DataSlotNumeric<T>
{
    private final Numeric<T> evidence$2;
    
    @Override
    public Numeric<T> ordering() {
        return (Numeric<T>)DataSlotNumeric$class.ordering(this);
    }
    
    @Override
    public void $plus$eq(final T that) {
        DataSlotNumeric$class.$plus$eq(this, that);
    }
    
    @Override
    public void $minus$eq(final T that) {
        DataSlotNumeric$class.$minus$eq(this, that);
    }
    
    @Override
    public void $times$eq(final T that) {
        DataSlotNumeric$class.$times$eq(this, that);
    }
    
    @Override
    public void $plus$eq(final int that) {
        DataSlotNumeric$class.$plus$eq(this, that);
    }
    
    @Override
    public void $minus$eq(final int that) {
        DataSlotNumeric$class.$minus$eq(this, that);
    }
    
    @Override
    public void $times$eq(final int that) {
        DataSlotNumeric$class.$times$eq(this, that);
    }
    
    @Override
    public boolean $colon$greater(final T that) {
        return DataSlotOrdered$class.$colon$greater(this, that);
    }
    
    @Override
    public boolean $colon$less(final T that) {
        return DataSlotOrdered$class.$colon$less(this, that);
    }
    
    @Override
    public boolean $colon$greater$eq(final T that) {
        return DataSlotOrdered$class.$colon$greater$eq(this, that);
    }
    
    @Override
    public boolean $colon$less$eq(final T that) {
        return DataSlotOrdered$class.$colon$less$eq(this, that);
    }
    
    @Override
    public Numeric<T> numeric() {
        return (Numeric<T>)Predef$.MODULE$.implicitly((Object)this.evidence$2);
    }
    
    public DataSlotNumericNBT(final Numeric<T> evidence$2, final Type<T> evidence$3) {
        this.evidence$2 = evidence$2;
        super(evidence$3);
        DataSlotOrdered$class.$init$(this);
        DataSlotNumeric$class.$init$(this);
    }
}
