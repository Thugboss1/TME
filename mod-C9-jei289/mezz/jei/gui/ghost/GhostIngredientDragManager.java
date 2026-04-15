// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui.ghost;

import java.awt.Rectangle;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.input.IClickedIngredient;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.gui.ingredients.IIngredientListElement;
import mezz.jei.config.Config;
import java.util.Objects;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.Minecraft;
import java.util.ArrayList;
import mezz.jei.api.gui.IGhostIngredientHandler;
import javax.annotation.Nullable;
import java.util.List;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.gui.GuiScreenHelper;

public class GhostIngredientDragManager
{
    private final IGhostIngredientDragSource source;
    private final GuiScreenHelper guiScreenHelper;
    private final IngredientRegistry ingredientRegistry;
    private final List<GhostIngredientReturning> ghostIngredientsReturning;
    @Nullable
    private GhostIngredientDrag<?> ghostIngredientDrag;
    @Nullable
    private Object hoveredIngredient;
    @Nullable
    private List<IGhostIngredientHandler.Target<Object>> hoveredIngredientTargets;
    
    public GhostIngredientDragManager(final IGhostIngredientDragSource source, final GuiScreenHelper guiScreenHelper, final IngredientRegistry ingredientRegistry) {
        this.ghostIngredientsReturning = new ArrayList<GhostIngredientReturning>();
        this.source = source;
        this.guiScreenHelper = guiScreenHelper;
        this.ingredientRegistry = ingredientRegistry;
    }
    
    public void drawTooltips(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (!(minecraft.field_71462_r instanceof GuiContainer)) {
            this.drawGhostIngredientHighlights(minecraft, mouseX, mouseY);
        }
        if (this.ghostIngredientDrag != null) {
            this.ghostIngredientDrag.drawItem(minecraft, mouseX, mouseY);
        }
        this.ghostIngredientsReturning.forEach(returning -> returning.drawItem(minecraft));
        this.ghostIngredientsReturning.removeIf(GhostIngredientReturning::isComplete);
    }
    
    public void drawOnForeground(final Minecraft minecraft, final int mouseX, final int mouseY) {
        this.drawGhostIngredientHighlights(minecraft, mouseX, mouseY);
    }
    
    private void drawGhostIngredientHighlights(final Minecraft minecraft, final int mouseX, final int mouseY) {
        if (this.ghostIngredientDrag != null) {
            this.ghostIngredientDrag.drawTargets(mouseX, mouseY);
        }
        else {
            final IIngredientListElement elementUnderMouse = this.source.getElementUnderMouse();
            final Object hovered = (elementUnderMouse == null) ? null : elementUnderMouse.getIngredient();
            if (!Objects.equals(hovered, this.hoveredIngredient)) {
                this.hoveredIngredient = hovered;
                this.hoveredIngredientTargets = null;
                final GuiScreen currentScreen = minecraft.field_71462_r;
                if (currentScreen != null && hovered != null) {
                    final IGhostIngredientHandler<GuiScreen> handler = this.guiScreenHelper.getGhostIngredientHandler(currentScreen);
                    if (handler != null && handler.shouldHighlightTargets()) {
                        this.hoveredIngredientTargets = handler.getTargets(currentScreen, hovered, false);
                    }
                }
            }
            if (this.hoveredIngredientTargets != null && !Config.isCheatItemsEnabled()) {
                GhostIngredientDrag.drawTargets(mouseX, mouseY, this.hoveredIngredientTargets);
            }
        }
    }
    
    public boolean handleMouseClicked(final int mouseX, final int mouseY) {
        if (this.ghostIngredientDrag != null) {
            final boolean success = this.ghostIngredientDrag.onClick(mouseX, mouseY);
            if (!success) {
                final GhostIngredientReturning<?> returning = GhostIngredientReturning.create(this.ghostIngredientDrag, mouseX, mouseY);
                this.ghostIngredientsReturning.add(returning);
            }
            this.ghostIngredientDrag = null;
            return success;
        }
        return false;
    }
    
    public void stopDrag() {
        if (this.ghostIngredientDrag != null) {
            this.ghostIngredientDrag.stop();
            this.ghostIngredientDrag = null;
        }
    }
    
    public <T extends GuiScreen, V> boolean handleClickGhostIngredient(final T currentScreen, final IClickedIngredient<V> clicked) {
        final IGhostIngredientHandler<T> handler = this.guiScreenHelper.getGhostIngredientHandler(currentScreen);
        if (handler != null) {
            final V ingredient = clicked.getValue();
            final List<IGhostIngredientHandler.Target<V>> targets = handler.getTargets(currentScreen, ingredient, true);
            if (!targets.isEmpty()) {
                final IIngredientRenderer<V> ingredientRenderer = this.ingredientRegistry.getIngredientRenderer(ingredient);
                final Rectangle clickedArea = clicked.getArea();
                this.ghostIngredientDrag = new GhostIngredientDrag<Object>(handler, (List<IGhostIngredientHandler.Target<?>>)targets, ingredientRenderer, ingredient, clickedArea);
                clicked.onClickHandled();
                return true;
            }
        }
        return false;
    }
}
