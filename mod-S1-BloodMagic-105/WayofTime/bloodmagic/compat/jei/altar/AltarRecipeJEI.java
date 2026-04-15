// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.altar;

import java.awt.Color;
import net.minecraft.client.Minecraft;
import com.google.common.collect.Lists;
import mezz.jei.api.ingredients.IIngredients;
import WayofTime.bloodmagic.util.helper.TextHelper;
import WayofTime.bloodmagic.util.helper.NumeralHelper;
import net.minecraft.util.NonNullList;
import WayofTime.bloodmagic.api.impl.recipe.RecipeBloodAltar;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class AltarRecipeJEI implements IRecipeWrapper
{
    @Nonnull
    private final List<ItemStack> input;
    @Nonnull
    private final ItemStack output;
    private final String[] infoString;
    private final int consumptionRate;
    private final int drainRate;
    
    public AltarRecipeJEI(final RecipeBloodAltar recipe) {
        this.input = (List<ItemStack>)NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])recipe.getInput().func_193365_a());
        this.output = recipe.getOutput();
        this.infoString = new String[] { TextHelper.localize("jei.bloodmagic.recipe.requiredTier", NumeralHelper.toRoman(recipe.getMinimumTier().toInt())), TextHelper.localize("jei.bloodmagic.recipe.requiredLP", recipe.getSyphon()) };
        this.consumptionRate = recipe.getConsumeRate();
        this.drainRate = recipe.getDrainRate();
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.input);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
    
    @Nonnull
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final List<String> tooltip = Lists.newArrayList();
        if (mouseX >= 13 && mouseX <= 64 && mouseY >= 27 && mouseY <= 58) {
            tooltip.add(TextHelper.localize("jei.bloodmagic.recipe.consumptionRate", this.consumptionRate));
            tooltip.add(TextHelper.localize("jei.bloodmagic.recipe.drainRate", this.drainRate));
        }
        return tooltip;
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        minecraft.field_71466_p.func_78276_b(this.infoString[0], 90 - minecraft.field_71466_p.func_78256_a(this.infoString[0]) / 2, 0, Color.gray.getRGB());
        minecraft.field_71466_p.func_78276_b(this.infoString[1], 90 - minecraft.field_71466_p.func_78256_a(this.infoString[1]) / 2, 10, Color.gray.getRGB());
    }
}
