// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import java.util.Iterator;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.minecraft.CraftTweakerMC;
import net.minecraft.item.crafting.FurnaceRecipes;
import java.util.HashMap;
import net.minecraft.item.ItemStack;
import java.util.Map;
import crafttweaker.api.item.IIngredient;

public class ActionFurnaceRemoveRecipe implements IActionFurnaceRemoval
{
    private IIngredient output;
    private IIngredient input;
    Map<ItemStack, ItemStack> smeltingMap;
    
    public ActionFurnaceRemoveRecipe(final IIngredient output, final IIngredient input) {
        this.smeltingMap = new HashMap<ItemStack, ItemStack>();
        this.output = output;
        this.input = input;
    }
    
    @Override
    public void apply() {
        final Map<ItemStack, ItemStack> smeltingList = FurnaceRecipes.func_77602_a().func_77599_b();
        if (this.input == null) {
            for (final Map.Entry<ItemStack, ItemStack> entry : smeltingList.entrySet()) {
                if (this.output.matches(CraftTweakerMC.getIItemStackForMatching(entry.getValue()))) {
                    this.smeltingMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        else {
            for (final Map.Entry<ItemStack, ItemStack> entry : smeltingList.entrySet()) {
                if (this.output.matches(CraftTweakerMC.getIItemStackForMatching(entry.getValue())) && this.input.matches(CraftTweakerMC.getIItemStackForMatching(entry.getKey()))) {
                    this.smeltingMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        for (final Map.Entry<ItemStack, ItemStack> entry : this.smeltingMap.entrySet()) {
            FurnaceRecipes.func_77602_a().func_77599_b().remove(entry.getKey(), entry.getValue());
            FurnaceRecipes.func_77602_a().field_77605_c.keySet().removeIf(itemStack -> this.output.matches(CraftTweakerMC.getIItemStackForMatching(itemStack)));
        }
        CraftTweakerAPI.logInfo(this.smeltingMap.size() + " recipes removed for: " + this.output);
    }
    
    @Override
    public String describe() {
        return "Removing furnace recipes for: " + this.output;
    }
}
