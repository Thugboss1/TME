// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.render;

import javax.annotation.Nullable;
import java.awt.Rectangle;

public class IngredientListSlot
{
    private final Rectangle area;
    private final int padding;
    private boolean blocked;
    @Nullable
    private IngredientRenderer ingredientRenderer;
    
    public IngredientListSlot(final int xPosition, final int yPosition, final int padding) {
        this.blocked = false;
        this.padding = padding;
        final int size = 16 + 2 * padding;
        this.area = new Rectangle(xPosition, yPosition, size, size);
    }
    
    @Nullable
    public IngredientRenderer getIngredientRenderer() {
        return this.ingredientRenderer;
    }
    
    public void clear() {
        this.ingredientRenderer = null;
    }
    
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.ingredientRenderer != null && this.area.contains(mouseX, mouseY);
    }
    
    public void setIngredientRenderer(final IngredientRenderer ingredientRenderer) {
        (this.ingredientRenderer = ingredientRenderer).setArea(this.area);
        ingredientRenderer.setPadding(this.padding);
    }
    
    public Rectangle getArea() {
        return this.area;
    }
    
    public void setBlocked(final boolean blocked) {
        this.blocked = blocked;
    }
    
    public boolean isBlocked() {
        return this.blocked;
    }
}
