// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.gui;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import scala.reflect.ScalaSignature;

@ScalaSignature(bytes = "\u0006\u0001q2A!\u0001\u0002\u0001\u0017\tq1\u000b\\8u-\u0006d\u0017\u000eZ1uS:<'BA\u0002\u0005\u0003\r9W/\u001b\u0006\u0003\u000b\u0019\t1\u0001\\5c\u0015\t9\u0001\"\u0001\u0003cI\u0016<(\"A\u0005\u0002\u00079,Go\u0001\u0001\u0014\u0005\u0001a\u0001CA\u0007\u000f\u001b\u0005\u0011\u0011BA\b\u0003\u0005!\u0011\u0015m]3TY>$\b\u0002C\t\u0001\u0005\u0003\u0005\u000b\u0011\u0002\n\u0002\u0007%tg\u000f\u0005\u0002\u001415\tAC\u0003\u0002\u0016-\u0005I\u0011N\u001c<f]R|'/\u001f\u0006\u0003/!\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005e!\"AC%J]Z,g\u000e^8ss\"A1\u0004\u0001B\u0001B\u0003%A$\u0001\u0003tY>$\bCA\u000f!\u001b\u0005q\"\"A\u0010\u0002\u000bM\u001c\u0017\r\\1\n\u0005\u0005r\"aA%oi\"A1\u0005\u0001B\u0001B\u0003%A$A\u0001y\u0011!)\u0003A!A!\u0002\u0013a\u0012!A=\t\u000b\u001d\u0002A\u0011\u0001\u0015\u0002\rqJg.\u001b;?)\u0015I#f\u000b\u0017.!\ti\u0001\u0001C\u0003\u0012M\u0001\u0007!\u0003C\u0003\u001cM\u0001\u0007A\u0004C\u0003$M\u0001\u0007A\u0004C\u0003&M\u0001\u0007A\u0004C\u00030\u0001\u0011\u0005\u0003'A\u0006jg&#X-\u001c,bY&$GCA\u00195!\ti\"'\u0003\u00024=\t9!i\\8mK\u0006t\u0007\"B\u001b/\u0001\u00041\u0014!B:uC\u000e\\\u0007CA\u001c;\u001b\u0005A$BA\u001d\u0017\u0003\u0011IG/Z7\n\u0005mB$!C%uK6\u001cF/Y2l\u0001")
public class SlotValidating extends BaseSlot
{
    public boolean func_75214_a(final ItemStack stack) {
        return this.field_75224_c.func_94041_b(this.getSlotIndex(), stack);
    }
    
    public SlotValidating(final IInventory inv, final int slot, final int x, final int y) {
        super(inv, slot, x, y);
    }
}
