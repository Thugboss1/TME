// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.rotate;

import scala.runtime.TraitSetter;
import net.bdew.lib.data.DataSlotDirection;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.TileDataSlots;

@ScalaSignature(bytes = "\u0006\u0001E2q!\u0001\u0002\u0011\u0002\u0007\u00051BA\u0007S_R\fG/\u00192mKRKG.\u001a\u0006\u0003\u0007\u0011\taA]8uCR,'BA\u0003\u0007\u0003\ra\u0017N\u0019\u0006\u0003\u000f!\tAA\u00193fo*\t\u0011\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u0019I\u0001\"!\u0004\t\u000e\u00039Q!a\u0004\u0003\u0002\tQLG.Z\u0005\u0003#9\u0011A\u0002V5mK\u0016CH/\u001a8eK\u0012\u0004\"a\u0005\r\u000e\u0003QQ!!\u0006\f\u0002\t\t\f7/\u001a\u0006\u0003/\u0011\tA\u0001Z1uC&\u0011\u0011\u0004\u0006\u0002\u000e)&dW\rR1uCNcw\u000e^:\t\u000bm\u0001A\u0011\u0001\u000f\u0002\r\u0011Jg.\u001b;%)\u0005i\u0002C\u0001\u0010\"\u001b\u0005y\"\"\u0001\u0011\u0002\u000bM\u001c\u0017\r\\1\n\u0005\tz\"\u0001B+oSRDq\u0001\n\u0001A\u0002\u0013\u0005Q%\u0001\u0005s_R\fG/[8o+\u00051\u0003CA\u0014)\u001b\u00051\u0012BA\u0015\u0017\u0005E!\u0015\r^1TY>$H)\u001b:fGRLwN\u001c\u0005\bW\u0001\u0001\r\u0011\"\u0001-\u00031\u0011x\u000e^1uS>tw\fJ3r)\tiR\u0006C\u0004/U\u0005\u0005\t\u0019\u0001\u0014\u0002\u0007a$\u0013\u0007\u0003\u00041\u0001\u0001\u0006KAJ\u0001\ne>$\u0018\r^5p]\u0002\u0002")
public interface RotatableTile extends TileDataSlots
{
    DataSlotDirection rotation();
    
    @TraitSetter
    void rotation_$eq(final DataSlotDirection p0);
}
