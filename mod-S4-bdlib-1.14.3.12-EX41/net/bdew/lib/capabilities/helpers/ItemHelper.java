// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.capabilities.helpers;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import scala.Option;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.item.ItemStack;
import scala.Function1;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001u<Q!\u0001\u0002\t\u00025\t!\"\u0013;f[\"+G\u000e]3s\u0015\t\u0019A!A\u0004iK2\u0004XM]:\u000b\u0005\u00151\u0011\u0001D2ba\u0006\u0014\u0017\u000e\\5uS\u0016\u001c(BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001\u0001\u0005\u0002\u000f\u001f5\t!AB\u0003\u0011\u0005!\u0005\u0011C\u0001\u0006Ji\u0016l\u0007*\u001a7qKJ\u001c\"a\u0004\n\u0011\u0005M1R\"\u0001\u000b\u000b\u0003U\tQa]2bY\u0006L!a\u0006\u000b\u0003\r\u0005s\u0017PU3g\u0011\u0015Ir\u0002\"\u0001\u001b\u0003\u0019a\u0014N\\5u}Q\tQ\u0002C\u0003\u001d\u001f\u0011\u0005Q$\u0001\biCNLE/Z7IC:$G.\u001a:\u0015\ty\t#\u0006\u000e\t\u0003'}I!\u0001\t\u000b\u0003\u000f\t{w\u000e\\3b]\")!e\u0007a\u0001G\u0005)qo\u001c:mIB\u0011A\u0005K\u0007\u0002K)\u0011!E\n\u0006\u0003O)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005%*#!B,pe2$\u0007\"B\u0016\u001c\u0001\u0004a\u0013a\u00019pgB\u0011QFM\u0007\u0002])\u0011q\u0006M\u0001\u0005[\u0006$\bN\u0003\u00022M\u0005!Q\u000f^5m\u0013\t\u0019dF\u0001\u0005CY>\u001c7\u000eU8t\u0011\u0015)4\u00041\u00017\u0003\u0011\u0019\u0018\u000eZ3\u0011\u0005]BT\"\u0001\u0019\n\u0005e\u0002$AC#ok64\u0015mY5oO\")Ad\u0004C\u0001wQ\u0011a\u0004\u0010\u0005\u0006{i\u0002\rAP\u0001\u0006gR\f7m\u001b\t\u0003\u007f\tk\u0011\u0001\u0011\u0006\u0003\u0003\u001a\nA!\u001b;f[&\u00111\t\u0011\u0002\n\u0013R,Wn\u0015;bG.DQ!R\b\u0005\u0002\u0019\u000babZ3u\u0013R,W\u000eS1oI2,'\u000f\u0006\u0003H%N#\u0006cA\nI\u0015&\u0011\u0011\n\u0006\u0002\u0007\u001fB$\u0018n\u001c8\u0011\u0005-\u0003V\"\u0001'\u000b\u00055s\u0015!B5uK6\u001c(BA(\u000b\u00039i\u0017N\\3de\u00064GOZ8sO\u0016L!!\u0015'\u0003\u0019%KE/Z7IC:$G.\u001a:\t\u000b\t\"\u0005\u0019A\u0012\t\u000b-\"\u0005\u0019\u0001\u0017\t\u000bU\"\u0005\u0019\u0001\u001c\t\u000b\u0015{A\u0011\u0001,\u0015\u0005\u001d;\u0006\"B\u001fV\u0001\u0004q\u0004\"B-\u0010\t\u0003Q\u0016!\u00039vg\"LE/Z7t)\u0015Yf\f\u00192h!\t\u0019B,\u0003\u0002^)\t!QK\\5u\u0011\u0015y\u0006\f1\u0001K\u0003\u00111'o\\7\t\u000b\u0005D\u0006\u0019\u0001&\u0002\u0005Q|\u0007bB2Y!\u0003\u0005\r\u0001Z\u0001\t[\u0006D\u0018\n^3ngB\u00111#Z\u0005\u0003MR\u00111!\u00138u\u0011\u001dA\u0007\f%AA\u0002%\faAZ5mi\u0016\u0014\b\u0003B\nk}yI!a\u001b\u000b\u0003\u0013\u0019+hn\u0019;j_:\f\u0004bB7\u0010#\u0003%\tA\\\u0001\u0014aV\u001c\b.\u0013;f[N$C-\u001a4bk2$HeM\u000b\u0002_*\u0012A\r]\u0016\u0002cB\u0011!o^\u0007\u0002g*\u0011A/^\u0001\nk:\u001c\u0007.Z2lK\u0012T!A\u001e\u000b\u0002\u0015\u0005tgn\u001c;bi&|g.\u0003\u0002yg\n\tRO\\2iK\u000e\\W\r\u001a,be&\fgnY3\t\u000fi|\u0011\u0013!C\u0001w\u0006\u0019\u0002/^:i\u0013R,Wn\u001d\u0013eK\u001a\fW\u000f\u001c;%iU\tAP\u000b\u0002ja\u0002")
public final class ItemHelper
{
    public static Function1<ItemStack, Object> pushItems$default$4() {
        return ItemHelper$.MODULE$.pushItems$default$4();
    }
    
    public static int pushItems$default$3() {
        return ItemHelper$.MODULE$.pushItems$default$3();
    }
    
    public static void pushItems(final IItemHandler from, final IItemHandler to, final int maxItems, final Function1<ItemStack, Object> filter) {
        ItemHelper$.MODULE$.pushItems(from, to, maxItems, filter);
    }
    
    public static Option<IItemHandler> getItemHandler(final ItemStack stack) {
        return ItemHelper$.MODULE$.getItemHandler(stack);
    }
    
    public static Option<IItemHandler> getItemHandler(final World world, final BlockPos pos, final EnumFacing side) {
        return ItemHelper$.MODULE$.getItemHandler(world, pos, side);
    }
    
    public static boolean hasItemHandler(final ItemStack stack) {
        return ItemHelper$.MODULE$.hasItemHandler(stack);
    }
    
    public static boolean hasItemHandler(final World world, final BlockPos pos, final EnumFacing side) {
        return ItemHelper$.MODULE$.hasItemHandler(world, pos, side);
    }
}
