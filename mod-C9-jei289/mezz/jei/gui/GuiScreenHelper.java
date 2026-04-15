// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import java.util.ArrayList;
import net.minecraft.inventory.Slot;
import mezz.jei.input.ClickedIngredient;
import net.minecraft.item.ItemStack;
import mezz.jei.input.IClickedIngredient;
import net.minecraft.client.gui.inventory.GuiContainer;
import java.util.HashSet;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import mezz.jei.util.MathUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiProperties;
import net.minecraft.client.gui.GuiScreen;
import javax.annotation.Nullable;
import java.util.Collections;
import java.awt.Rectangle;
import java.util.Set;
import mezz.jei.api.gui.IGuiScreenHandler;
import mezz.jei.api.gui.IGhostIngredientHandler;
import java.util.Map;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import mezz.jei.api.gui.IGlobalGuiHandler;
import java.util.List;
import mezz.jei.ingredients.IngredientRegistry;

public class GuiScreenHelper
{
    private final IngredientRegistry ingredientRegistry;
    private final List<IGlobalGuiHandler> globalGuiHandlers;
    private final List<IAdvancedGuiHandler<?>> advancedGuiHandlers;
    private final Map<Class, IGhostIngredientHandler> ghostIngredientHandlers;
    private final Map<Class, IGuiScreenHandler> guiScreenHandlers;
    private Set<Rectangle> guiExclusionAreas;
    
    public GuiScreenHelper(final IngredientRegistry ingredientRegistry, final List<IGlobalGuiHandler> globalGuiHandlers, final List<IAdvancedGuiHandler<?>> advancedGuiHandlers, final Map<Class, IGhostIngredientHandler> ghostIngredientHandlers, final Map<Class, IGuiScreenHandler> guiScreenHandlers) {
        this.guiExclusionAreas = Collections.emptySet();
        this.ingredientRegistry = ingredientRegistry;
        this.globalGuiHandlers = globalGuiHandlers;
        this.advancedGuiHandlers = advancedGuiHandlers;
        this.ghostIngredientHandlers = ghostIngredientHandlers;
        this.guiScreenHandlers = guiScreenHandlers;
    }
    
    @Nullable
    public <T extends GuiScreen> IGuiProperties getGuiProperties(@Nullable final T guiScreen) {
        if (guiScreen == null) {
            return null;
        }
        final IGuiScreenHandler<T> handler = this.guiScreenHandlers.get(guiScreen.getClass());
        if (handler != null) {
            return handler.apply(guiScreen);
        }
        for (final Map.Entry<Class, IGuiScreenHandler> entry : this.guiScreenHandlers.entrySet()) {
            final Class guiScreenClass = entry.getKey();
            if (guiScreenClass.isInstance(guiScreen)) {
                final IGuiScreenHandler<T> handler2 = entry.getValue();
                if (handler2 != null) {
                    return handler2.apply(guiScreen);
                }
                continue;
            }
        }
        return null;
    }
    
    public boolean updateGuiExclusionAreas() {
        final Set<Rectangle> guiAreas = this.getPluginsExclusionAreas();
        if (!guiAreas.equals(this.guiExclusionAreas)) {
            this.guiExclusionAreas = guiAreas.stream().map((Function<? super Object, ?>)Rectangle::new).collect((Collector<? super Object, ?, Set<Rectangle>>)Collectors.toSet());
            return true;
        }
        return false;
    }
    
    public Set<Rectangle> getGuiExclusionAreas() {
        return this.guiExclusionAreas;
    }
    
    public boolean isInGuiExclusionArea(final int mouseX, final int mouseY) {
        return MathUtil.contains(this.guiExclusionAreas, mouseX, mouseY);
    }
    
