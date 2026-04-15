// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.ilexiconn.llibrary.LLibrary;
import net.ilexiconn.llibrary.server.property.IBooleanProperty;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class CheckboxElement<T extends IElementGUI> extends Element<T>
{
    public final IBooleanProperty selected;
    
    public CheckboxElement(final T gui, final float posX, final float posY, final boolean selected) {
        this(gui, posX, posY, new IBooleanProperty.WithState(selected));
    }
    
    public CheckboxElement(final T gui, final float posX, final float posY, final IBooleanProperty selected) {
        super(gui, posX, posY, 12, 12);
        this.selected = selected;
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        if (this.isEnabled()) {
            this.drawRectangle(this.getPosX() + 1.0f, this.getPosY() + 1.0f, this.getWidth() - 1, this.getHeight() - 1, LLibrary.CONFIG.getSecondaryColor());
        }
        else {
            this.drawRectangle(this.getPosX() + 1.0f, this.getPosY() + 1.0f, this.getWidth() - 1, this.getHeight() - 1, LLibrary.CONFIG.getTertiaryColor());
        }
        if (this.selected.getBoolean()) {
            this.drawRectangle(this.getPosX() + 3.0f, this.getPosY() + 3.0f, this.getWidth() - 5, this.getHeight() - 5, LLibrary.CONFIG.getTextColor());
        }
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (button == 0 && super.isSelected(mouseX, mouseY)) {
            if (this.selected.trySetBoolean(!this.selected.getBoolean())) {
                this.gui.playClickSound();
            }
            return true;
        }
        return false;
    }
    
    public CheckboxElement<T> withSelection(final boolean selected) {
        this.selected.trySetBoolean(selected);
        return this;
    }
    
    public boolean isSelected() {
        return this.selected.getBoolean();
    }
}
