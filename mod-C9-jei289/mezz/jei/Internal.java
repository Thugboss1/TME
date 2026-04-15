// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei;

import net.minecraftforge.common.MinecraftForge;
import com.google.common.base.Preconditions;
import mezz.jei.input.InputHandler;
import mezz.jei.gui.GuiEventHandler;
import mezz.jei.ingredients.IngredientFilter;
import mezz.jei.color.ColorNamer;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.runtime.JeiRuntime;
import mezz.jei.runtime.JeiHelpers;
import javax.annotation.Nullable;
import mezz.jei.startup.StackHelper;

public final class Internal
{
    @Nullable
    private static StackHelper stackHelper;
    @Nullable
    private static JeiHelpers helpers;
    @Nullable
    private static JeiRuntime runtime;
    @Nullable
    private static IngredientRegistry ingredientRegistry;
    @Nullable
    private static ColorNamer colorNamer;
    @Nullable
    private static IngredientFilter ingredientFilter;
    @Nullable
    private static GuiEventHandler guiEventHandler;
    @Nullable
    private static InputHandler inputHandler;
    
    private Internal() {
    }
    
    public static StackHelper getStackHelper() {
        Preconditions.checkState(Internal.stackHelper != null, (Object)"StackHelper has not been created yet.");
        return Internal.stackHelper;
    }
    
    public static void setStackHelper(final StackHelper stackHelper) {
        Internal.stackHelper = stackHelper;
    }
    
    public static JeiHelpers getHelpers() {
        Preconditions.checkState(Internal.helpers != null, (Object)"JeiHelpers has not been created yet.");
        return Internal.helpers;
    }
    
    public static void setHelpers(final JeiHelpers helpers) {
        Internal.helpers = helpers;
    }
    
    @Nullable
    public static JeiRuntime getRuntime() {
        return Internal.runtime;
    }
    
    public static void setRuntime(final JeiRuntime runtime) {
        try (final JeiRuntime jeiRuntime = Internal.runtime) {}
        Internal.runtime = runtime;
    }
    
    public static IngredientRegistry getIngredientRegistry() {
        Preconditions.checkState(Internal.ingredientRegistry != null, (Object)"Ingredient Registry has not been created yet.");
        return Internal.ingredientRegistry;
    }
    
    public static void setIngredientRegistry(final IngredientRegistry ingredientRegistry) {
        Internal.ingredientRegistry = ingredientRegistry;
    }
    
    public static ColorNamer getColorNamer() {
        Preconditions.checkState(Internal.colorNamer != null, (Object)"Color Namer has not been created yet.");
        return Internal.colorNamer;
    }
    
    public static void setColorNamer(final ColorNamer colorNamer) {
        Internal.colorNamer = colorNamer;
    }
    
    public static IngredientFilter getIngredientFilter() {
        Preconditions.checkState(Internal.ingredientFilter != null, (Object)"Ingredient Filter has not been created yet.");
        return Internal.ingredientFilter;
    }
    
    public static void setIngredientFilter(final IngredientFilter ingredientFilter) {
        if (Internal.ingredientFilter != null) {
            MinecraftForge.EVENT_BUS.unregister((Object)Internal.ingredientFilter);
        }
        Internal.ingredientFilter = ingredientFilter;
        MinecraftForge.EVENT_BUS.register((Object)ingredientFilter);
    }
    
    public static void setGuiEventHandler(final GuiEventHandler guiEventHandler) {
        if (Internal.guiEventHandler != null) {
            MinecraftForge.EVENT_BUS.unregister((Object)Internal.guiEventHandler);
        }
        Internal.guiEventHandler = guiEventHandler;
        MinecraftForge.EVENT_BUS.register((Object)guiEventHandler);
    }
    
    public static void setInputHandler(final InputHandler inputHandler) {
        if (Internal.inputHandler != null) {
            MinecraftForge.EVENT_BUS.unregister((Object)Internal.inputHandler);
        }
        Internal.inputHandler = inputHandler;
        MinecraftForge.EVENT_BUS.register((Object)inputHandler);
    }
}
