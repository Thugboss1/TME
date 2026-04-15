// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.element;

import cofh.core.util.helpers.StringHelper;
import org.lwjgl.opengl.GL11;
import java.util.Collection;
import java.util.LinkedList;
import cofh.core.gui.GuiColor;
import cofh.core.gui.GuiContainerCore;
import cofh.core.gui.element.listbox.IListBoxElement;
import java.util.List;

public class ElementListBox extends ElementBase
{
    public int borderColor;
    public int backgroundColor;
    public int selectedLineColor;
    public int textColor;
    public int selectedTextColor;
    protected int _marginTop;
    protected int _marginLeft;
    protected int _marginRight;
    protected int _marginBottom;
    protected final List<IListBoxElement> _elements;
    protected int _firstIndexDisplayed;
    protected int _selectedIndex;
    protected int scrollHoriz;
    
    public ElementListBox(final GuiContainerCore containerScreen, final int x, final int y, final int width, final int height) {
        super(containerScreen, x, y, width, height);
        this.borderColor = new GuiColor(120, 120, 120, 255).getColor();
        this.backgroundColor = new GuiColor(0, 0, 0, 255).getColor();
        this.selectedLineColor = new GuiColor(0, 0, 0, 255).getColor();
        this.textColor = new GuiColor(150, 150, 150, 255).getColor();
        this.selectedTextColor = new GuiColor(255, 255, 255, 255).getColor();
        this._marginTop = 2;
        this._marginLeft = 2;
        this._marginRight = 2;
        this._marginBottom = 2;
        this._elements = new LinkedList<IListBoxElement>();
    }
    
    public void add(final IListBoxElement element) {
        this._elements.add(element);
    }
    
    public void add(final Collection<? extends IListBoxElement> elements) {
        this._elements.addAll(elements);
    }
    
    public void remove(final IListBoxElement element) {
        final int e = this._elements.indexOf(element);
        if (this._elements.remove(element)) {
            if (e < this._firstIndexDisplayed) {
                --this._firstIndexDisplayed;
            }
            if (e < this._selectedIndex) {
                --this._selectedIndex;
            }
        }
    }
    
    public void removeAt(final int index) {
        final int n = 0;
        this.scrollHoriz = n;
        this._firstIndexDisplayed = n;
        this._selectedIndex = -1;
        this._elements.remove(index);
    }
    
    public void removeAll() {
        this._elements.clear();
    }
    
    public int getInternalWidth() {
        int width = 0;
        for (int i = 0; i < this._elements.size(); ++i) {
            width = Math.max(this._elements.get(i).getWidth(), width);
        }
        return width;
    }
    
    public int getInternalHeight() {
        int height = 0;
        for (int i = 0; i < this._elements.size(); ++i) {
            height += this._elements.get(i).getHeight();
        }
        return height;
    }
    
    public int getContentWidth() {
        return this.sizeX - this._marginLeft - this._marginRight;
    }
    
    public int getContentHeight() {
        return this.sizeY - this._marginTop - this._marginBottom;
    }
    
    public int getContentTop() {
        return this.posY + this._marginTop;
    }
    
    public int getContentLeft() {
        return this.posX + this._marginLeft;
    }
    
    public final int getContentBottom() {
        return this.getContentTop() + this.getContentHeight();
    }
    
    public final int getContentRight() {
        return this.getContentLeft() + this.getContentWidth();
    }
    
    public ElementListBox setTextColor(final Number textColor, final Number selectedTextColor) {
        if (textColor != null) {
            this.textColor = textColor.intValue();
        }
        if (selectedTextColor != null) {
            this.selectedTextColor = selectedTextColor.intValue();
        }
        return this;
    }
    
    public ElementListBox setSelectionColor(final Number selectedLineColor) {
        if (selectedLineColor != null) {
            this.selectedLineColor = selectedLineColor.intValue();
        }
        return this;
    }
    
    public ElementListBox setBackgroundColor(final Number backgroundColor, final Number borderColor) {
        if (backgroundColor != null) {
            this.backgroundColor = backgroundColor.intValue();
        }
        if (borderColor != null) {
            this.borderColor = borderColor.intValue();
        }
        return this;
    }
    
    @Override
    public void drawBackground(final int mouseX, final int mouseY, final float gameTicks) {
        this.drawModalRect(this.posX - 1, this.posY - 1, this.posX + this.sizeX + 1, this.posY + this.sizeY + 1, this.borderColor);
        this.drawModalRect(this.posX, this.posY, this.posX + this.sizeX, this.posY + this.sizeY, this.backgroundColor);
    }
    
    @Override
    public void drawForeground(final int mouseX, final int mouseY) {
        int heightDrawn = 0;
        int nextElement = this._firstIndexDisplayed;
        GL11.glPushMatrix();
        GL11.glDisable(2896);
        GL11.glEnable(2960);
        this.drawStencil(this.getContentLeft(), this.getContentTop(), this.getContentRight(), this.getContentBottom(), 1);
        GL11.glPushMatrix();
        GL11.glTranslated((double)(-this.scrollHoriz), 0.0, 0.0);
        for (int e = this._elements.size(); nextElement < e && heightDrawn <= this.getContentHeight(); heightDrawn += this.drawElement(nextElement, this.getContentLeft(), this.getContentTop() + heightDrawn), ++nextElement) {}
        GL11.glPopMatrix();
        GL11.glDisable(2960);
        GL11.glPopMatrix();
    }
    
