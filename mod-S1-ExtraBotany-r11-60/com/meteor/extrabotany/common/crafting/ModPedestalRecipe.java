// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import com.meteor.extrabotany.common.crafting.recipe.RecipePedestal;

public class ModPedestalRecipe
{
    public static RecipePedestal mashedPotato;
    public static RecipePedestal fragment;
    public static RecipePedestal gravel;
    public static RecipePedestal flint;
    public static RecipePedestal gunpowder;
    
    public static void init() {
        ModPedestalRecipe.mashedPotato = ExtraBotanyAPI.registerPedestalRecipe(new ItemStack(ModItems.gildedmashedpotato), new ItemStack(ModItems.material, 1, 2));
        ModPedestalRecipe.fragment = ExtraBotanyAPI.registerPedestalRecipe(new ItemStack(ModItems.material), new ItemStack(ModItems.spiritFuel));
        ModPedestalRecipe.gravel = ExtraBotanyAPI.registerPedestalRecipe(new ItemStack(Blocks.field_150351_n), new ItemStack(Blocks.field_150347_e));
        ModPedestalRecipe.flint = ExtraBotanyAPI.registerPedestalRecipe(new ItemStack(Items.field_151145_ak), new ItemStack(Blocks.field_150351_n));
        ModPedestalRecipe.gunpowder = ExtraBotanyAPI.registerPedestalRecipe(new ItemStack(Items.field_151016_H), new ItemStack(Items.field_151145_ak));
    }
}
