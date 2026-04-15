// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.resource;

import scala.Option;
import net.minecraft.nbt.NBTTagCompound;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001U:Q!\u0001\u0002\t\u0002-\t!#\u0013;f[J+7o\\;sG\u0016DU\r\u001c9fe*\u00111\u0001B\u0001\te\u0016\u001cx.\u001e:dK*\u0011QAB\u0001\u0004Y&\u0014'BA\u0004\t\u0003\u0011\u0011G-Z<\u000b\u0003%\t1A\\3u\u0007\u0001\u0001\"\u0001D\u0007\u000e\u0003\t1QA\u0004\u0002\t\u0002=\u0011!#\u0013;f[J+7o\\;sG\u0016DU\r\u001c9feN\u0011Q\u0002\u0005\t\u0004\u0019E\u0019\u0012B\u0001\n\u0003\u00059\u0011Vm]8ve\u000e,\u0007*\u001a7qKJ\u0004\"\u0001\u0004\u000b\n\u0005U\u0011!\u0001D%uK6\u0014Vm]8ve\u000e,\u0007\"B\f\u000e\t\u0003A\u0012A\u0002\u001fj]&$h\bF\u0001\f\u0011\u0015QR\u0002\"\u0011\u001c\u0003-aw.\u00193Ge>lgJ\u0011+\u0015\u0005q\u0011\u0003cA\u000f!'5\taDC\u0001 \u0003\u0015\u00198-\u00197b\u0013\t\tcD\u0001\u0004PaRLwN\u001c\u0005\u0006Ge\u0001\r\u0001J\u0001\u0004i\u0006<\u0007CA\u0013+\u001b\u00051#BA\u0014)\u0003\rq'\r\u001e\u0006\u0003S!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005-2#A\u0004(C)R\u000bwmQ8na>,h\u000e\u001a\u0005\u0006[5!\tEL\u0001\ng\u00064X\rV8O\u0005R#2a\f\u001a4!\ti\u0002'\u0003\u00022=\t!QK\\5u\u0011\u0015\u0019C\u00061\u0001%\u0011\u0015!D\u00061\u0001\u0014\u0003\u0005\u0011\b")
public final class ItemResourceHelper
{
    public static void saveToNBT(final NBTTagCompound tag, final ItemResource r) {
        ItemResourceHelper$.MODULE$.saveToNBT(tag, r);
    }
    
    public static Option<ItemResource> loadFromNBT(final NBTTagCompound tag) {
        return ItemResourceHelper$.MODULE$.loadFromNBT(tag);
    }
    
    public static String id() {
        return ItemResourceHelper$.MODULE$.id();
    }
}