    protected int drawElement(final int elementIndex, final int x, final int y) {
        final IListBoxElement element = this._elements.get(elementIndex);
        if (elementIndex == this._selectedIndex) {
            element.draw(this, x, y, this.selectedLineColor, this.selectedTextColor);
        }
        else {
            element.draw(this, x, y, this.backgroundColor, this.textColor);
        }
        return element.getHeight();
    }
    
    @Override
    public boolean onMousePressed(final int mouseX, final int mouseY, final int mouseButton) {
        int heightChecked = 0;
        for (int i = this._firstIndexDisplayed; i < this._elements.size(); ++i) {
            if (heightChecked > this.getContentHeight()) {
                break;
            }
            final int elementHeight = this._elements.get(i).getHeight();
            if (this.getContentTop() + heightChecked <= mouseY && this.getContentTop() + heightChecked + elementHeight >= mouseY) {
                this.setSelectedIndex(i);
                this.onElementClicked(this._elements.get(i));
                break;
            }
            heightChecked += elementHeight;
        }
        return true;
    }
    
    @Override
    public boolean onMouseWheel(final int mouseX, final int mouseY, final int movement) {
        if (StringHelper.isControlKeyDown()) {
            if (movement > 0) {
                this.scrollLeft();
            }
            else if (movement < 0) {
                this.scrollRight();
            }
        }
        else if (movement > 0) {
            this.scrollUp();
        }
        else if (movement < 0) {
            this.scrollDown();
        }
        return true;
    }
    
    public void scrollDown() {
        int heightDisplayed = 0;
        int elementsDisplayed = 0;
        for (int i = this._firstIndexDisplayed; i < this._elements.size() && heightDisplayed + this._elements.get(i).getHeight() <= this.sizeY; heightDisplayed += this._elements.get(i).getHeight(), ++elementsDisplayed, ++i) {}
        if (this._firstIndexDisplayed + elementsDisplayed < this._elements.size()) {
            ++this._firstIndexDisplayed;
        }
        this.onScrollV(this._firstIndexDisplayed);
    }
    
    public void scrollUp() {
        if (this._firstIndexDisplayed > 0) {
            --this._firstIndexDisplayed;
        }
        this.onScrollV(this._firstIndexDisplayed);
    }
    
    public void scrollLeft() {
        this.onScrollH(this.scrollHoriz = Math.max(this.scrollHoriz - 15, 0));
    }
    
    public void scrollRight() {
        this.onScrollH(this.scrollHoriz = Math.min(this.scrollHoriz + 15, this.getLastScrollPositionH()));
    }
    
    public int getLastScrollPosition() {
        int position = this._elements.size() - 1;
        if (position < 0) {
            return 0;
        }
        int heightUsed;
        for (heightUsed = 0; position >= 0 && heightUsed < this.sizeY; heightUsed += this._elements.get(position--).getHeight()) {}
        if (heightUsed > this.sizeY) {
            ++position;
        }
        return position + 1;
    }
    
    public int getLastScrollPositionH() {
        return Math.max(this.getInternalWidth() - this.getContentWidth(), 0);
    }
    
    public int getSelectedIndex() {
        return this._selectedIndex;
    }
    
    public int getIndexOf(final Object value) {
        for (int i = 0; i < this._elements.size(); ++i) {
            if (this._elements.get(i).getValue().equals(value)) {
                return i;
            }
        }
        return -1;
    }
    
    public IListBoxElement getSelectedElement() {
        if (this._selectedIndex == -1 || this._selectedIndex >= this._elements.size()) {
            return null;
        }
        return this._elements.get(this._selectedIndex);
    }
    
    public void setSelectedIndex(final int index) {
        if (index >= -1 && index != this._selectedIndex && index < this._elements.size()) {
            this.onSelectionChanged(this._selectedIndex = index, this.getSelectedElement());
        }
    }
    
    public IListBoxElement getElement(final int index) {
        return this._elements.get(index);
    }
    
    public int getElementCount() {
        return this._elements.size();
    }
    
    public void scrollToV(final int index) {
        if (index >= 0 && index < this._elements.size()) {
            this._firstIndexDisplayed = index;
        }
    }
    
    public void scrollToH(final int index) {
        if (index >= 0 && index <= this.getLastScrollPositionH()) {
            this.scrollHoriz = index;
        }
    }
    
    protected void onElementClicked(final IListBoxElement element) {
    }
    
    protected void onScrollV(final int newStartIndex) {
    }
    
    protected void onScrollH(final int newStartIndex) {
    }
    
    protected void onSelectionChanged(final int newIndex, final IListBoxElement newElement) {
    }
}
