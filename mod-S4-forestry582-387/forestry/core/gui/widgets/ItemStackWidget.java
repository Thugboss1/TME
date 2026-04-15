// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.widgets;

import net.minecraft.item.ItemStack;

public class ItemStackWidget extends ItemStackWidgetBase
{
    private final ItemStack itemStack;
    
    public ItemStackWidget(final WidgetManager widgetManager, final int xPos, final int yPos, final ItemStack itemStack) {
        super(widgetManager, xPos, yPos);
        this.itemStack = itemStack;
    }
    
    public ItemStack getItemStack() {
        return this.itemStack;
    }
}