    private Set<Rectangle> getPluginsExclusionAreas() {
        final GuiScreen guiScreen = Minecraft.func_71410_x().field_71462_r;
        if (guiScreen == null) {
            return Collections.emptySet();
        }
        final Set<Rectangle> allGuiExtraAreas = new HashSet<Rectangle>();
        if (guiScreen instanceof GuiContainer) {
            final GuiContainer guiContainer = (GuiContainer)guiScreen;
            final List<IAdvancedGuiHandler<GuiContainer>> activeAdvancedGuiHandlers = this.getActiveAdvancedGuiHandlers(guiContainer);
            for (final IAdvancedGuiHandler<GuiContainer> advancedGuiHandler : activeAdvancedGuiHandlers) {
                final List<Rectangle> guiExtraAreas = advancedGuiHandler.getGuiExtraAreas(guiContainer);
                if (guiExtraAreas != null) {
                    allGuiExtraAreas.addAll(guiExtraAreas);
                }
            }
        }
        for (final IGlobalGuiHandler globalGuiHandler : this.globalGuiHandlers) {
            final Collection<Rectangle> guiExtraAreas2 = globalGuiHandler.getGuiExtraAreas();
            allGuiExtraAreas.addAll(guiExtraAreas2);
        }
        return allGuiExtraAreas;
    }
    
    @Nullable
    public <T extends GuiContainer> IClickedIngredient<?> getPluginsIngredientUnderMouse(final T guiContainer, final int mouseX, final int mouseY) {
        final List<IAdvancedGuiHandler<T>> activeAdvancedGuiHandlers = this.getActiveAdvancedGuiHandlers(guiContainer);
        for (final IAdvancedGuiHandler<T> advancedGuiHandler : activeAdvancedGuiHandlers) {
            final Object clicked = advancedGuiHandler.getIngredientUnderMouse(guiContainer, mouseX, mouseY);
            final IClickedIngredient<?> clickedIngredient = this.createClickedIngredient(clicked, guiContainer);
            if (clickedIngredient != null) {
                return clickedIngredient;
            }
        }
        for (final IGlobalGuiHandler globalGuiHandler : this.globalGuiHandlers) {
            final Object clicked = globalGuiHandler.getIngredientUnderMouse(mouseX, mouseY);
            final IClickedIngredient<?> clickedIngredient = this.createClickedIngredient(clicked, guiContainer);
            if (clickedIngredient != null) {
                return clickedIngredient;
            }
        }
        return null;
    }
    
    @Nullable
    public <T extends GuiScreen> IGhostIngredientHandler<T> getGhostIngredientHandler(final T guiScreen) {
        final IGhostIngredientHandler<T> handler = this.ghostIngredientHandlers.get(guiScreen.getClass());
        if (handler != null) {
            return handler;
        }
        for (final Map.Entry<Class, IGhostIngredientHandler> entry : this.ghostIngredientHandlers.entrySet()) {
            final Class guiScreenClass = entry.getKey();
            if (guiScreenClass.isInstance(guiScreen)) {
                final IGhostIngredientHandler<T> handler2 = entry.getValue();
                if (handler2 != null) {
                    return handler2;
                }
                continue;
            }
        }
        return null;
    }
    
    @Nullable
    private <T> IClickedIngredient<T> createClickedIngredient(@Nullable final T ingredient, final GuiContainer guiContainer) {
        if (ingredient != null && this.ingredientRegistry.isValidIngredient(ingredient)) {
            Rectangle area = null;
            final Slot slotUnderMouse = guiContainer.getSlotUnderMouse();
            if (ingredient instanceof ItemStack && slotUnderMouse != null && ItemStack.func_77989_b(slotUnderMouse.func_75211_c(), (ItemStack)ingredient)) {
                area = new Rectangle(slotUnderMouse.field_75223_e, slotUnderMouse.field_75221_f, 16, 16);
            }
            return ClickedIngredient.create(ingredient, area);
        }
        return null;
    }
    
    private <T extends GuiContainer> List<IAdvancedGuiHandler<T>> getActiveAdvancedGuiHandlers(final T guiContainer) {
        final List<IAdvancedGuiHandler<T>> activeAdvancedGuiHandler = new ArrayList<IAdvancedGuiHandler<T>>();
        for (final IAdvancedGuiHandler<?> advancedGuiHandler : this.advancedGuiHandlers) {
            final Class<?> guiContainerClass = advancedGuiHandler.getGuiContainerClass();
            if (guiContainerClass.isInstance(guiContainer)) {
                final IAdvancedGuiHandler<T> advancedGuiHandlerCast = (IAdvancedGuiHandler<T>)advancedGuiHandler;
                activeAdvancedGuiHandler.add(advancedGuiHandlerCast);
            }
        }
        return activeAdvancedGuiHandler;
    }
}
