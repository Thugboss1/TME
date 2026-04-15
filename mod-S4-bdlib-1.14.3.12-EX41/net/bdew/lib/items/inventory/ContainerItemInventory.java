// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.items.inventory;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;
import scala.reflect.ScalaSignature;
import net.bdew.lib.gui.BaseContainer;

@ScalaSignature(bytes = "\u0006\u0001\u00193A!\u0001\u0002\u0001\u001b\t12i\u001c8uC&tWM]%uK6LeN^3oi>\u0014\u0018P\u0003\u0002\u0004\t\u0005I\u0011N\u001c<f]R|'/\u001f\u0006\u0003\u000b\u0019\tQ!\u001b;f[NT!a\u0002\u0005\u0002\u00071L'M\u0003\u0002\n\u0015\u0005!!\rZ3x\u0015\u0005Y\u0011a\u00018fi\u000e\u00011C\u0001\u0001\u000f!\ty!#D\u0001\u0011\u0015\t\tb!A\u0002hk&L!a\u0005\t\u0003\u001b\t\u000b7/Z\"p]R\f\u0017N\\3s\u0011!)\u0002A!A!\u0002\u00131\u0012aA5omB\u0011q\u0003G\u0007\u0002\u0005%\u0011\u0011D\u0001\u0002\u0015\u0013:4XM\u001c;pefLE/Z7BI\u0006\u0004H/\u001a:\t\u0011m\u0001!\u0011!Q\u0001\nq\ta\u0001\u001d7bs\u0016\u0014\bCA\u000f$\u001b\u0005q\"BA\u000e \u0015\t\u0001\u0013%\u0001\u0004f]RLG/\u001f\u0006\u0003E)\t\u0011\"\\5oK\u000e\u0014\u0018M\u001a;\n\u0005\u0011r\"\u0001D#oi&$\u0018\u0010\u00157bs\u0016\u0014\b\"\u0002\u0014\u0001\t\u00039\u0013A\u0002\u001fj]&$h\bF\u0002)S)\u0002\"a\u0006\u0001\t\u000bU)\u0003\u0019\u0001\f\t\u000bm)\u0003\u0019\u0001\u000f\t\u000b1\u0002A\u0011I\u0017\u0002\u0013Mdw\u000e^\"mS\u000e\\G#\u0002\u00185yy*\u0005CA\u00183\u001b\u0005\u0001$BA\u0019\"\u0003\u0011IG/Z7\n\u0005M\u0002$!C%uK6\u001cF/Y2l\u0011\u0015)4\u00061\u00017\u0003\u001d\u0019Hn\u001c;Ok6\u0004\"a\u000e\u001e\u000e\u0003aR\u0011!O\u0001\u0006g\u000e\fG.Y\u0005\u0003wa\u00121!\u00138u\u0011\u0015i4\u00061\u00017\u0003\u0019\u0011W\u000f\u001e;p]\")qh\u000ba\u0001\u0001\u0006I1\r\\5dWRK\b/\u001a\t\u0003\u0003\u000ek\u0011A\u0011\u0006\u0003\u0007\u0005J!\u0001\u0012\"\u0003\u0013\rc\u0017nY6UsB,\u0007\"B\u000e,\u0001\u0004a\u0002")
public class ContainerItemInventory extends BaseContainer
{
    private final InventoryItemAdapter inv;
    
    @Override
    public ItemStack func_184996_a(final int slotNum, final int button, final ClickType clickType, final EntityPlayer player) {
        if (slotNum > 0 && slotNum < this.field_75151_b.size()) {
            final Slot slot = this.field_75151_b.get(slotNum);
            if (slot.func_75217_a((IInventory)this.inv.player().field_71071_by, this.inv.slot())) {
                return ItemStack.field_190927_a;
            }
        }
        final ClickType swap = ClickType.SWAP;
        if (clickType == null) {
            if (swap != null) {
                return super.func_184996_a(slotNum, button, clickType, player);
            }
        }
        else if (!clickType.equals(swap)) {
            return super.func_184996_a(slotNum, button, clickType, player);
        }
        if (button == this.inv.slot()) {
            return ItemStack.field_190927_a;
        }
        return super.func_184996_a(slotNum, button, clickType, player);
    }
    
    public ContainerItemInventory(final InventoryItemAdapter inv, final EntityPlayer player) {
        super((IInventory)(this.inv = inv));
    }
}
