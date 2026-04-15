// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import scala.runtime.TraitSetter;
import scala.reflect.ScalaSignature;
import net.minecraft.inventory.ISidedInventory;

@ScalaSignature(bytes = "\u0006\u0001u3q!\u0001\u0002\u0011\u0002\u0007\u0005QB\u0001\bTS\u0012,G-\u00138wK:$xN]=\u000b\u0005\r!\u0011!C5om\u0016tGo\u001c:z\u0015\t)a!\u0001\u0003uS2,'BA\u0004\t\u0003\ra\u0017N\u0019\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001a\u0005\u0003\u0001\u001dYQ\u0002CA\b\u0015\u001b\u0005\u0001\"BA\t\u0013\u0003\u0011a\u0017M\\4\u000b\u0003M\tAA[1wC&\u0011Q\u0003\u0005\u0002\u0007\u001f\nTWm\u0019;\u0011\u0005]AR\"\u0001\u0002\n\u0005e\u0011!!\u0004\"bg\u0016LeN^3oi>\u0014\u0018\u0010\u0005\u0002\u001c?5\tAD\u0003\u0002\u0004;)\u0011aDC\u0001\n[&tWm\u0019:bMRL!\u0001\t\u000f\u0003\u001f%\u001b\u0016\u000eZ3e\u0013:4XM\u001c;pefDQA\t\u0001\u0005\u0002\r\na\u0001J5oSR$C#\u0001\u0013\u0011\u0005\u0015BS\"\u0001\u0014\u000b\u0003\u001d\nQa]2bY\u0006L!!\u000b\u0014\u0003\tUs\u0017\u000e\u001e\u0005\bW\u0001\u0001\r\u0011\"\u0001-\u0003)\tG\u000e\\8x'&$W\rZ\u000b\u0002[A\u0011QEL\u0005\u0003_\u0019\u0012qAQ8pY\u0016\fg\u000eC\u00042\u0001\u0001\u0007I\u0011\u0001\u001a\u0002\u001d\u0005dGn\\<TS\u0012,Gm\u0018\u0013fcR\u0011Ae\r\u0005\biA\n\t\u00111\u0001.\u0003\rAH%\r\u0005\u0007m\u0001\u0001\u000b\u0015B\u0017\u0002\u0017\u0005dGn\\<TS\u0012,G\r\t\u0005\u0006q\u0001!\t%O\u0001\u0010O\u0016$8\u000b\\8ug\u001a{'OR1dKR\u0011!\b\u0011\t\u0004Kmj\u0014B\u0001\u001f'\u0005\u0015\t%O]1z!\t)c(\u0003\u0002@M\t\u0019\u0011J\u001c;\t\u000b\u0005;\u0004\u0019\u0001\"\u0002\tMLG-\u001a\t\u0003\u0007\u001ak\u0011\u0001\u0012\u0006\u0003\u000bv\tA!\u001e;jY&\u0011q\t\u0012\u0002\u000b\u000b:,XNR1dS:<\u0007\"B%\u0001\t\u0003R\u0015AD2b]\u0016CHO]1di&#X-\u001c\u000b\u0005[-kU\u000bC\u0003M\u0011\u0002\u0007Q(\u0001\u0003tY>$\b\"\u0002(I\u0001\u0004y\u0015!B:uC\u000e\\\u0007C\u0001)T\u001b\u0005\t&B\u0001*\u001e\u0003\u0011IG/Z7\n\u0005Q\u000b&!C%uK6\u001cF/Y2l\u0011\u00151\u0006\n1\u0001C\u0003%!\u0017N]3di&|g\u000eC\u0003Y\u0001\u0011\u0005\u0013,A\u0007dC:Len]3si&#X-\u001c\u000b\u0005[i[F\fC\u0003M/\u0002\u0007Q\bC\u0003O/\u0002\u0007q\nC\u0003W/\u0002\u0007!\t")
public interface SidedInventory extends BaseInventory, ISidedInventory
{
    boolean allowSided();
    
    @TraitSetter
    void allowSided_$eq(final boolean p0);
    
    int[] func_180463_a(final EnumFacing p0);
    
    boolean func_180461_b(final int p0, final ItemStack p1, final EnumFacing p2);
    
    boolean func_180462_a(final int p0, final ItemStack p1, final EnumFacing p2);
}
