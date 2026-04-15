// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.adapters;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import scala.Option;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001\u0011;Q!\u0001\u0002\t\u00025\t\u0001#\u00138wK:$xN]=BI\u0006\u0004H/\u001a:\u000b\u0005\r!\u0011\u0001C1eCB$XM]:\u000b\u0005\u00151\u0011\u0001D2ba\u0006\u0014\u0017\u000e\\5uS\u0016\u001c(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000f\u001f5\t!AB\u0003\u0011\u0005!\u0005\u0011C\u0001\tJ]Z,g\u000e^8ss\u0006#\u0017\r\u001d;feN\u0011qB\u0005\t\u0004'Q1R\"\u0001\u0003\n\u0005U!!AC\"ba\u0006#\u0017\r\u001d;feB\u0011q\u0003H\u0007\u00021)\u0011\u0011DG\u0001\u0006SR,Wn\u001d\u0006\u00037)\ta\"\\5oK\u000e\u0014\u0018M\u001a;g_J<W-\u0003\u0002\u001e1\ta\u0011*\u0013;f[\"\u000bg\u000e\u001a7fe\")qd\u0004C\u0001A\u00051A(\u001b8jiz\"\u0012!\u0004\u0005\u0006E=!\teI\u0001\bG\u0006twK]1q)\r!#\u0006\u000e\t\u0003K!j\u0011A\n\u0006\u0002O\u0005)1oY1mC&\u0011\u0011F\n\u0002\b\u0005>|G.Z1o\u0011\u0015Y\u0013\u00051\u0001-\u0003\u0011!\u0018\u000e\\3\u0011\u00055\u0012T\"\u0001\u0018\u000b\u0005=\u0002\u0014A\u0003;jY\u0016,g\u000e^5us*\u0011\u0011GC\u0001\n[&tWm\u0019:bMRL!a\r\u0018\u0003\u0015QKG.Z#oi&$\u0018\u0010C\u00036C\u0001\u0007a'\u0001\u0003tS\u0012,\u0007CA\u001c;\u001b\u0005A$BA\u001d1\u0003\u0011)H/\u001b7\n\u0005mB$AC#ok64\u0015mY5oO\")Qh\u0004C!}\u0005!qO]1q)\ry$i\u0011\t\u0004K\u00013\u0012BA!'\u0005\u0019y\u0005\u000f^5p]\")1\u0006\u0010a\u0001Y!)Q\u0007\u0010a\u0001m\u0001")
public final class InventoryAdapter
{
    public static Option<IItemHandler> wrap(final TileEntity tile, final EnumFacing side) {
        return InventoryAdapter$.MODULE$.wrap(tile, side);
    }
    
    public static boolean canWrap(final TileEntity tile, final EnumFacing side) {
        return InventoryAdapter$.MODULE$.canWrap(tile, side);
    }
    
    public static Option<IItemHandler> wrap(final ItemStack stack) {
        return InventoryAdapter$.MODULE$.wrap(stack);
    }
    
    public static boolean canWrap(final ItemStack stack) {
        return InventoryAdapter$.MODULE$.canWrap(stack);
    }
}
