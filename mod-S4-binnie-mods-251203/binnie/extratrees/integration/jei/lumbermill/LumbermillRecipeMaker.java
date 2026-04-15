// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.lumbermill;

import net.minecraft.util.NonNullList;
import java.util.Iterator;
import binnie.extratrees.api.recipes.ILumbermillManager;
import net.minecraft.world.World;
import binnie.extratrees.machines.lumbermill.recipes.LumbermillRecipeManager;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import binnie.extratrees.api.recipes.ILumbermillRecipe;
import binnie.extratrees.api.recipes.ExtraTreesRecipeManager;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.IJeiHelpers;

public class LumbermillRecipeMaker
{
    public static List<LumbermillRecipeWrapper> create(final IJeiHelpers helpers) {
        final List<LumbermillRecipeWrapper> recipes = new ArrayList<LumbermillRecipeWrapper>();
        final ILumbermillManager lumbermillManager = ExtraTreesRecipeManager.lumbermillManager;
        if (lumbermillManager == null) {
            return recipes;
        }
        for (final ILumbermillRecipe recipe : lumbermillManager.recipes()) {
            final ItemStack logInput = recipe.getInput();
            final ItemStack plankOutput = recipe.getOutput();
            recipes.add(new LumbermillRecipeWrapper(logInput, plankOutput));
        }
        final NonNullList<ItemStack> oreDictLogs = (NonNullList<ItemStack>)OreDictionary.getOres("logWood");
        final List<ItemStack> logSubtypes = helpers.getStackHelper().getAllSubtypes((Iterable)oreDictLogs);
        for (final ItemStack log : logSubtypes) {
            final ItemStack plankStack = LumbermillRecipeManager.getRecipeWithPlanksOutput(log.func_77946_l(), null);
            if (!plankStack.func_190926_b()) {
                plankStack.func_190920_e((int)Math.ceil(plankStack.func_190916_E() * 1.5f));
                recipes.add(new LumbermillRecipeWrapper(log.func_77946_l(), plankStack));
            }
        }
        return recipes;
    }
}
