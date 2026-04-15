// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements;

import net.minecraft.item.ItemStack;
import forestry.api.gui.IItemElement;

public class ItemElement extends AbstractItemElement implements IItemElement
{
    private ItemStack stack;
    
    public ItemElement(final int xPos, final int yPos, final ItemStack stack) {
        super(xPos, yPos);
        this.stack = stack;
    }
    
    @Override
    public ItemStack getStack() {
        return this.stack;
    }
    
    @Override
    public IItemElement setStack(final ItemStack stack) {
        this.stack = stack;
        return this;
    }
}
