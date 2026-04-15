// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.alchemyTable;

import WayofTime.bloodmagic.util.helper.TextHelper;
import java.util.ArrayList;
import WayofTime.bloodmagic.compat.jei.BloodMagicJEIPlugin;
import mezz.jei.api.ingredients.IIngredients;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyTable;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.recipe.alchemyTable.AlchemyTableRecipe;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class AlchemyTableRecipeJEI implements IRecipeWrapper
{
    private final List input;
    private final ItemStack output;
    private final int tier;
    private final int syphon;
    private final int ticks;
    
    public AlchemyTableRecipeJEI(final AlchemyTableRecipe recipe) {
        this.input = recipe.getInput();
        this.output = recipe.getRecipeOutput(Lists.newArrayList());
        this.tier = recipe.getTierRequired();
        this.syphon = recipe.getLpDrained();
        this.ticks = recipe.getTicksRequired();
    }
    
    public AlchemyTableRecipeJEI(final RecipeAlchemyTable recipe) {
        this.input = (List)recipe.getInput();
        this.output = recipe.getOutput();
        this.tier = recipe.getMinimumTier();
        this.syphon = recipe.getSyphon();
        this.ticks = recipe.getTicks();
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final List<List<ItemStack>> expanded = BloodMagicJEIPlugin.jeiHelper.getStackHelper().expandRecipeItemStackInputs(this.input);
        ingredients.setInputLists((Class)ItemStack.class, (List)expanded);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.output);
    }
    
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final ArrayList<String> ret = new ArrayList<String>();
        if (mouseX >= 58 && mouseX <= 78 && mouseY >= 21 && mouseY <= 34) {
            ret.add(TextHelper.localize("tooltip.bloodmagic.tier", this.tier));
            ret.add(TextHelper.localize("jei.bloodmagic.recipe.lpDrained", this.syphon));
            ret.add(TextHelper.localize("jei.bloodmagic.recipe.ticksRequired", this.ticks));
        }
        return ret;
    }
    
    public int getTier() {
        return this.tier;
    }
}
