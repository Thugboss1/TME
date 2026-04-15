// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.potions;

import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.potion.PotionHelper;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.potions.IPotionType;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.recipes.IPotionRecipe")
@ZenRegister
public class MCPotionRecipe
{
    @ZenMethod
    public static void add(final IPotionType input, final IIngredient ingredient, final IPotionType output) {
        PotionHelper.func_193356_a(CraftTweakerMC.getPotionType(input), CraftTweakerMC.getIngredient(ingredient), CraftTweakerMC.getPotionType(output));
    }
}
