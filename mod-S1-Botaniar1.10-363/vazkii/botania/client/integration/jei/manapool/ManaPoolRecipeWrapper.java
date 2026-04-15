// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.integration.jei.manapool;

import vazkii.botania.client.core.handler.HUDHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.block.Block;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.oredict.OreDictionary;
import com.google.common.collect.ImmutableList;
import vazkii.botania.api.recipe.RecipeManaInfusion;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class ManaPoolRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> input;
    private final ItemStack output;
    private final int mana;
    
    public ManaPoolRecipeWrapper(final RecipeManaInfusion recipe) {
        final ImmutableList.Builder<List<ItemStack>> builder = (ImmutableList.Builder<List<ItemStack>>)ImmutableList.builder();
        if (recipe.getInput() instanceof ItemStack) {
            builder.add((Object)ImmutableList.of((Object)recipe.getInput()));
        }
        else if (recipe.getInput() instanceof String) {
            builder.add((Object)OreDictionary.getOres((String)recipe.getInput()));
        }
        if (recipe.getCatalyst() != null) {
            final Block block = recipe.getCatalyst().func_177230_c();
            if (Item.func_150898_a(block) != Items.field_190931_a) {
                builder.add((Object)ImmutableList.of((Object)new ItemStack(block, 1, block.func_176201_c(recipe.getCatalyst()))));
            }
        }
        this.input = (List<List<ItemStack>>)builder.build();
        this.output = recipe.getOutput();
        this.mana = recipe.getManaToConsume();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, (List)this.input);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.output);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        GlStateManager.func_179141_d();
        HUDHandler.renderManaBar(28, 50, 255, 0.75f, this.mana, 100000);
        GlStateManager.func_179118_c();
    }
    
    @Nonnull
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return (List<String>)ImmutableList.of();
    }
    
    public boolean handleClick(@Nonnull final Minecraft minecraft, final int mouseX, final int mouseY, final int mouseButton) {
        return false;
    }
}
