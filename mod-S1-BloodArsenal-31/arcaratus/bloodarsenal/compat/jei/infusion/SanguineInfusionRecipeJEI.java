// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.jei.infusion;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.VanillaTypes;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import arcaratus.bloodarsenal.compat.jei.BloodArsenalPlugin;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import WayofTime.bloodmagic.util.helper.TextHelper;
import arcaratus.bloodarsenal.recipe.RecipeSanguineInfusion;
import mezz.jei.api.recipe.IRecipeWrapper;

public class SanguineInfusionRecipeJEI implements IRecipeWrapper
{
    private RecipeSanguineInfusion recipe;
    private final String[] infoString;
    private int level;
    
    public SanguineInfusionRecipeJEI(final RecipeSanguineInfusion recipe) {
        this.level = 0;
        this.recipe = recipe;
        if (recipe.isModifier()) {
            this.infoString = new String[] { "jei.bloodarsenal.recipe.required_LP", TextHelper.localize(recipe.getModifier().getUnlocalizedName(), new Object[0]), "jei.bloodarsenal.recipe.modifier_level" };
        }
        else {
            this.infoString = new String[] { TextHelper.localize("jei.bloodarsenal.recipe.required_LP", new Object[] { recipe.getLpCost() }) };
        }
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        final List<List<ItemStack>> expandedInputs = BloodArsenalPlugin.jeiHelper.getStackHelper().expandRecipeItemStackInputs((List)this.recipe.getItemStackInputs(0));
        if (this.recipe.isModifier()) {
            expandedInputs.add(BloodArsenalPlugin.modifiables);
        }
        else {
            expandedInputs.add(0, Lists.newArrayList((Object[])new ItemStack[] { this.recipe.getInfuse() }));
        }
        ingredients.setInputLists(VanillaTypes.ITEM, (List)expandedInputs);
        ingredients.setOutput(VanillaTypes.ITEM, (Object)this.recipe.getOutput());
    }
    
    public RecipeSanguineInfusion getRecipe() {
        return this.recipe;
    }
    
    public void setLevel(final int level) {
        this.level = level;
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        if (this.recipe.isModifier()) {
            minecraft.field_71466_p.func_78276_b(TextHelper.localize(this.infoString[0], new Object[] { (this.level + 1) * this.recipe.getLpCost() }), 110 - minecraft.field_71466_p.func_78256_a(TextHelper.localize(this.infoString[0], new Object[] { (this.level + 1) * this.recipe.getLpCost() })) / 2, 40, Color.gray.getRGB());
            minecraft.field_71466_p.func_78276_b(this.infoString[1], 10 - minecraft.field_71466_p.func_78256_a(this.infoString[1]) / 2, 4, Color.gray.getRGB());
            minecraft.field_71466_p.func_78276_b(TextHelper.localize(this.infoString[2], new Object[] { (this.level == -1) ? 1 : (this.level + 1) }), 10 - minecraft.field_71466_p.func_78256_a(TextHelper.localize(this.infoString[2], new Object[] { this.level + 1 })) / 2, 14, Color.gray.getRGB());
        }
        else {
            minecraft.field_71466_p.func_78276_b(this.infoString[0], 110 - minecraft.field_71466_p.func_78256_a(this.infoString[0]) / 2, 40, Color.gray.getRGB());
        }
    }
}
