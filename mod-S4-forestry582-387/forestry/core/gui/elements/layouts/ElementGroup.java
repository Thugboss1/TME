// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui.elements.layouts;

import forestry.api.gui.IElementLayout;
import forestry.api.gui.IElementLayoutHelper;
import forestry.core.gui.elements.SplitTextElement;
import forestry.api.gui.ITextElement;
import forestry.core.gui.elements.LabelElement;
import forestry.api.gui.GuiElementAlignment;
import forestry.api.gui.style.ITextStyle;
import forestry.api.gui.GuiConstants;
import forestry.api.gui.ILabelElement;
import forestry.core.gui.elements.ItemElement;
import forestry.api.gui.IItemElement;
import net.minecraft.item.ItemStack;
import forestry.core.gui.elements.DrawableElement;
import forestry.core.gui.Drawable;
import javax.annotation.Nullable;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import forestry.api.gui.IGuiElement;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.gui.IElementGroup;
import forestry.core.gui.elements.GuiElement;

@SideOnly(Side.CLIENT)
public class ElementGroup extends GuiElement implements IElementGroup
{
    protected final List<IGuiElement> elements;
    
    public ElementGroup(final int xPos, final int yPos, final int width, final int height) {
        super(xPos, yPos, width, height);
        this.elements = new ArrayList<IGuiElement>();
    }
    
    @Override
    public <E extends IGuiElement> E add(final E element) {
        this.elements.add(element);
        element.setParent(this);
        element.onCreation();
        return element;
    }
    
    @Override
    public <E extends IGuiElement> E remove(final E element) {
        this.elements.remove(element);
        element.onDeletion();
        return element;
    }
    
    @Override
    public void clear() {
        for (final IGuiElement element : new ArrayList(this.elements)) {
            this.remove(element);
        }
    }
    
    @Override
    public List<IGuiElement> getElements() {
        return this.elements;
    }
    
    @Override
    public void drawElement(final int mouseX, final int mouseY) {
        final int mX = mouseX - this.getX();
        final int mY = mouseY - this.getY();
        this.elements.forEach(element -> element.draw(mX, mY));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void updateClient() {
        if (!this.isVisible()) {
            return;
        }
        this.onUpdateClient();
        for (final IGuiElement widget : this.getElements()) {
            widget.updateClient();
        }
    }
    
    @Nullable
    @Override
    public IGuiElement getLastElement() {
        return this.elements.isEmpty() ? null : this.elements.get(this.elements.size() - 1);
    }
    
    public DrawableElement drawable(final Drawable drawable) {
        return this.add(new DrawableElement(drawable));
    }
    
    public DrawableElement drawable(final int x, final int y, final Drawable drawable) {
        return this.add(new DrawableElement(x, y, drawable));
    }
    
    @Override
    public IItemElement item(final int xPos, final int yPos, final ItemStack itemStack) {
        final IItemElement element = new ItemElement(xPos, yPos, itemStack);
        this.add(element);
        return element;
    }
    
    @Override
    public ILabelElement label(final String text) {
        return this.label(text, GuiConstants.DEFAULT_STYLE);
    }
    
    @Override
    public ILabelElement label(final String text, final ITextStyle style) {
        return this.label(text, GuiElementAlignment.TOP_LEFT, style);
    }
    
    @Override
    public ILabelElement label(final String text, final GuiElementAlignment align) {
        return this.label(text, align, GuiConstants.DEFAULT_STYLE);
    }
    
    @Override
    public ILabelElement label(final String text, final GuiElementAlignment align, final ITextStyle textStyle) {
        return this.label(text, -1, 12, align, textStyle);
    }
    
    @Override
    public ILabelElement label(final String text, final int width, final int height, final GuiElementAlignment align, final ITextStyle textStyle) {
        return this.label(text, 0, 0, width, height, align, textStyle);
    }
    
    @Override
    public ILabelElement label(final String text, final int x, final int y, final int width, final int height, final GuiElementAlignment align, final ITextStyle textStyle) {
        return this.add(new LabelElement(x, y, width, height, text, align, textStyle));
    }
    
    @Override
    public ITextElement splitText(final String text, final int width) {
        return this.splitText(text, width, GuiConstants.DEFAULT_STYLE);
    }
    
    @Override
    public ITextElement splitText(final String text, final int width, final ITextStyle textStyle) {
        return this.splitText(text, width, GuiElementAlignment.TOP_LEFT, textStyle);
    }
    
    @Override
    public ITextElement splitText(final String text, final int width, final GuiElementAlignment align, final ITextStyle textStyle) {
        return this.splitText(text, 0, 0, width, align, textStyle);
    }
    
    @Override
    public ITextElement splitText(final String text, final int x, final int y, final int width, final GuiElementAlignment align, final ITextStyle textStyle) {
        return this.add(new SplitTextElement(x, y, width, text, align, textStyle));
    }
    
    @Override
    public AbstractElementLayout vertical(final int xPos, final int yPos, final int width) {
        return this.add(new VerticalLayout(xPos, yPos, width));
    }
    
    @Override
    public AbstractElementLayout vertical(final int width) {
        return this.add(new VerticalLayout(0, 0, width));
    }
    
    @Override
    public AbstractElementLayout horizontal(final int xPos, final int yPos, final int height) {
        return this.add(new HorizontalLayout(xPos, yPos, height));
    }
    
    @Override
    public AbstractElementLayout horizontal(final int height) {
        return this.add(new HorizontalLayout(0, 0, height));
    }
    
    @Override
    public ElementGroup pane(final int xPos, final int yPos, final int width, final int height) {
        return this.add(new PaneLayout(xPos, yPos, width, height));
    }
    
    @Override
    public ElementGroup pane(final int width, final int height) {
        return this.add(new PaneLayout(0, 0, width, height));
    }
    
    @Override
    public ElementLayoutHelper layoutHelper(final IElementLayoutHelper.LayoutFactory layoutFactory, final int width, final int height) {
        return new ElementLayoutHelper(layoutFactory, width, height, this);
    }
}
