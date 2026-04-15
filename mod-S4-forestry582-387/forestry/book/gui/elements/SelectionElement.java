// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.gui.elements;

import forestry.book.gui.GuiForesterBook;
import forestry.api.gui.GuiConstants;
import forestry.core.gui.elements.GuiElementFactory;
import forestry.api.gui.GuiElementAlignment;
import forestry.core.gui.elements.layouts.ElementGroup;
import javax.annotation.Nullable;
import forestry.core.gui.elements.ButtonElement;
import forestry.core.gui.Drawable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.gui.elements.layouts.PaneLayout;

@SideOnly(Side.CLIENT)
public abstract class SelectionElement<R> extends PaneLayout
{
    private static final Drawable CRAFTING_COUNT;
    private static final Drawable RIGHT_BUTTON;
    private static final Drawable LEFT_BUTTON;
    private int index;
    @Nullable
    protected final ButtonElement leftButton;
    @Nullable
    protected final ButtonElement rightButton;
    @Nullable
    protected final ElementGroup text;
    protected final ElementGroup selectedElement;
    protected final R[] recipes;
    
    protected SelectionElement(final int xPos, final int yPos, final int width, final int height, final R[] recipes) {
        this(xPos, yPos, width, height, recipes, 0);
    }
    
    protected SelectionElement(final int xPos, final int yPos, final int width, final int height, final R[] recipes, final int yOffset) {
        super(xPos, yPos, width, height + ((recipes.length > 1) ? 16 : 0));
        this.index = -1;
        this.recipes = recipes;
        if (recipes.length > 1) {
            this.drawable(0, 0, SelectionElement.CRAFTING_COUNT).setAlign(GuiElementAlignment.BOTTOM_CENTER);
            this.text = this.pane(width, this.height);
            (this.leftButton = this.add(new ButtonElement(-27, -2, SelectionElement.LEFT_BUTTON, e -> this.setIndex(this.index - 1)))).setAlign(GuiElementAlignment.BOTTOM_CENTER);
            (this.rightButton = this.add(new ButtonElement(27, -2, SelectionElement.RIGHT_BUTTON, e -> this.setIndex(this.index + 1)))).setAlign(GuiElementAlignment.BOTTOM_CENTER);
        }
        else {
            this.text = null;
            this.leftButton = null;
            this.rightButton = null;
        }
        this.selectedElement = GuiElementFactory.INSTANCE.createPane(0, 2, width, this.height);
    }
    
    protected final void setIndex(final int index) {
        if (index == this.index || index >= this.recipes.length || index < 0) {
            return;
        }
        this.index = index;
        this.selectedElement.clear();
        this.onIndexUpdate(index, this.recipes[index]);
        if (this.text != null) {
            this.text.clear();
            this.text.label(index + 1 + "/" + this.recipes.length, GuiElementAlignment.BOTTOM_CENTER, GuiConstants.BLACK_STYLE).setYPosition(2);
        }
        if (this.leftButton != null) {
            this.leftButton.setEnabled(index > 0);
        }
        if (this.rightButton != null) {
            this.rightButton.setEnabled(index < this.recipes.length - 1);
        }
    }
    
    protected abstract void onIndexUpdate(final int p0, final R p1);
    
    static {
        CRAFTING_COUNT = new Drawable(GuiForesterBook.TEXTURE, 104, 181, 34, 14);
        RIGHT_BUTTON = new Drawable(GuiForesterBook.TEXTURE, 138, 181, 10, 9);
        LEFT_BUTTON = new Drawable(GuiForesterBook.TEXTURE, 148, 181, 10, 9);
    }
}
