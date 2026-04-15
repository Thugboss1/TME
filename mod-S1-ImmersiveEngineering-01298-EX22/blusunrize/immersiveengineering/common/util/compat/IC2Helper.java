// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat;

import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.crafting.IRecipe;
import ic2.api.recipe.IRecipeInput;
import blusunrize.immersiveengineering.api.tool.AssemblerHandler;
import ic2.core.recipe.AdvRecipe;

public class IC2Helper extends IECompatModule
{
    @Override
    public void preInit() {
    }
    
    @Override
    public void registerRecipes() {
    }
    
    @Override
    public void init() {
        AssemblerHandler.registerRecipeAdapter((Class<? extends IRecipe>)AdvRecipe.class, new AssemblerHandler.IRecipeAdapter<AdvRecipe>() {
            @Override
            public AssemblerHandler.RecipeQuery[] getQueriedInputs(final AdvRecipe recipe) {
                final IRecipeInput[] in = recipe.input;
                if (in != null) {
                    final AssemblerHandler.RecipeQuery[] ret = new AssemblerHandler.RecipeQuery[in.length];
                    for (int i = 0; i < in.length; ++i) {
                        final IRecipeInput inStack = in[i];
                        ret[i] = new AssemblerHandler.RecipeQuery(inStack.getInputs(), inStack.getAmount());
                    }
                    return ret;
                }
                return new AssemblerHandler.RecipeQuery[0];
            }
        });
        final Item cropRes = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation("ic2", "crop_res"));
        if (cropRes != null) {
            BelljarHandler.registerBasicItemFertilizer(new ItemStack(cropRes, 1, 2), 1.25f);
        }
    }
    
    @Override
    public void postInit() {
    }
}
