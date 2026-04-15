// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import scala.math.Ordering;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001=3q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\bECR\f7\u000b\\8u\u001fJ$WM]3e\u0015\t\u0019A!\u0001\u0004nSbLgn\u001d\u0006\u0003\u000b\u0019\tA\u0001Z1uC*\u0011q\u0001C\u0001\u0004Y&\u0014'BA\u0005\u000b\u0003\u0011\u0011G-Z<\u000b\u0003-\t1A\\3u\u0007\u0001)\"AD\u000f\u0014\u0007\u0001yQ\u0003\u0005\u0002\u0011'5\t\u0011CC\u0001\u0013\u0003\u0015\u00198-\u00197b\u0013\t!\u0012C\u0001\u0004B]f\u0014VM\u001a\t\u0004-eYR\"A\f\u000b\u0005a!\u0011\u0001\u00022bg\u0016L!AG\f\u0003\u0017\u0011\u000bG/Y*m_R4\u0016\r\u001c\t\u00039ua\u0001\u0001B\u0003\u001f\u0001\t\u0007qDA\u0001U#\t\u00013\u0005\u0005\u0002\u0011C%\u0011!%\u0005\u0002\b\u001d>$\b.\u001b8h!\t\u0001B%\u0003\u0002&#\t\u0019\u0011I\\=\t\u000b\u001d\u0002A\u0011\u0001\u0015\u0002\r\u0011Jg.\u001b;%)\u0005I\u0003C\u0001\t+\u0013\tY\u0013C\u0001\u0003V]&$\b\"B\u0017\u0001\r\u0003q\u0013\u0001C8sI\u0016\u0014\u0018N\\4\u0016\u0003=\u00022\u0001\r\u001d\u001c\u001d\t\tdG\u0004\u00023k5\t1G\u0003\u00025\u0019\u00051AH]8pizJ\u0011AE\u0005\u0003oE\tq\u0001]1dW\u0006<W-\u0003\u0002:u\tAqJ\u001d3fe&twM\u0003\u00028#!)A\b\u0001C\u0001{\u0005qAeY8m_:$sM]3bi\u0016\u0014HC\u0001 B!\t\u0001r(\u0003\u0002A#\t9!i\\8mK\u0006t\u0007\"\u0002\"<\u0001\u0004Y\u0012\u0001\u0002;iCRDQ\u0001\u0012\u0001\u0005\u0002\u0015\u000b1\u0002J2pY>tG\u0005\\3tgR\u0011aH\u0012\u0005\u0006\u0005\u000e\u0003\ra\u0007\u0005\u0006\u0011\u0002!\t!S\u0001\u0012I\r|Gn\u001c8%OJ,\u0017\r^3sI\u0015\fHC\u0001 K\u0011\u0015\u0011u\t1\u0001\u001c\u0011\u0015a\u0005\u0001\"\u0001N\u00039!3m\u001c7p]\u0012bWm]:%KF$\"A\u0010(\t\u000b\t[\u0005\u0019A\u000e")
public interface DataSlotOrdered<T> extends DataSlotVal<T>
{
    Ordering<T> ordering();
    
    boolean $colon$greater(final T p0);
    
    boolean $colon$less(final T p0);
    
    boolean $colon$greater$eq(final T p0);
    
    boolean $colon$less$eq(final T p0);
}
