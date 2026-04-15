// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.runicaltar;

import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import java.util.Iterator;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.recipe.RecipeRuneAltar;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class RunicAltarRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> input;
    private final ItemStack output;
    private final int manaUsage;
    
    public RunicAltarRecipeWrapper(final RecipeRuneAltar recipe) {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        for (final Object o : recipe.getInputs()) {
            if (o instanceof ItemStack) {
                builder.add((Object)ImmutableList.of((Object)o));
            }
            if (o instanceof String) {
                builder.add((Object)OreDictionary.getOres((String)o));
            }
        }
        this.input = (List<List<ItemStack>>)builder.build();
        this.output = recipe.getOutput();
        this.manaUsage = recipe.getManaUsage();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.output);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        GlStateManager.func_179141_d();
        HUDHandler.renderManaBar(28, 113, 255, 0.75f, this.manaUsage, 100000);
        GlStateManager.func_179118_c();
    }
}
