// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import net.minecraft.client.gui.FontRenderer;
import net.ilexiconn.llibrary.LLibrary;
import java.util.Iterator;
import net.ilexiconn.llibrary.server.property.IStringSelectionProperty;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class DropdownButtonElement<T extends IElementGUI> extends Element<T>
{
    private IStringSelectionProperty selected;
    private boolean dropped;
    private int dropdownWidth;
    
    public DropdownButtonElement(final T gui, final float posX, final float posY, final int width, final int height, final IStringSelectionProperty selected) {
        super(gui, posX, posY, width, height);
        this.selected = selected;
        for (final String value : this.selected.getValidStringValues()) {
            final int entryWidth = gui.getFontRenderer().func_78256_a(value) + 5;
            if (entryWidth > this.dropdownWidth) {
                this.dropdownWidth = entryWidth;
            }
        }
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), (this.isEnabled() && (this.isSelected(mouseX, mouseY) || this.dropped)) ? this.getColorScheme().getPrimaryColor() : this.getColorScheme().getSecondaryColor());
        final FontRenderer fontRenderer = this.gui.getFontRenderer();
        final String text = this.selected.getString();
        fontRenderer.func_175065_a(text, this.getPosX() + this.getWidth() / 2 - fontRenderer.func_78256_a(text) / 2, this.getPosY() + this.getHeight() / 2 - fontRenderer.field_78288_b / 2, LLibrary.CONFIG.getTextColor(), false);
        if (this.dropped) {
            this.drawRectangle(this.getPosX(), this.getPosY() + this.getHeight(), this.dropdownWidth, this.selected.getValidStringValues().size() * 12, this.getColorScheme().getSecondaryColor());
            float y = this.getPosY() + this.getHeight() + 2.0f;
            for (final String entry : this.selected.getValidStringValues()) {
                if (this.isEntrySelected(mouseX, mouseY, y)) {
                    this.drawRectangle(this.getPosX(), y - 2.0f, this.dropdownWidth, 12.0, this.getColorScheme().getPrimaryColor());
                }
                fontRenderer.func_175065_a(entry, this.getPosX() + 3.0f, y, LLibrary.CONFIG.getTextColor(), false);
                y += 12.0f;
            }
        }
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (this.isSelected(mouseX, mouseY)) {
            this.dropped = !this.dropped;
            this.gui.playClickSound();
            return true;
        }
        boolean clicked = false;
        if (this.dropped) {
            float y = this.getPosY() + this.getHeight() + 2.0f;
            for (final String value : this.selected.getValidStringValues()) {
                if (this.isEntrySelected(mouseX, mouseY, y) && this.selected.trySetString(value)) {
                    this.gui.playClickSound();
                    clicked = true;
                    break;
                }
                y += 12.0f;
            }
        }
        this.dropped = false;
        return clicked;
    }
    
    public String getSelected() {
        return this.selected.getString();
    }
    
    private boolean isEntrySelected(final float mouseX, final float mouseY, final float y) {
        final float x = this.getPosX() + 3.0f;
        return mouseX >= x && mouseX <= x + this.dropdownWidth && mouseY >= y && mouseY <= y + 12.0f;
    }
}
