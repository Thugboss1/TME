// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Option;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001U:Q!\u0001\u0002\t\u0002-\t1C\u00127vS\u0012\u0014Vm]8ve\u000e,\u0007*\u001a7qKJT!a\u0001\u0003\u0002\u0011I,7o\\;sG\u0016T!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001\u0001C\u0001\u0007\u000e\u001b\u0005\u0011a!\u0002\b\u0003\u0011\u0003y!a\u0005$mk&$'+Z:pkJ\u001cW\rS3ma\u0016\u00148CA\u0007\u0011!\ra\u0011cE\u0005\u0003%\t\u0011aBU3t_V\u00148-\u001a%fYB,'\u000f\u0005\u0002\r)%\u0011QC\u0001\u0002\u000e\r2,\u0018\u000e\u001a*fg>,(oY3\t\u000b]iA\u0011\u0001\r\u0002\rqJg.\u001b;?)\u0005Y\u0001\"\u0002\u000e\u000e\t\u0003Z\u0012a\u00037pC\u00124%o\\7O\u0005R#\"\u0001\b\u0012\u0011\u0007u\u00013#D\u0001\u001f\u0015\u0005y\u0012!B:dC2\f\u0017BA\u0011\u001f\u0005\u0019y\u0005\u000f^5p]\")1%\u0007a\u0001I\u0005\u0019A/Y4\u0011\u0005\u0015RS\"\u0001\u0014\u000b\u0005\u001dB\u0013a\u00018ci*\u0011\u0011\u0006C\u0001\n[&tWm\u0019:bMRL!a\u000b\u0014\u0003\u001d9\u0013E\u000bV1h\u0007>l\u0007o\\;oI\")Q&\u0004C!]\u0005I1/\u0019<f)>t%\t\u0016\u000b\u0004_I\u001a\u0004CA\u000f1\u0013\t\tdD\u0001\u0003V]&$\b\"B\u0012-\u0001\u0004!\u0003\"\u0002\u001b-\u0001\u0004\u0019\u0012!\u0001:")
public final class FluidResourceHelper
{
    public static void saveToNBT(final NBTTagCompound tag, final FluidResource r) {
        FluidResourceHelper$.MODULE$.saveToNBT(tag, r);
    }
    
    public static Option<FluidResource> loadFromNBT(final NBTTagCompound tag) {
        return FluidResourceHelper$.MODULE$.loadFromNBT(tag);
    }
    
    public static String id() {
        return FluidResourceHelper$.MODULE$.id();
    }
}
