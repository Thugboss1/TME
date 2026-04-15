// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.crafting;

import vazkii.botania.api.BotaniaAPI;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import com.meteor.extrabotany.common.item.ModItems;
import vazkii.botania.api.recipe.RecipeManaInfusion;

public class ModManaInfusionRecipe
{
    public static RecipeManaInfusion nightmarefuelRecipe;
    public static RecipeManaInfusion friedchickenRecipe;
    
    public static void init() {
        ModManaInfusionRecipe.nightmarefuelRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.nightmareFuel), (Object)new ItemStack(Items.field_151044_h), 2000);
        ModManaInfusionRecipe.friedchickenRecipe = BotaniaAPI.registerManaInfusionRecipe(new ItemStack(ModItems.friedchicken), (Object)new ItemStack(Items.field_151077_bg), 600);
    }
}
