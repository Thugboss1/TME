// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.plugins.vanilla.anvil;

import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.entity.EntityPlayerSP;
import java.util.Map;
import net.minecraft.client.resources.I18n;
import mezz.jei.api.gui.IGuiIngredient;
import net.minecraft.client.Minecraft;
import java.util.Collections;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class AnvilRecipeWrapper implements IRecipeWrapper
{
    private final List<List<ItemStack>> inputs;
    private final List<List<ItemStack>> output;
    
    public AnvilRecipeWrapper(final List<ItemStack> leftInput, final List<ItemStack> rightInputs, final List<ItemStack> outputs) {
        this.inputs = (List<List<ItemStack>>)ImmutableList.of((Object)leftInput, (Object)rightInputs);
        this.output = Collections.singletonList(outputs);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        final AnvilRecipeDisplayData data = AnvilRecipeDataCache.getDisplayData(this);
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> currentIngredients = data.getCurrentIngredients();
        if (currentIngredients == null) {
            return;
        }
        final ItemStack newLeftStack = ((IGuiIngredient)currentIngredients.get(0)).getDisplayedIngredient();
        final ItemStack newRightStack = ((IGuiIngredient)currentIngredients.get(1)).getDisplayedIngredient();
        if (newLeftStack == null || newRightStack == null) {
            return;
        }
        final ItemStack lastLeftStack = data.getLastLeftStack();
        final ItemStack lastRightStack = data.getLastRightStack();
        int lastCost = data.getLastCost();
        if (lastLeftStack == null || lastRightStack == null || !ItemStack.func_77989_b(lastLeftStack, newLeftStack) || !ItemStack.func_77989_b(lastRightStack, newRightStack)) {
            lastCost = AnvilRecipeMaker.findLevelsCost(newLeftStack, newRightStack);
            data.setLast(newLeftStack, newRightStack, lastCost);
        }
        if (lastCost != 0) {
            final String costText = (lastCost < 0) ? "err" : Integer.toString(lastCost);
            final String text = I18n.func_135052_a("container.repair.cost", new Object[] { costText });
            int mainColor = -8323296;
            final EntityPlayerSP player = minecraft.field_71439_g;
            if (player != null && (lastCost >= 40 || lastCost > player.field_71068_ca) && !player.field_71075_bZ.field_75098_d) {
                mainColor = -40864;
            }
            this.drawRepairCost(minecraft, text, mainColor, recipeWidth);
        }
    }
    
    private void drawRepairCost(final Minecraft minecraft, final String text, final int mainColor, final int recipeWidth) {
        final int shadowColor = 0xFF000000 | (mainColor & 0xFCFCFC) >> 2;
        final int width = minecraft.field_71466_p.func_78256_a(text);
        final int x = recipeWidth - 2 - width;
        final int y = 27;
        if (minecraft.field_71466_p.func_82883_a()) {
            Gui.func_73734_a(x - 2, y - 2, x + width + 2, y + 10, -16777216);
            Gui.func_73734_a(x - 1, y - 1, x + width + 1, y + 9, -12895429);
        }
        else {
            minecraft.field_71466_p.func_78276_b(text, x + 1, y, shadowColor);
            minecraft.field_71466_p.func_78276_b(text, x, y + 1, shadowColor);
            minecraft.field_71466_p.func_78276_b(text, x + 1, y + 1, shadowColor);
        }
        minecraft.field_71466_p.func_78276_b(text, x, y, mainColor);
    }
    
    @Override
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputLists(VanillaTypes.ITEM, this.inputs);
        ingredients.setOutputLists(VanillaTypes.ITEM, this.output);
    }
}
