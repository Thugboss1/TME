// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines;

import net.bdew.lib.data.DataSlotTankBase;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.TileDataSlotsTicking;

@ScalaSignature(bytes = "\u0006\u000112q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0006GYVLG\rU;tQ\u0016\u0014(BA\u0002\u0005\u0003!i\u0017m\u00195j]\u0016\u001c(BA\u0003\u0007\u0003%9WM\u001c3vgR\u0014\u0018P\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u00011c\u0001\u0001\r)A\u0011QBE\u0007\u0002\u001d)\u0011q\u0002E\u0001\u0005i&dWM\u0003\u0002\u0012\r\u0005\u0019A.\u001b2\n\u0005Mq!\u0001\u0004+jY\u0016,\u0005\u0010^3oI\u0016$\u0007CA\u000b\u001b\u001b\u00051\"BA\f\u0019\u0003\u0011\u0011\u0017m]3\u000b\u0005e\u0001\u0012\u0001\u00023bi\u0006L!a\u0007\f\u0003)QKG.\u001a#bi\u0006\u001cFn\u001c;t)&\u001c7.\u001b8h\u0011\u0015i\u0002\u0001\"\u0001\u001f\u0003\u0019!\u0013N\\5uIQ\tq\u0004\u0005\u0002!G5\t\u0011EC\u0001#\u0003\u0015\u00198-\u00197b\u0013\t!\u0013E\u0001\u0003V]&$\bb\u0002\u0014\u0001\u0005\u00045\taJ\u0001\u0005i\u0006t7.F\u0001)!\tI#&D\u0001\u0019\u0013\tY\u0003D\u0001\tECR\f7\u000b\\8u)\u0006t7NQ1tK\u0002")
public interface FluidPusher extends TileDataSlotsTicking
{
    DataSlotTankBase tank();
}
