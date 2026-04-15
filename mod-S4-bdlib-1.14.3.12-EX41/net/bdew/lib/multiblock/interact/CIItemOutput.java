// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.interact;

import net.minecraft.inventory.IInventory;
import scala.reflect.ScalaSignature;
import net.bdew.lib.multiblock.tile.TileController;

@ScalaSignature(bytes = "\u0006\u0001I2q!\u0001\u0002\u0011\u0002G\u0005QB\u0001\u0007D\u0013&#X-\\(viB,HO\u0003\u0002\u0004\t\u0005A\u0011N\u001c;fe\u0006\u001cGO\u0003\u0002\u0006\r\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001a\u0002\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0003#\u0019\tA\u0001^5mK&\u00111\u0003\u0005\u0002\r)&dW-\u0012=uK:$W\r\u001a\t\u0003+]i\u0011A\u0006\u0006\u0003#\u0011I!\u0001\u0007\f\u0003\u001dQKG.Z\"p]R\u0014x\u000e\u001c7fe\")!\u0004\u0001D\u00017\u00051r-\u001a;Ji\u0016lw*\u001e;qkRLeN^3oi>\u0014\u00180F\u0001\u001d!\ti\"%D\u0001\u001f\u0015\ty\u0002%A\u0005j]Z,g\u000e^8ss*\u0011\u0011EC\u0001\n[&tWm\u0019:bMRL!a\t\u0010\u0003\u0015%KeN^3oi>\u0014\u0018\u0010C\u0003&\u0001\u0019\u0005a%A\u000bdC:|U\u000f\u001e9vi&#X-\u001c$s_6\u001cFn\u001c;\u0015\u0005\u001dj\u0003C\u0001\u0015,\u001b\u0005I#\"\u0001\u0016\u0002\u000bM\u001c\u0017\r\\1\n\u00051J#a\u0002\"p_2,\u0017M\u001c\u0005\u0006]\u0011\u0002\raL\u0001\u0005g2|G\u000f\u0005\u0002)a%\u0011\u0011'\u000b\u0002\u0004\u0013:$\b")
public interface CIItemOutput extends TileController
{
    IInventory getItemOutputInventory();
    
    boolean canOutputItemFromSlot(final int p0);
}
