// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.recipes;

import java.util.List;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.gui.GuiHelper;
import mezz.jei.Internal;
import net.minecraft.client.Minecraft;
import mezz.jei.api.recipe.IRecipeCategory;
import net.minecraftforge.fml.client.config.HoverChecker;
import mezz.jei.input.IMouseHandler;

public abstract class RecipeGuiTab implements IMouseHandler
{
    public static final int TAB_HEIGHT = 24;
    public static final int TAB_WIDTH = 24;
    protected final int x;
    protected final int y;
    private final HoverChecker hoverChecker;
    
    public RecipeGuiTab(final int x, final int y) {
        this.x = x;
        this.y = y;
        this.hoverChecker = new HoverChecker(y, y + 24, x, x + 24, 0);
    }
    
    @Override
    public boolean isMouseOver(final int mouseX, final int mouseY) {
        return this.hoverChecker.checkHover(mouseX, mouseY);
    }
    
    @Override
    public boolean handleMouseScrolled(final int mouseX, final int mouseY, final int scrollDelta) {
        return false;
    }
    
    public abstract boolean isSelected(final IRecipeCategory p0);
    
    public void draw(final Minecraft minecraft, final boolean selected, final int mouseX, final int mouseY) {
        final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
        final IDrawable tab = selected ? guiHelper.getTabSelected() : guiHelper.getTabUnselected();
        tab.draw(minecraft, this.x, this.y);
    }
    
    public abstract List<String> getTooltip();
}
