// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.client.gui.element;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.ilexiconn.llibrary.LLibrary;
import org.lwjgl.input.Mouse;
import net.minecraft.client.gui.ScaledResolution;
import net.ilexiconn.llibrary.client.ClientProxy;
import org.lwjgl.opengl.GL11;
import java.util.function.Function;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ListElement<T extends IElementGUI> extends Element<T>
{
    private List<String> entries;
    private Function<ListElement<T>, Boolean> function;
    private ScrollbarElement<T> scrollbar;
    private int entryHeight;
    private int selectedEntry;
    
    public ListElement(final T gui, final float posX, final float posY, final int width, final int height, final List<String> entries, final Function<ListElement<T>, Boolean> function) {
        this(gui, posX, posY, width, height, entries, 13, (Function<ListElement<IElementGUI>, Boolean>)function);
    }
    
    public ListElement(final T handler, final float posX, final float posY, final int width, final int height, final List<String> entries, final int entryHeight, final Function<ListElement<T>, Boolean> function) {
        super(handler, posX, posY, width, height);
        this.selectedEntry = -1;
        this.entries = entries;
        this.function = function;
        this.entryHeight = entryHeight;
    }
    
    @Override
    public void init() {
        this.scrollbar = new ScrollbarElement<T>(this, () -> this.getWidth() - 8.0f, () -> 2.0f, () -> this.getHeight() - 3.0f, this.entryHeight, () -> this.entries.size());
    }
    
    @Override
    public void render(final float mouseX, final float mouseY, final float partialTicks) {
        this.drawRectangle(this.getPosX(), this.getPosY(), this.getWidth(), this.getHeight(), this.getColorScheme().getSecondaryColor());
        final FontRenderer fontRenderer = this.gui.getFontRenderer();
        float y = -this.scrollbar.getScrollOffset();
        GL11.glEnable(3089);
        final ScaledResolution scaledResolution = new ScaledResolution(ClientProxy.MINECRAFT);
        final int scaleFactor = scaledResolution.func_78325_e();
        GL11.glScissor((int)(this.getPosX() * scaleFactor), (int)((this.gui.getHeight() - (this.getPosY() + this.getHeight()) + 2.0f) * scaleFactor), this.getWidth() * scaleFactor, (this.getHeight() - 4) * scaleFactor);
        int entryIndex = 0;
        for (final String entry : this.entries) {
            final float entryX = this.getPosX() + 2.0f;
            final float entryY = this.getPosY() + y + 1.0f;
            final float entryWidth = (float)(this.getWidth() - 6);
            final boolean selected = this.isSelected(this.getPosX(), this.getPosY() + y, entryWidth, (float)this.entryHeight, mouseX, mouseY) && !this.scrollbar.isScrolling();
            final boolean clickSelecting = selected && Mouse.isButtonDown(0);
            if (this.selectedEntry == entryIndex) {
                this.drawRectangle(entryX, entryY, entryWidth, this.entryHeight, clickSelecting ? LLibrary.CONFIG.getAccentColor() : LLibrary.CONFIG.getDarkAccentColor());
            }
            else {
                this.drawRectangle(entryX, entryY, entryWidth, this.entryHeight, selected ? LLibrary.CONFIG.getAccentColor() : this.getColorScheme().getSecondaryColor());
            }
            fontRenderer.func_175065_a(entry, entryX + 2.0f, entryY - fontRenderer.field_78288_b / 2 + this.entryHeight / 2, LLibrary.CONFIG.getTextColor(), false);
            y += this.entryHeight;
            ++entryIndex;
        }
        GL11.glDisable(3089);
        this.drawRectangle(this.getPosX() + this.getWidth() - 9.0f, this.getPosY() + 1.0f, 6.0, this.getHeight() - 2, this.getColorScheme().getPrimaryColor());
    }
    
    @Override
    public boolean mouseClicked(final float mouseX, final float mouseY, final int button) {
        if (this.isSelected(mouseX, mouseY)) {
            float y = -this.scrollbar.getScrollOffset();
            for (int entryIndex = 0; entryIndex < this.entries.size(); ++entryIndex) {
                final float entryX = this.getPosX() + 2.0f;
                final float entryY = this.getPosY() + y + 1.0f;
                final float entryWidth = (float)(this.getWidth() - this.entryHeight);
                if (this.isSelected(entryX, entryY, entryWidth, (float)this.entryHeight, mouseX, mouseY)) {
                    final int previousSelected = this.selectedEntry;
                    this.selectedEntry = entryIndex;
                    if (this.function.apply(this)) {
                        this.gui.playClickSound();
                    }
                    else {
                        this.selectedEntry = previousSelected;
                    }
                    return true;
                }
                y += this.entryHeight;
            }
        }
        return false;
    }
    
    private boolean isSelected(final float entryX, final float entryY, final float entryWidth, final float entryHeight, final float mouseX, final float mouseY) {
        return this.gui.isElementOnTop(this) && mouseX > entryX && mouseX < entryX + entryWidth && mouseY > entryY && mouseY < entryY + entryHeight;
    }
    
    public int getSelectedIndex() {
        return this.selectedEntry;
    }
    
    public void setSelectedIndex(final int selectedIndex) {
        this.selectedEntry = selectedIndex;
    }
    
    public String getSelectedEntry() {
        return this.entries.get(this.selectedEntry);
    }
    
    public ListElement<T> withPersistence(final boolean persistent) {
        this.selectedEntry = 0;
        return this;
    }
}
