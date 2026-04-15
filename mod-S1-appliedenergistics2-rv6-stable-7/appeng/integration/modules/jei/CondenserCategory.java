// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import appeng.api.implementations.items.IStorageComponent;
import appeng.api.definitions.IMaterials;
import appeng.api.config.CondenserOutput;
import java.util.ArrayList;
import appeng.api.AEApi;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiItemStackGroup;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

class CondenserCategory implements IRecipeCategory<CondenserOutputWrapper>
{
    public static final String UID = "appliedenergistics2.condenser";
    private final String localizedName;
    private final IDrawable background;
    private final IDrawable iconTrash;
    private final IDrawableAnimated progress;
    private final IDrawable iconButton;
    
    public CondenserCategory(final IGuiHelper guiHelper) {
        this.localizedName = I18n.func_135052_a("gui.appliedenergistics2.Condenser", new Object[0]);
        final ResourceLocation location = new ResourceLocation("appliedenergistics2", "textures/guis/condenser.png");
        this.background = (IDrawable)guiHelper.createDrawable(location, 50, 25, 94, 48);
        final ResourceLocation statesLocation = new ResourceLocation("appliedenergistics2", "textures/guis/states.png");
        this.iconTrash = (IDrawable)guiHelper.createDrawable(statesLocation, 241, 81, 14, 14, 28, 0, 2, 0);
        this.iconButton = (IDrawable)guiHelper.createDrawable(statesLocation, 240, 240, 16, 16, 28, 0, 78, 0);
        final IDrawableStatic progressDrawable = guiHelper.createDrawable(location, 178, 25, 6, 18, 0, 0, 70, 0);
        this.progress = guiHelper.createAnimatedDrawable(progressDrawable, 40, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public String getUid() {
        return "appliedenergistics2.condenser";
    }
    
    public String getTitle() {
        return this.localizedName;
    }
    
    public String getModName() {
        return "Applied Energistics 2";
    }
    
    public IDrawable getBackground() {
        return this.background;
    }
    
    public void drawExtras(final Minecraft minecraft) {
        this.progress.draw(minecraft);
        this.iconTrash.draw(minecraft);
        this.iconButton.draw(minecraft);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final CondenserOutputWrapper recipeWrapper, final IIngredients ingredients) {
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, false, 54, 26);
        itemStacks.init(1, true, 50, 0);
        itemStacks.set(1, (List)this.getViableStorageComponents(recipeWrapper));
        itemStacks.set(ingredients);
    }
    
    private List<ItemStack> getViableStorageComponents(final CondenserOutputWrapper recipeWrapper) {
        final CondenserOutput condenserOutput = recipeWrapper.getCondenserOutput();
        final IMaterials materials = AEApi.instance().definitions().materials();
        final List<ItemStack> viableComponents = new ArrayList<ItemStack>();
        materials.cell1kPart().maybeStack(1).ifPresent(itemStack -> this.addViableComponent(condenserOutput, viableComponents, itemStack));
        materials.cell4kPart().maybeStack(1).ifPresent(itemStack -> this.addViableComponent(condenserOutput, viableComponents, itemStack));
        materials.cell16kPart().maybeStack(1).ifPresent(itemStack -> this.addViableComponent(condenserOutput, viableComponents, itemStack));
        materials.cell64kPart().maybeStack(1).ifPresent(itemStack -> this.addViableComponent(condenserOutput, viableComponents, itemStack));
        return viableComponents;
    }
    
    private void addViableComponent(final CondenserOutput condenserOutput, final List<ItemStack> viableComponents, final ItemStack itemStack) {
        final IStorageComponent comp = (IStorageComponent)itemStack.func_77973_b();
        final int storage = comp.getBytes(itemStack) * 8;
        if (storage >= condenserOutput.requiredPower) {
            viableComponents.add(itemStack);
        }
    }
}
