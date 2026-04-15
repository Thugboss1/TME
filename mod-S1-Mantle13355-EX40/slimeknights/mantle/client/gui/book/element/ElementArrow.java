// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.gui.book.element;

import net.minecraft.client.gui.FontRenderer;
import slimeknights.mantle.client.gui.book.GuiArrow;

public class ElementArrow extends ElementButton
{
    protected final GuiArrow button;
    
    public ElementArrow(final int id, final IButtonClickHandler handler, final int x, final int y, final GuiArrow.ArrowType arrowType, final int arrowColor, final int arrowColorHover) {
        super(id, x, y, arrowType.w, arrowType.h, handler);
        this.button = new GuiArrow(id, x, y, arrowType, arrowColor, arrowColorHover);
    }
    
    @Override
    public void draw(final int mouseX, final int mouseY, final float partialTicks, final FontRenderer fontRenderer) {
        this.button.func_191745_a(this.mc, mouseX, mouseY, partialTicks);
    }
}
