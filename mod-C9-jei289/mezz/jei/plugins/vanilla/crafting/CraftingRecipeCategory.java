// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.crafting;

import mezz.jei.api.gui.IGuiItemStackGroup;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.util.text.TextFormatting;
import mezz.jei.startup.ForgeModIdHelper;
import mezz.jei.api.recipe.wrapper.ICraftingRecipeWrapper;
import java.util.List;
import mezz.jei.api.gui.IGuiIngredientGroup;
import mezz.jei.api.recipe.wrapper.IShapedCraftingRecipeWrapper;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.wrapper.ICustomCraftingRecipeWrapper;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.util.ResourceLocation;
import mezz.jei.util.Translator;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import mezz.jei.config.Constants;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.ICraftingGridHelper;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IRecipeCategory;

public class CraftingRecipeCategory implements IRecipeCategory<IRecipeWrapper>
{
    private static final int craftOutputSlot = 0;
    private static final int craftInputSlot1 = 1;
    public static final int width = 116;
    public static final int height = 54;
    private final IDrawable background;
    private final IDrawable icon;
    private final String localizedName;
    private final ICraftingGridHelper craftingGridHelper;
    
    public CraftingRecipeCategory(final IGuiHelper guiHelper) {
        final ResourceLocation location = Constants.RECIPE_GUI_VANILLA;
        this.background = guiHelper.createDrawable(location, 0, 60, 116, 54);
        this.icon = guiHelper.createDrawableIngredient(new ItemStack(Blocks.field_150462_ai));
        this.localizedName = Translator.translateToLocal("gui.jei.category.craftingTable");
        this.craftingGridHelper = guiHelper.createCraftingGridHelper(1, 0);
    }
    
    @Override
    public String getUid() {
        return "minecraft.crafting";
    }
    
    @Override
    public String getTitle() {
        return this.localizedName;
    }
    
    @Override
    public String getModName() {
        return "Minecraft";
    }
    
    @Override
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Override
    public IDrawable getIcon() {
        return this.icon;
    }
    
    @Override
    public void setRecipe(final IRecipeLayout recipeLayout, final IRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup guiItemStacks = recipeLayout.getItemStacks();
        guiItemStacks.init(0, false, 94, 18);
        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 3; ++x) {
                final int index = 1 + x + y * 3;
                guiItemStacks.init(index, true, x * 18, y * 18);
            }
        }
        if (recipeWrapper instanceof ICustomCraftingRecipeWrapper) {
            final ICustomCraftingRecipeWrapper customWrapper = (ICustomCraftingRecipeWrapper)recipeWrapper;
            customWrapper.setRecipe(recipeLayout, ingredients);
            return;
        }
        final List<List<ItemStack>> inputs = ingredients.getInputs(VanillaTypes.ITEM);
        final List<List<ItemStack>> outputs = ingredients.getOutputs(VanillaTypes.ITEM);
        if (recipeWrapper instanceof IShapedCraftingRecipeWrapper) {
            final IShapedCraftingRecipeWrapper wrapper = (IShapedCraftingRecipeWrapper)recipeWrapper;
            this.craftingGridHelper.setInputs(guiItemStacks, inputs, wrapper.getWidth(), wrapper.getHeight());
        }
        else {
            this.craftingGridHelper.setInputs(guiItemStacks, inputs);
            recipeLayout.setShapeless();
        }
        guiItemStacks.set(0, outputs.get(0));
        if (recipeWrapper instanceof ICraftingRecipeWrapper) {
            final ICraftingRecipeWrapper craftingRecipeWrapper = (ICraftingRecipeWrapper)recipeWrapper;
            final ResourceLocation registryName = craftingRecipeWrapper.getRegistryName();
            if (registryName != null) {
                guiItemStacks.addTooltipCallback((slotIndex, input, ingredient, tooltip) -> {
                    if (slotIndex == 0) {
                        final String recipeModId = registryName.func_110624_b();
                        boolean modIdDifferent = false;
                        final ResourceLocation itemRegistryName = ingredient.func_77973_b().getRegistryName();
                        if (itemRegistryName != null) {
                            final String itemModId = itemRegistryName.func_110624_b();
                            modIdDifferent = !recipeModId.equals(itemModId);
                        }
                        if (modIdDifferent) {
                            final String modName = ForgeModIdHelper.getInstance().getFormattedModNameForModId(recipeModId);
                            if (modName != null) {
                                tooltip.add(TextFormatting.GRAY + Translator.translateToLocalFormatted("jei.tooltip.recipe.by", modName));
                            }
                        }
                        final boolean showAdvanced = Minecraft.func_71410_x().field_71474_y.field_82882_x || GuiScreen.func_146272_n();
                        if (showAdvanced) {
                            tooltip.add(TextFormatting.DARK_GRAY + Translator.translateToLocalFormatted("jei.tooltip.recipe.id", registryName.toString()));
                        }
                    }
                });
            }
        }
    }
}
