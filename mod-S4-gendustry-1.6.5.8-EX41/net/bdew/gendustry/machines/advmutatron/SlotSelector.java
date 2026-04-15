// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.machines.advmutatron;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.SlotClickable;
import net.minecraft.inventory.Slot;

@ScalaSignature(bytes = "\u0006\u0001e3A!\u0001\u0002\u0001\u001b\ta1\u000b\\8u'\u0016dWm\u0019;pe*\u00111\u0001B\u0001\fC\u00124X.\u001e;biJ|gN\u0003\u0002\u0006\r\u0005AQ.Y2iS:,7O\u0003\u0002\b\u0011\u0005Iq-\u001a8ekN$(/\u001f\u0006\u0003\u0013)\tAA\u00193fo*\t1\"A\u0002oKR\u001c\u0001aE\u0002\u0001\u001dY\u0001\"a\u0004\u000b\u000e\u0003AQ!!\u0005\n\u0002\u0013%tg/\u001a8u_JL(BA\n\u000b\u0003%i\u0017N\\3de\u00064G/\u0003\u0002\u0016!\t!1\u000b\\8u!\t9B$D\u0001\u0019\u0015\tI\"$A\u0002hk&T!a\u0007\u0005\u0002\u00071L'-\u0003\u0002\u001e1\ti1\u000b\\8u\u00072L7m[1cY\u0016D\u0001b\b\u0001\u0003\u0002\u0003\u0006I\u0001I\u0001\u0004S:4\bCA\u0011#\u001b\u0005\u0011\u0011BA\u0012\u0003\u0005=!\u0016\u000e\\3NkR\fGO]8o\u0003\u00124\b\u0002C\u0013\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0014\u0002\tMdw\u000e\u001e\t\u0003O)j\u0011\u0001\u000b\u0006\u0002S\u0005)1oY1mC&\u00111\u0006\u000b\u0002\u0004\u0013:$\b\u0002C\u0017\u0001\u0005\u0003\u0005\u000b\u0011\u0002\u0014\u0002\u0003aD\u0001b\f\u0001\u0003\u0002\u0003\u0006IAJ\u0001\u0002s\")\u0011\u0007\u0001C\u0001e\u00051A(\u001b8jiz\"Ra\r\u001b6m]\u0002\"!\t\u0001\t\u000b}\u0001\u0004\u0019\u0001\u0011\t\u000b\u0015\u0002\u0004\u0019\u0001\u0014\t\u000b5\u0002\u0004\u0019\u0001\u0014\t\u000b=\u0002\u0004\u0019\u0001\u0014\t\u000be\u0002A\u0011\t\u001e\u0002\u000f=t7\t\\5dWR!1(\u0011$I!\tat(D\u0001>\u0015\tq$#\u0001\u0003ji\u0016l\u0017B\u0001!>\u0005%IE/Z7Ti\u0006\u001c7\u000eC\u0003Cq\u0001\u00071)A\u0005dY&\u001c7\u000eV=qKB\u0011q\u0002R\u0005\u0003\u000bB\u0011\u0011b\u00117jG.$\u0016\u0010]3\t\u000b\u001dC\u0004\u0019\u0001\u0014\u0002\r\t,H\u000f^8o\u0011\u0015I\u0005\b1\u0001K\u0003\u0019\u0001H.Y=feB\u00111jT\u0007\u0002\u0019*\u0011\u0011*\u0014\u0006\u0003\u001dJ\ta!\u001a8uSRL\u0018B\u0001)M\u00051)e\u000e^5usBc\u0017-_3s\u0011\u0015\u0011\u0006\u0001\"\u0011T\u0003-I7/\u0013;f[Z\u000bG.\u001b3\u0015\u0005Q;\u0006CA\u0014V\u0013\t1\u0006FA\u0004C_>dW-\u00198\t\u000ba\u000b\u0006\u0019A\u001e\u0002\u000bM$\u0018mY6")
public class SlotSelector extends Slot implements SlotClickable
{
    private final TileMutatronAdv inv;
    
    public ItemStack onClick(final ClickType clickType, final int button, final EntityPlayer player) {
        if (button == 0) {
            final ClickType pickup = ClickType.PICKUP;
            if (clickType == null) {
                if (pickup != null) {
                    return ItemStack.field_190927_a;
                }
            }
            else if (!clickType.equals(pickup)) {
                return ItemStack.field_190927_a;
            }
            if (!this.inv.func_145831_w().field_72995_K && !this.inv.isWorking() && this.func_75216_d()) {
                this.inv.setMutation(this.getSlotIndex());
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return false;
    }
    
    public SlotSelector(final TileMutatronAdv inv, final int slot, final int x, final int y) {
        super((IInventory)(this.inv = inv), slot, x, y);
    }
}
