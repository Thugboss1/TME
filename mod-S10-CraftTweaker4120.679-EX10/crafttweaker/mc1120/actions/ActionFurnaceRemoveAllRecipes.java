// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.actions;

import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.crafting.FurnaceRecipes;

public class ActionFurnaceRemoveAllRecipes implements IActionFurnaceRemoval
{
    @Override
    public void apply() {
        final int size = FurnaceRecipes.func_77602_a().func_77599_b().size();
        FurnaceRecipes.func_77602_a().func_77599_b().clear();
        FurnaceRecipes.func_77602_a().field_77605_c.clear();
        CraftTweakerAPI.logInfo(size + " furnace recipes removed for");
    }
    
    @Override
    public String describe() {
        return "Removing all furnace recipes";
    }
}
