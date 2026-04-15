// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.plugin.jei.casting;

import net.minecraftforge.fluids.FluidStack;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Map;
import java.util.Collection;
import slimeknights.tconstruct.plugin.jei.JEIPlugin;
import com.google.common.collect.Lists;
import org.apache.commons.lang3.tuple.Triple;
import slimeknights.tconstruct.library.tools.Pattern;
import slimeknights.tconstruct.library.smeltery.Cast;
import slimeknights.tconstruct.library.smeltery.CastingRecipe;
import slimeknights.tconstruct.library.smeltery.ICastingRecipe;
import slimeknights.tconstruct.library.TinkerRegistry;
import net.minecraftforge.fluids.Fluid;
import slimeknights.tconstruct.TinkerIntegration;
import slimeknights.tconstruct.shared.TinkerFluids;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;

public class CastingRecipeChecker
{
    private static CastingRecipeWrapper recipeWrapper;
    
    public static List<CastingRecipeWrapper> getCastingRecipes() {
        final List<CastingRecipeWrapper> recipes = new ArrayList<CastingRecipeWrapper>();
        final Map<Triple<Item, Item, Fluid>, List<ItemStack>> castDict = Maps.newHashMap();
        final boolean hasAlubrass = TinkerIntegration.isIntegrated(TinkerFluids.alubrass);
        final boolean hasBrass = TinkerIntegration.isIntegrated(TinkerFluids.brass);
        for (final ICastingRecipe irecipe : TinkerRegistry.getAllTableCastingRecipes()) {
            if (irecipe instanceof CastingRecipe) {
                final CastingRecipe recipe = (CastingRecipe)irecipe;
                if (fluidHidden(recipe.getFluid(), hasAlubrass, hasBrass)) {
                    continue;
                }
                if (recipe.cast != null && recipe.getResult() != null && recipe.getResult().func_77973_b() instanceof Cast) {
                    final Triple<Item, Item, Fluid> output = (Triple<Item, Item, Fluid>)Triple.of((Object)recipe.getResult().func_77973_b(), (Object)Pattern.getPartFromTag(recipe.getResult()), (Object)recipe.getFluid().getFluid());
                    if (!castDict.containsKey(output)) {
                        final List<ItemStack> list = Lists.newLinkedList();
                        castDict.put(output, list);
                        CastingRecipeChecker.recipeWrapper = new CastingRecipeWrapper(list, recipe, JEIPlugin.castingCategory.castingTable);
                        if (CastingRecipeChecker.recipeWrapper.isValid(false)) {
                            recipes.add(CastingRecipeChecker.recipeWrapper);
                        }
                    }
                    castDict.get(output).addAll(recipe.cast.getInputs());
                }
                else {
                    CastingRecipeChecker.recipeWrapper = new CastingRecipeWrapper(recipe, JEIPlugin.castingCategory.castingTable);
                    if (!CastingRecipeChecker.recipeWrapper.isValid(true)) {
                        continue;
                    }
                    recipes.add(CastingRecipeChecker.recipeWrapper);
                }
            }
        }
        for (final ICastingRecipe irecipe : TinkerRegistry.getAllBasinCastingRecipes()) {
            if (irecipe instanceof CastingRecipe) {
                final CastingRecipe recipe = (CastingRecipe)irecipe;
                CastingRecipeChecker.recipeWrapper = new CastingRecipeWrapper(recipe, JEIPlugin.castingCategory.castingBasin);
                if (!CastingRecipeChecker.recipeWrapper.isValid(true)) {
                    continue;
                }
                recipes.add(CastingRecipeChecker.recipeWrapper);
            }
        }
        return recipes;
    }
    
    private static boolean fluidHidden(final FluidStack fluidStack, final boolean hasAlubrass, final boolean hasBrass) {
        if (fluidStack == null) {
            return true;
        }
        final Fluid fluid = fluidStack.getFluid();
        return fluid == null || (!hasAlubrass && fluid == TinkerFluids.alubrass) || (!hasBrass && fluid == TinkerFluids.brass);
    }
}
