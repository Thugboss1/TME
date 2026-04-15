// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.gui;

import appeng.api.storage.data.IAEItemStack;
import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import java.text.NumberFormat;
import java.util.Locale;
import appeng.core.localization.ButtonToolTips;
import appeng.core.AEConfig;
import appeng.client.me.SlotME;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;

public abstract class AEBaseMEGui extends AEBaseGui
{
    public AEBaseMEGui(final Container container) {
        super(container);
    }
    
    protected void func_146285_a(final ItemStack stack, final int x, final int y) {
        final Slot s = this.getSlot(x, y);
        if (s instanceof SlotME && !stack.func_190926_b()) {
            final int bigNumber = AEConfig.instance().useTerminalUseLargeFont() ? 999 : 9999;
            IAEItemStack myStack = null;
            final List<String> currentToolTip = this.func_191927_a(stack);
            try {
                final SlotME theSlotField = (SlotME)s;
                myStack = theSlotField.getAEStack();
            }
            catch (final Throwable t) {}
            if (myStack != null) {
                if (myStack.getStackSize() > bigNumber || (myStack.getStackSize() > 1L && stack.func_77951_h())) {
                    final String local = ButtonToolTips.ItemsStored.getLocal();
                    final String formattedAmount = NumberFormat.getNumberInstance(Locale.US).format(myStack.getStackSize());
                    final String format = String.format(local, formattedAmount);
                    currentToolTip.add(TextFormatting.GRAY + format);
                }
                if (myStack.getCountRequestable() > 0L) {
                    final String local = ButtonToolTips.ItemsRequestable.getLocal();
                    final String formattedAmount = NumberFormat.getNumberInstance(Locale.US).format(myStack.getCountRequestable());
                    final String format = String.format(local, formattedAmount);
                    currentToolTip.add(format);
                }
                this.drawHoveringText((List)currentToolTip, x, y, this.field_146289_q);
                return;
            }
            if (stack.func_190916_E() > bigNumber) {
                final String local = ButtonToolTips.ItemsStored.getLocal();
                final String formattedAmount = NumberFormat.getNumberInstance(Locale.US).format(stack.func_190916_E());
                final String format = String.format(local, formattedAmount);
                currentToolTip.add(TextFormatting.GRAY + format);
                this.drawHoveringText((List)currentToolTip, x, y, this.field_146289_q);
                return;
            }
        }
        super.func_146285_a(stack, x, y);
    }
}
