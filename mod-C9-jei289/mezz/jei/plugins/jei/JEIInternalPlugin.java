// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.jei;

import mezz.jei.plugins.jei.ingredients.DebugIngredientListFactory;
import java.util.Iterator;
import mezz.jei.api.gui.IGhostIngredientHandler;
import net.minecraft.client.gui.GuiScreen;
import mezz.jei.plugins.jei.debug.DebugGhostIngredientHandler;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.client.gui.inventory.GuiBrewingStand;
import mezz.jei.api.gui.IAdvancedGuiHandler;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import mezz.jei.plugins.jei.debug.DebugRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.Arrays;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import mezz.jei.gui.recipes.RecipesGui;
import mezz.jei.gui.overlay.GuiProperties;
import net.minecraft.client.gui.inventory.GuiContainer;
import mezz.jei.api.IModRegistry;
import mezz.jei.gui.GuiHelper;
import mezz.jei.runtime.JeiHelpers;
import mezz.jei.api.IGuiHelper;
import mezz.jei.plugins.jei.debug.DebugRecipeCategory;
import mezz.jei.plugins.jei.info.IngredientInfoRecipeCategory;
import mezz.jei.api.recipe.IRecipeCategory;
import mezz.jei.Internal;
import mezz.jei.api.recipe.IRecipeCategoryRegistration;
import mezz.jei.api.ingredients.IIngredientRenderer;
import java.util.Collection;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Collections;
import mezz.jei.plugins.jei.ingredients.DebugIngredient;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.plugins.jei.ingredients.DebugIngredientRenderer;
import mezz.jei.plugins.jei.ingredients.DebugIngredientHelper;
import mezz.jei.config.Config;
import mezz.jei.api.ingredients.IModIngredientRegistration;
import mezz.jei.api.IJeiRuntime;
import javax.annotation.Nullable;
import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class JEIInternalPlugin implements IModPlugin
{
    @Nullable
    public static IIngredientRegistry ingredientRegistry;
    @Nullable
    public static IJeiRuntime jeiRuntime;
    
    @Override
    public void registerIngredients(final IModIngredientRegistration ingredientRegistration) {
        if (Config.isDebugModeEnabled()) {
            final DebugIngredientHelper ingredientHelper = new DebugIngredientHelper();
            final DebugIngredientRenderer ingredientRenderer = new DebugIngredientRenderer(ingredientHelper);
            ingredientRegistration.register((IIngredientType<Object>)DebugIngredient.TYPE, Collections.emptyList(), (IIngredientHelper<Object>)ingredientHelper, (IIngredientRenderer<Object>)ingredientRenderer);
        }
    }
    
    @Override
    public void registerCategories(final IRecipeCategoryRegistration registry) {
        final JeiHelpers jeiHelpers = Internal.getHelpers();
        final GuiHelper guiHelper = jeiHelpers.getGuiHelper();
        registry.addRecipeCategories(new IngredientInfoRecipeCategory(guiHelper));
        if (Config.isDebugModeEnabled()) {
            registry.addRecipeCategories(new DebugRecipeCategory(guiHelper));
        }
    }
    
    @Override
    public void register(final IModRegistry registry) {
        JEIInternalPlugin.ingredientRegistry = registry.getIngredientRegistry();
        registry.addGuiScreenHandler(GuiContainer.class, GuiProperties::create);
        registry.addGuiScreenHandler(RecipesGui.class, GuiProperties::create);
        if (Config.isDebugModeEnabled()) {
            registry.addIngredientInfo(Arrays.asList(new ItemStack(Items.field_179570_aq), new ItemStack(Items.field_179569_ar), new ItemStack(Items.field_179568_as), new ItemStack(Items.field_179567_at), new ItemStack(Items.field_179572_au), new ItemStack(Items.field_179571_av)), VanillaTypes.ITEM, "description.jei.wooden.door.1", "description.jei.wooden.door.2", "description.jei.wooden.door.3");
            registry.addIngredientInfo(new FluidStack(FluidRegistry.WATER, 1000), VanillaTypes.FLUID, "water");
            registry.addRecipes(Arrays.asList(new DebugRecipe(), new DebugRecipe()), "debug");
            registry.addRecipeCatalyst(new DebugIngredient(7), "debug");
            registry.addRecipeCatalyst(new FluidStack(FluidRegistry.WATER, 1000), "debug");
            registry.addRecipeCatalyst(new ItemStack(Items.field_151055_y), "debug");
            int i = 0;
            for (final Item item : ForgeRegistries.ITEMS.getValuesCollection()) {
                final ItemStack catalystIngredient = new ItemStack(item);
                if (!catalystIngredient.func_190926_b()) {
                    registry.addRecipeCatalyst(catalystIngredient, "debug");
                }
                if (++i > 30) {
                    break;
                }
            }
            registry.addAdvancedGuiHandlers(new IAdvancedGuiHandler<GuiBrewingStand>() {
                @Override
                public Class<GuiBrewingStand> getGuiContainerClass() {
                    return GuiBrewingStand.class;
                }
                
                @Override
                public List<Rectangle> getGuiExtraAreas(final GuiBrewingStand guiContainer) {
                    final int widthMovement = (int)(System.currentTimeMillis() / 100L % 100L);
                    final int size = 25 + widthMovement;
                    return Collections.singletonList(new Rectangle(guiContainer.getGuiLeft() + guiContainer.getXSize(), guiContainer.getGuiTop() + 40, size, size));
                }
                
                @Nullable
                @Override
                public Object getIngredientUnderMouse(final GuiBrewingStand guiContainer, final int mouseX, final int mouseY) {
                    if (mouseX < 10 && mouseY < 10) {
                        return new FluidStack(FluidRegistry.WATER, 1000);
                    }
                    return null;
                }
            });
            registry.addGhostIngredientHandler((Class<GuiScreen>)GuiBrewingStand.class, new DebugGhostIngredientHandler<GuiScreen>());
        }
    }
    
    @Override
    public void onRuntimeAvailable(final IJeiRuntime jeiRuntime) {
        JEIInternalPlugin.jeiRuntime = jeiRuntime;
        if (Config.isDebugModeEnabled() && JEIInternalPlugin.ingredientRegistry != null) {
            JEIInternalPlugin.ingredientRegistry.addIngredientsAtRuntime(DebugIngredient.TYPE, DebugIngredientListFactory.create());
        }
    }
}
