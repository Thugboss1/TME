// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import mezz.jei.config.Config;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import mezz.jei.util.Translator;
import org.apache.logging.log4j.Level;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraftforge.client.event.GuiContainerEvent;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.client.event.GuiScreenEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import mezz.jei.config.OverlayToggleEvent;
import java.time.Duration;
import mezz.jei.util.Log;
import mezz.jei.util.LimitedLogger;
import mezz.jei.recipes.RecipeRegistry;
import mezz.jei.gui.overlay.bookmarks.LeftAreaDispatcher;
import mezz.jei.gui.overlay.IngredientListOverlay;

public class GuiEventHandler
{
    private final IngredientListOverlay ingredientListOverlay;
    private final GuiScreenHelper guiScreenHelper;
    private final LeftAreaDispatcher leftAreaDispatcher;
    private final RecipeRegistry recipeRegistry;
    private final LimitedLogger missingBackgroundLogger;
    private boolean drawnOnBackground;
    
    public GuiEventHandler(final GuiScreenHelper guiScreenHelper, final LeftAreaDispatcher leftAreaDispatcher, final IngredientListOverlay ingredientListOverlay, final RecipeRegistry recipeRegistry) {
        this.missingBackgroundLogger = new LimitedLogger(Log.get(), Duration.ofHours(1L));
        this.drawnOnBackground = false;
        this.guiScreenHelper = guiScreenHelper;
        this.leftAreaDispatcher = leftAreaDispatcher;
        this.ingredientListOverlay = ingredientListOverlay;
        this.recipeRegistry = recipeRegistry;
    }
    
    @SubscribeEvent
    public void onOverlayToggle(final OverlayToggleEvent event) {
        final GuiScreen currentScreen = Minecraft.func_71410_x().field_71462_r;
        this.ingredientListOverlay.updateScreen(currentScreen, true);
        this.leftAreaDispatcher.updateScreen(currentScreen, false);
    }
    
    @SubscribeEvent
    public void onGuiInit(final GuiScreenEvent.InitGuiEvent.Post event) {
        final GuiScreen gui = event.getGui();
        this.ingredientListOverlay.updateScreen(gui, false);
        this.leftAreaDispatcher.updateScreen(gui, false);
    }
    
    @SubscribeEvent
    public void onGuiOpen(final GuiOpenEvent event) {
        final GuiScreen gui = event.getGui();
        this.ingredientListOverlay.updateScreen(gui, false);
        this.leftAreaDispatcher.updateScreen(gui, false);
    }
    
    @SubscribeEvent
    public void onDrawBackgroundEventPost(final GuiScreenEvent.BackgroundDrawnEvent event) {
        final GuiScreen gui = event.getGui();
        final Minecraft minecraft = gui.field_146297_k;
        if (minecraft == null) {
            return;
        }
        final boolean exclusionAreasChanged = this.guiScreenHelper.updateGuiExclusionAreas();
        this.ingredientListOverlay.updateScreen(gui, exclusionAreasChanged);
        this.leftAreaDispatcher.updateScreen(gui, exclusionAreasChanged);
        this.drawnOnBackground = true;
        this.ingredientListOverlay.drawScreen(minecraft, event.getMouseX(), event.getMouseY(), minecraft.func_184121_ak());
        this.leftAreaDispatcher.drawScreen(minecraft, event.getMouseX(), event.getMouseY(), minecraft.func_184121_ak());
    }
    
    @SubscribeEvent
    public void onDrawForegroundEvent(final GuiContainerEvent.DrawForeground event) {
        final GuiContainer gui = event.getGuiContainer();
        final Minecraft minecraft = gui.field_146297_k;
        if (minecraft == null) {
            return;
        }
        this.ingredientListOverlay.drawOnForeground(minecraft, gui, event.getMouseX(), event.getMouseY());
        this.leftAreaDispatcher.drawOnForeground(gui, event.getMouseX(), event.getMouseY());
    }
    
    @SubscribeEvent
    public void onDrawScreenEventPost(final GuiScreenEvent.DrawScreenEvent.Post event) {
        final GuiScreen gui = event.getGui();
        final Minecraft minecraft = gui.field_146297_k;
        if (minecraft == null) {
            return;
        }
        this.ingredientListOverlay.updateScreen(gui, false);
        this.leftAreaDispatcher.updateScreen(gui, false);
        if (!this.drawnOnBackground) {
            if (gui instanceof GuiContainer) {
                final String guiName = gui.getClass().getName();
                this.missingBackgroundLogger.log(Level.WARN, guiName, "GUI did not draw the dark background layer behind itself, this may result in display issues: {}", guiName);
            }
            this.ingredientListOverlay.drawScreen(minecraft, event.getMouseX(), event.getMouseY(), minecraft.func_184121_ak());
            this.leftAreaDispatcher.drawScreen(minecraft, event.getMouseX(), event.getMouseY(), minecraft.func_184121_ak());
        }
        this.drawnOnBackground = false;
        if (gui instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)gui;
            if (this.recipeRegistry.getRecipeClickableArea(guiContainer, event.getMouseX() - guiContainer.getGuiLeft(), event.getMouseY() - guiContainer.getGuiTop()) != null) {
                final String showRecipesText = Translator.translateToLocal("jei.tooltip.show.recipes");
                TooltipRenderer.drawHoveringText(minecraft, showRecipesText, event.getMouseX(), event.getMouseY());
            }
        }
        this.ingredientListOverlay.drawTooltips(minecraft, event.getMouseX(), event.getMouseY());
        this.leftAreaDispatcher.drawTooltips(minecraft, event.getMouseX(), event.getMouseY());
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        this.ingredientListOverlay.handleTick();
    }
    
    @SubscribeEvent
    public void onPotionShiftEvent(final GuiScreenEvent.PotionShiftEvent event) {
        if (Config.isOverlayEnabled()) {
            event.setCanceled(true);
        }
    }
}
