// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.recipes;

import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.crafting.Ingredient;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.init.ModItems;
import net.minecraft.util.ResourceLocation;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;

public class RecipesNew
{
    public static void addRecipes() {
        for (int i = 0; i <= 49; ++i) {
            if (ItemCardMain.containsCard(i)) {
                GameRegistry.addShapelessRecipe(new ResourceLocation("energycontrol:card_circuit" + i), (ResourceLocation)null, new ItemStack(ModItems.itemComponent, 1, 1), new Ingredient[] { Ingredient.func_193369_a(new ItemStack[] { new ItemStack(ModItems.itemCard, 1, i) }) });
            }
        }
    }
}
