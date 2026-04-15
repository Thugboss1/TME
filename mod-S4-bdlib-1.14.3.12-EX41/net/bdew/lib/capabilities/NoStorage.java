// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities;

import scala.collection.Seq;
import scala.collection.immutable.StringOps;
import scala.Predef$;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import scala.reflect.ScalaSignature;
import net.minecraftforge.common.capabilities.Capability;

@ScalaSignature(bytes = "\u0006\u0001e3A!\u0001\u0002\u0001\u0017\tIaj\\*u_J\fw-\u001a\u0006\u0003\u0007\u0011\tAbY1qC\nLG.\u001b;jKNT!!\u0002\u0004\u0002\u00071L'M\u0003\u0002\b\u0011\u0005!!\rZ3x\u0015\u0005I\u0011a\u00018fi\u000e\u0001QC\u0001\u0007%'\r\u0001Q\"\u0006\t\u0003\u001dMi\u0011a\u0004\u0006\u0003!E\tA\u0001\\1oO*\t!#\u0001\u0003kCZ\f\u0017B\u0001\u000b\u0010\u0005\u0019y%M[3diB\u0019ac\b\u0012\u000f\u0005]iR\"\u0001\r\u000b\u0005\rI\"B\u0001\u000e\u001c\u0003\u0019\u0019w.\\7p]*\u0011A\u0004C\u0001\u000f[&tWm\u0019:bMR4wN]4f\u0013\tq\u0002$\u0001\u0006DCB\f'-\u001b7jifL!\u0001I\u0011\u0003\u0011%\u001bFo\u001c:bO\u0016T!A\b\r\u0011\u0005\r\"C\u0002\u0001\u0003\u0006K\u0001\u0011\rA\n\u0002\u0002)F\u0011q%\f\t\u0003Q-j\u0011!\u000b\u0006\u0002U\u0005)1oY1mC&\u0011A&\u000b\u0002\b\u001d>$\b.\u001b8h!\tAc&\u0003\u00020S\t\u0019\u0011I\\=\t\u000bE\u0002A\u0011\u0001\u001a\u0002\rqJg.\u001b;?)\u0005\u0019\u0004c\u0001\u001b\u0001E5\t!\u0001C\u00037\u0001\u0011\u0005s'\u0001\u0005xe&$XM\u0014\"U)\u0011A\u0004)R$\u0011\u0005erT\"\u0001\u001e\u000b\u0005mb\u0014a\u00018ci*\u0011Q\bC\u0001\n[&tWm\u0019:bMRL!a\u0010\u001e\u0003\u000f9\u0013EKQ1tK\")\u0011)\u000ea\u0001\u0005\u0006Q1-\u00199bE&d\u0017\u000e^=\u0011\u0007]\u0019%%\u0003\u0002E1\tQ1)\u00199bE&d\u0017\u000e^=\t\u000b\u0019+\u0004\u0019\u0001\u0012\u0002\u0011%t7\u000f^1oG\u0016DQ\u0001S\u001bA\u0002%\u000bAa]5eKB\u0011!*T\u0007\u0002\u0017*\u0011A\nP\u0001\u0005kRLG.\u0003\u0002O\u0017\nQQI\\;n\r\u0006\u001c\u0017N\\4\t\u000bA\u0003A\u0011I)\u0002\u000fI,\u0017\r\u001a(C)R)!+\u0016,X1B\u0011\u0001fU\u0005\u0003)&\u0012A!\u00168ji\")\u0011i\u0014a\u0001\u0005\")ai\u0014a\u0001E!)\u0001j\u0014a\u0001\u0013\")1h\u0014a\u0001q\u0001")
public class NoStorage<T> implements Capability.IStorage<T>
{
    public NBTBase writeNBT(final Capability<T> capability, final T instance, final EnumFacing side) {
        throw new UnsupportedOperationException(new StringOps(Predef$.MODULE$.augmentString("Default capability storage for %s should not be used")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { capability.getName() })));
    }
    
    public void readNBT(final Capability<T> capability, final T instance, final EnumFacing side, final NBTBase nbt) {
        throw new UnsupportedOperationException(new StringOps(Predef$.MODULE$.augmentString("Default capability storage for %s should not be used")).format((Seq)Predef$.MODULE$.genericWrapArray((Object)new Object[] { capability.getName() })));
    }
}
