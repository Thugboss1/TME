// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.integration.jei.inoculator;

import mezz.jei.api.recipe.IRecipeWrapper;
import forestry.api.genetics.IAlleleSpecies;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.IIndividual;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiFluidStackGroup;
import binnie.core.api.genetics.IGene;
import binnie.genetics.item.ItemSerum;
import forestry.api.genetics.IAllele;
import binnie.core.genetics.Gene;
import binnie.genetics.machine.inoculator.InoculatorLogic;
import mezz.jei.api.recipe.IFocus;
import forestry.api.genetics.AlleleManager;
import net.minecraft.item.ItemStack;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawable;
import binnie.genetics.Genetics;
import binnie.genetics.integration.jei.GeneticsJeiPlugin;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.IRecipeCategory;

public class InoculatorRecipeCategory implements IRecipeCategory<InoculatorRecipeWrapper>
{
    private final IDrawableAnimated arrowAnimated;
    private final boolean splicer;
    
    public InoculatorRecipeCategory() {
        this(false);
    }
    
    protected InoculatorRecipeCategory(final boolean splicer) {
        this.arrowAnimated = GeneticsJeiPlugin.drawables.createArrowAnimated(56);
        this.splicer = splicer;
    }
    
    public String getUid() {
        return "binnie.genetics.inoculator";
    }
    
    public String getTitle() {
        return "Inoculation";
    }
    
    public String getModName() {
        return Genetics.instance.getModId();
    }
    
    public IDrawable getBackground() {
        return (IDrawable)GeneticsJeiPlugin.guiHelper.createBlankDrawable(130, 60);
    }
    
    public void drawExtras(final Minecraft minecraft) {
        final IDrawable arrow = GeneticsJeiPlugin.drawables.getArrow();
        arrow.draw(minecraft, 69, 25);
        this.arrowAnimated.draw(minecraft, 69, 25);
    }
    
    public void setRecipe(final IRecipeLayout recipeLayout, final InoculatorRecipeWrapper recipeWrapper, final IIngredients ingredients) {
        if (!this.splicer) {
            final IDrawable tank = GeneticsJeiPlugin.drawables.getTank();
            final IDrawable tankOverlay = GeneticsJeiPlugin.drawables.getTankOverlay();
            final IGuiFluidStackGroup fluidStacks = recipeLayout.getFluidStacks();
            fluidStacks.init(0, true, 1, 1, 16, 58, 100, false, tankOverlay);
            fluidStacks.setBackground(0, tank);
            fluidStacks.set(ingredients);
        }
        final IGuiItemStackGroup itemStacks = recipeLayout.getItemStacks();
        itemStacks.init(0, true, 22, 0);
        itemStacks.init(1, true, 42, 21);
        itemStacks.init(2, false, 92, 21);
        final IDrawable slot = (IDrawable)GeneticsJeiPlugin.guiHelper.getSlotDrawable();
        for (int i = 0; i <= 2; ++i) {
            itemStacks.setBackground(i, slot);
        }
        recipeWrapper.setCurrentIngredients(itemStacks.getGuiIngredients());
        final IFocus<?> focus = (IFocus<?>)recipeLayout.getFocus();
        if (focus != null) {
            final Object focusValue = focus.getValue();
            if (focusValue instanceof ItemStack) {
                final ItemStack focusStack = (ItemStack)focusValue;
                if (AlleleManager.alleleRegistry.isIndividual(focusStack)) {
                    if (focus.getMode() == IFocus.Mode.INPUT) {
                        final ItemStack serum = recipeWrapper.getInputSerum();
                        final ItemStack output = InoculatorLogic.applySerum(focusStack, serum);
                        itemStacks.set(0, serum);
                        itemStacks.set(1, focusStack);
                        itemStacks.set(2, output);
                        return;
                    }
                    if (focus.getMode() == IFocus.Mode.OUTPUT) {
                        final IIndividual individual = AlleleManager.alleleRegistry.getIndividual(focusStack);
                        if (individual != null) {
                            final ISpeciesRoot speciesRoot = individual.getGenome().getSpeciesRoot();
                            final IAlleleSpecies species = individual.getGenome().getPrimary();
                            final ItemStack serum2 = ItemSerum.create(new Gene((IAllele)species, speciesRoot.getSpeciesChromosomeType(), speciesRoot));
                            serum2.func_77964_b(0);
                            itemStacks.set(0, serum2);
                            itemStacks.set(1, recipeWrapper.getWildcardTarget());
                            itemStacks.set(2, focusStack);
                            return;
                        }
                    }
                }
                else if (focusStack.func_77973_b() instanceof ItemSerum) {
                    final ItemStack input = recipeWrapper.getWildcardTarget();
                    final ItemStack output = InoculatorLogic.applySerum(input, focusStack);
                    itemStacks.set(0, focusStack);
                    itemStacks.set(1, input);
                    itemStacks.set(2, output);
                    return;
                }
            }
        }
        itemStacks.set(ingredients);
    }
}
