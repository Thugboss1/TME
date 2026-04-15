// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.modcompat.jei;

import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.api.entity.player.skills.ISkill;
import java.awt.Color;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.client.Minecraft;
import java.util.Collections;
import com.google.common.collect.Lists;
import mezz.jei.api.recipe.IStackHelper;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronRecipe;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public class AlchemicalCauldronRecipeWrapper extends BlankRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final ItemStack output;
    private final IAlchemicalCauldronRecipe recipe;
    
    public AlchemicalCauldronRecipeWrapper(final IAlchemicalCauldronRecipe recipe, final IStackHelper stackHelper) {
        final ItemStack ingred = recipe.getIngredient();
        (this.inputs = Lists.newLinkedList()).add(Collections.singletonList(recipe.getDescriptiveFluidStack()));
        this.inputs.add(ingred.func_190926_b() ? Collections.emptyList() : stackHelper.getSubtypes(ingred));
        this.recipe = recipe;
        this.output = recipe.getOutput();
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final int x = 0;
        int y = 75;
        if (this.recipe.getRequiredLevel() > 1) {
            final String level = UtilLib.translateFormatted("gui.vampirism.alchemical_cauldron.level", this.recipe.getRequiredLevel());
            minecraft.field_71466_p.func_78276_b(level, x, y, Color.gray.getRGB());
            y += minecraft.field_71466_p.field_78288_b + 2;
        }
        if (this.recipe.getRequiredSkills().length > 0) {
            final StringBuilder skills = new StringBuilder();
            for (final ISkill skill : this.recipe.getRequiredSkills()) {
                skills.append(UtilLib.translate(skill.getUnlocalizedName())).append(" ");
            }
            final String skillText = UtilLib.translateFormatted("gui.vampirism.alchemical_cauldron.skill", skills.toString());
            minecraft.field_71466_p.func_78279_b(skillText, x, y, 132, Color.gray.getRGB());
        }
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists((Class)ItemStack.class, (List)this.inputs);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
}
