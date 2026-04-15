// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.data.mixins;

import scala.Enumeration;
import net.minecraft.nbt.NBTTagCompound;
import net.bdew.lib.nbt.Type;
import scala.reflect.ScalaSignature;
import net.bdew.lib.data.base.DataSlotVal;

@ScalaSignature(bytes = "\u0006\u0001A3q!\u0001\u0002\u0011\u0002\u0007\u0005QBA\u0006ECR\f7\u000b\\8u\u001d\n#&BA\u0002\u0005\u0003\u0019i\u0017\u000e_5og*\u0011QAB\u0001\u0005I\u0006$\u0018M\u0003\u0002\b\u0011\u0005\u0019A.\u001b2\u000b\u0005%Q\u0011\u0001\u00022eK^T\u0011aC\u0001\u0004]\u0016$8\u0001A\u000b\u0003\u001du\u00192\u0001A\b\u0016!\t\u00012#D\u0001\u0012\u0015\u0005\u0011\u0012!B:dC2\f\u0017B\u0001\u000b\u0012\u0005\u0019\te.\u001f*fMB\u0019a#G\u000e\u000e\u0003]Q!\u0001\u0007\u0003\u0002\t\t\f7/Z\u0005\u00035]\u00111\u0002R1uCNcw\u000e\u001e,bYB\u0011A$\b\u0007\u0001\t\u0015q\u0002A1\u0001 \u0005\u0005!\u0016C\u0001\u0011$!\t\u0001\u0012%\u0003\u0002##\t9aj\u001c;iS:<\u0007C\u0001\t%\u0013\t)\u0013CA\u0002B]fDQa\n\u0001\u0005\u0002!\na\u0001J5oSR$C#A\u0015\u0011\u0005AQ\u0013BA\u0016\u0012\u0005\u0011)f.\u001b;\t\u000b5\u0002a1\u0001\u0018\u0002\u000f9\u0014G\u000fV=qKV\tq\u0006E\u00021gmi\u0011!\r\u0006\u0003e\u0019\t1A\u001c2u\u0013\t!\u0014G\u0001\u0003UsB,\u0007\"\u0002\u001c\u0001\t\u0003:\u0014\u0001B:bm\u0016$2!\u000b\u001dB\u0011\u0015IT\u00071\u0001;\u0003\u0005!\bCA\u001e@\u001b\u0005a$B\u0001\u001a>\u0015\tq$\"A\u0005nS:,7M]1gi&\u0011\u0001\t\u0010\u0002\u000f\u001d\n#F+Y4D_6\u0004x.\u001e8e\u0011\u0015\u0011U\u00071\u0001D\u0003\u0011Y\u0017N\u001c3\u0011\u0005\u0011;eB\u0001\fF\u0013\t1u#\u0001\u0006Va\u0012\fG/Z&j]\u0012L!\u0001S%\u0003\u000bY\u000bG.^3\n\u0005)\u000b\"aC#ok6,'/\u0019;j_:DQ\u0001\u0014\u0001\u0005B5\u000b\u0011\u0002\\8bIZ\u000bG.^3\u0015\u0007mqu\nC\u0003:\u0017\u0002\u0007!\bC\u0003C\u0017\u0002\u00071\t")
public interface DataSlotNBT<T> extends DataSlotVal<T>
{
    Type<T> nbtType();
    
    void save(final NBTTagCompound p0, final Enumeration.Value p1);
    
    T loadValue(final NBTTagCompound p0, final Enumeration.Value p1);
}
