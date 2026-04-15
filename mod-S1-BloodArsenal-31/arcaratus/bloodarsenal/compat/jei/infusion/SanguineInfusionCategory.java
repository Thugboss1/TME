// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.jei.infusion;

import mezz.jei.api.recipe.IRecipeWrapper;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import java.util.Iterator;
import arcaratus.bloodarsenal.recipe.RecipeSanguineInfusion;
import mezz.jei.api.gui.IGuiItemStackGroup;
import mezz.jei.api.gui.IGuiIngredient;
import arcaratus.bloodarsenal.util.BloodArsenalUtils;
import java.awt.Point;
import java.util.List;
import WayofTime.bloodmagic.iface.IActivatable;
import arcaratus.bloodarsenal.modifier.IModifiableItem;
import WayofTime.bloodmagic.iface.ISigil;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.LinkedList;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.util.ResourceLocation;
import arcaratus.bloodarsenal.BloodArsenal;
import arcaratus.bloodarsenal.compat.jei.BloodArsenalPlugin;
import mezz.jei.api.gui.ICraftingGridHelper;
import javax.annotation.Nonnull;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.api.recipe.IRecipeCategory;

public class SanguineInfusionCategory implements IRecipeCategory<SanguineInfusionRecipeJEI>
{
    private static final int OUTPUT_SLOT = 0;
    private static final int INPUT_SLOT = 1;
    @Nonnull
    private final IDrawable background;
    @Nonnull
    private final ICraftingGridHelper craftingGridHelper;
    
    public SanguineInfusionCategory() {
        this.background = (IDrawable)BloodArsenalPlugin.jeiHelper.getGuiHelper().createDrawable(new ResourceLocation(BloodArsenal.DOMAIN + "textures/gui/sanguine_infusion.png"), 0, 0, 103, 103);
        this.craftingGridHelper = BloodArsenalPlugin.jeiHelper.getGuiHelper().createCraftingGridHelper(1, 0);
    }
    
    @Nonnull
    public String getUid() {
        return "bloodarsenal:sanguineInfusion";
    }
    
    @Nonnull
    public String getTitle() {
        return TextHelper.localize("jei.bloodarsenal.recipe.sanguine_infusion", new Object[0]);
    }
    
    @Nonnull
    public String getModName() {
        return "Blood Arsenal";
    }
    
    @Nonnull
    public IDrawable getBackground() {
        return this.background;
    }
    
    @Nullable
    public IDrawable getIcon() {
        return null;
    }
    
    public void drawExtras(@Nonnull final Minecraft minecraft) {
    }
    
