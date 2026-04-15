// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.interact;

import net.minecraftforge.fluids.capability.IFluidHandler;
import scala.collection.immutable.List;
import scala.reflect.ScalaSignature;
import net.bdew.lib.multiblock.tile.TileController;

@ScalaSignature(bytes = "\u0006\u0001Q2q!\u0001\u0002\u0011\u0002G\u0005QB\u0001\u0007D\u0013\u001acW/\u001b3J]B,HO\u0003\u0002\u0004\t\u0005A\u0011N\u001c;fe\u0006\u001cGO\u0003\u0002\u0006\r\u0005QQ.\u001e7uS\ndwnY6\u000b\u0005\u001dA\u0011a\u00017jE*\u0011\u0011BC\u0001\u0005E\u0012,wOC\u0001\f\u0003\rqW\r^\u0002\u0001'\r\u0001a\u0002\u0006\t\u0003\u001fIi\u0011\u0001\u0005\u0006\u0003#\u0019\tA\u0001^5mK&\u00111\u0003\u0005\u0002\r)&dW-\u0012=uK:$W\r\u001a\t\u0003+]i\u0011A\u0006\u0006\u0003#\u0011I!\u0001\u0007\f\u0003\u001dQKG.Z\"p]R\u0014x\u000e\u001c7fe\")!\u0004\u0001D\u00017\u0005iq-\u001a;J]B,H\u000fV1oWN,\u0012\u0001\b\t\u0004;\u001dRcB\u0001\u0010%\u001d\ty\"%D\u0001!\u0015\t\tC\"\u0001\u0004=e>|GOP\u0005\u0002G\u0005)1oY1mC&\u0011QEJ\u0001\ba\u0006\u001c7.Y4f\u0015\u0005\u0019\u0013B\u0001\u0015*\u0005\u0011a\u0015n\u001d;\u000b\u0005\u00152\u0003CA\u00163\u001b\u0005a#BA\u0017/\u0003)\u0019\u0017\r]1cS2LG/\u001f\u0006\u0003_A\naA\u001a7vS\u0012\u001c(BA\u0019\u000b\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!a\r\u0017\u0003\u001b%3E.^5e\u0011\u0006tG\r\\3s\u0001")
public interface CIFluidInput extends TileController
{
    List<IFluidHandler> getInputTanks();
}
