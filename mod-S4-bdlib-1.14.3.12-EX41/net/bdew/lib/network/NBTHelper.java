// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\r;Q!\u0001\u0002\t\u0002-\t\u0011B\u0014\"U\u0011\u0016d\u0007/\u001a:\u000b\u0005\r!\u0011a\u00028fi^|'o\u001b\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0011\u00051iQ\"\u0001\u0002\u0007\u000b9\u0011\u0001\u0012A\b\u0003\u00139\u0013E\u000bS3ma\u0016\u00148CA\u0007\u0011!\t\tB#D\u0001\u0013\u0015\u0005\u0019\u0012!B:dC2\f\u0017BA\u000b\u0013\u0005\u0019\te.\u001f*fM\")q#\u0004C\u00011\u00051A(\u001b8jiz\"\u0012a\u0003\u0005\u000655!\taG\u0001\bi>\u0014\u0015\u0010^3t)\ta\"\u0005E\u0002\u0012;}I!A\b\n\u0003\u000b\u0005\u0013(/Y=\u0011\u0005E\u0001\u0013BA\u0011\u0013\u0005\u0011\u0011\u0015\u0010^3\t\u000b\rJ\u0002\u0019\u0001\u0013\u0002\u0003Q\u0004\"!\n\u0016\u000e\u0003\u0019R!a\n\u0015\u0002\u00079\u0014GO\u0003\u0002*\u0011\u0005IQ.\u001b8fGJ\fg\r^\u0005\u0003W\u0019\u0012aB\u0014\"U)\u0006<7i\\7q_VtG\rC\u0003.\u001b\u0011\u0005a&A\u0005ge>l')\u001f;fgR\u0019AeL\u0019\t\u000bAb\u0003\u0019\u0001\u000f\u0002\u0003YDqA\r\u0017\u0011\u0002\u0003\u00071'A\u0004nCb\u001c\u0016N_3\u0011\u0005E!\u0014BA\u001b\u0013\u0005\rIe\u000e\u001e\u0005\bo5\t\n\u0011\"\u00019\u0003M1'o\\7CsR,7\u000f\n3fM\u0006,H\u000e\u001e\u00133+\u0005I$FA\u001a;W\u0005Y\u0004C\u0001\u001fB\u001b\u0005i$B\u0001 @\u0003%)hn\u00195fG.,GM\u0003\u0002A%\u0005Q\u0011M\u001c8pi\u0006$\u0018n\u001c8\n\u0005\tk$!E;oG\",7m[3e-\u0006\u0014\u0018.\u00198dK\u0002")
public final class NBTHelper
{
    public static int fromBytes$default$2() {
        return NBTHelper$.MODULE$.fromBytes$default$2();
    }
    
    public static NBTTagCompound fromBytes(final byte[] v, final int maxSize) {
        return NBTHelper$.MODULE$.fromBytes(v, maxSize);
    }
    
    public static byte[] toBytes(final NBTTagCompound t) {
        return NBTHelper$.MODULE$.toBytes(t);
    }
}