    public void setRecipe(@Nonnull final IRecipeLayout recipeLayout, @Nonnull final SanguineInfusionRecipeJEI recipeWrapper, @Nonnull final IIngredients ingredients) {
        final int centerX = 27;
        final int centerY = 57;
        int index = 2;
        final IGuiItemStackGroup stackGroup = recipeLayout.getItemStacks();
        stackGroup.init(0, true, centerX, centerY);
        stackGroup.init(1, false, 77, 8);
        final RecipeSanguineInfusion recipe = recipeWrapper.getRecipe();
        final List<List<ItemStack>> itemInputs = ingredients.getInputs(VanillaTypes.ITEM);
        if (recipe.isModifier()) {
            itemInputs.remove(itemInputs.size() - 1);
            final List<ItemStack> inputs = new LinkedList<ItemStack>();
            final String modifierKey = recipe.getModifierKey();
            switch (modifierKey) {
                case "sigil": {
                    final List<ItemStack> sigils = new ArrayList<ItemStack>();
                    for (final ItemStack itemStack : BloodArsenalPlugin.sigils) {
                        if (!itemStack.func_190926_b() && itemStack.func_77973_b() instanceof ISigil) {
                            final ItemStack copyStack = itemStack.func_77946_l();
                            sigils.add(copyStack);
                        }
                    }
                    itemInputs.add(sigils);
                    break;
                }
                case "bad_potion": {
                    final List<ItemStack> potions = new ArrayList<ItemStack>();
                    for (final ItemStack itemStack : BloodArsenalPlugin.badPotions) {
                        if (!itemStack.func_190926_b()) {
                            final ItemStack copyStack = itemStack.func_77946_l();
                            potions.add(copyStack);
                        }
                    }
                    itemInputs.add(potions);
                    break;
                }
                case "beneficial_potion": {
                    final List<ItemStack> potions = new ArrayList<ItemStack>();
                    for (final ItemStack itemStack : BloodArsenalPlugin.beneficialPotions) {
                        if (!itemStack.func_190926_b()) {
                            final ItemStack copyStack = itemStack.func_77946_l();
                            potions.add(copyStack);
                        }
                    }
                    itemInputs.add(potions);
                    break;
                }
            }
            for (final ItemStack itemStack2 : BloodArsenalPlugin.modifiables) {
                if (!itemStack2.func_190926_b() && itemStack2.func_77973_b() instanceof IModifiableItem && itemStack2.func_77973_b() instanceof IActivatable) {
                    final ItemStack copyStack2 = itemStack2.func_77946_l();
                    inputs.add(copyStack2);
                }
            }
            stackGroup.set(0, (List)inputs);
            stackGroup.set(1, (List)inputs);
        }
        else {
            stackGroup.set(0, (List)ingredients.getInputs(VanillaTypes.ITEM).get(0));
            stackGroup.set(1, (List)ingredients.getOutputs(VanillaTypes.ITEM).get(0));
            ingredients.getInputs(VanillaTypes.ITEM).remove(0);
        }
        final double angleBetweenEach = 360.0 / ingredients.getInputs(VanillaTypes.ITEM).size();
        Point point = new Point(centerX + 11, centerY - 34);
        final Point center = new Point(centerX - 1, centerY);
        final int maxLevel = recipe.isModifier() ? recipe.getModifier().getMaxLevel() : 0;
        for (final List<ItemStack> inputs2 : itemInputs) {
            if (recipe.isModifier()) {
                for (int i = 1; i < maxLevel; ++i) {
                    for (final List<ItemStack> itemStacks : recipe.getItemStackInputs(i)) {
                        for (final ItemStack itemStack3 : itemStacks) {
                            if (BloodArsenalUtils.areStacksEqual(inputs2.get(0), itemStack3)) {
                                inputs2.add(itemStack3);
                            }
                        }
                    }
                }
                for (int i = 0; i < inputs2.size(); ++i) {
                    if (i < inputs2.size() - 1) {
                        if (inputs2.get(i).func_77942_o()) {
                            break;
                        }
                        if (inputs2.get(i).func_190916_E() == inputs2.get(i + 1).func_190916_E()) {
                            inputs2.remove(i);
                            --i;
                        }
                    }
                }
            }
            stackGroup.init(index, true, point.x, point.y);
            stackGroup.set(index, (List)inputs2);
            ++index;
            point = this.rotatePointAbout(point, center, angleBetweenEach);
        }
        if (recipe.isModifier()) {
            int modifierLevel = -1;
            final List<ItemStack> inputStacks = new ArrayList<ItemStack>();
            final Map<Integer, ? extends IGuiIngredient<ItemStack>> ings = stackGroup.getGuiIngredients();
            for (int j = 2; j < ings.size(); ++j) {
                inputStacks.add((ItemStack)((IGuiIngredient)ings.get(j)).getDisplayedIngredient());
            }
            for (int j = maxLevel; j >= 0; --j) {
                if (recipe.matches(ItemStack.field_190927_a, inputStacks, j)) {
                    modifierLevel = j;
                    break;
                }
            }
            recipeWrapper.setLevel(modifierLevel);
        }
    }
    
    private Point rotatePointAbout(final Point in, final Point about, final double degrees) {
        final double rad = degrees * 3.141592653589793 / 180.0;
        final double newX = Math.cos(rad) * (in.x - about.x) - Math.sin(rad) * (in.y - about.y) + about.x;
        final double newY = Math.sin(rad) * (in.x - about.x) + Math.cos(rad) * (in.y - about.y) + about.y;
        return new Point((int)newX, (int)newY);
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return (List<String>)ImmutableList.of();
    }
}
