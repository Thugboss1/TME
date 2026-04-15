// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.jei.villager;

import java.util.Iterator;
import jeresources.util.TranslationHelper;
import jeresources.util.Font;
import jeresources.reference.Resources;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.entity.passive.EntityVillager;
import jeresources.util.RenderHelper;
import net.minecraft.client.Minecraft;
import jeresources.collection.TradeList;
import java.util.List;
import mezz.jei.api.ingredients.VanillaTypes;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IFocus;
import jeresources.entry.VillagerEntry;
import mezz.jei.api.recipe.IRecipeWrapper;

public class VillagerWrapper implements IRecipeWrapper
{
    private final VillagerEntry entry;
    private IFocus<ItemStack> focus;
    
    public VillagerWrapper(final VillagerEntry entry) {
        this.entry = entry;
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        ingredients.setInputs(VanillaTypes.ITEM, (List)this.entry.getInputs());
        ingredients.setOutputs(VanillaTypes.ITEM, (List)this.entry.getOutputs());
    }
    
    public TradeList getTrades(final int level) {
        return this.entry.getVillagerTrades(level);
    }
    
    public int getMaxLevel() {
        return this.entry.getMaxLevel();
    }
    
    public List<Integer> getPossibleLevels(final IFocus<ItemStack> focus) {
        return this.entry.getPossibleLevels(focus);
    }
    
    public void setFocus(final IFocus<ItemStack> focus) {
        this.focus = focus;
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        RenderHelper.scissor(minecraft, 7, 43, 59, 79);
        EntityVillager entityVillager;
        try {
            entityVillager = new EntityVillager((World)minecraft.field_71441_e, this.entry.getProfession());
        }
        catch (final RuntimeException e) {
            entityVillager = new EntityVillager((World)minecraft.field_71441_e);
        }
        RenderHelper.renderEntity(37, 118, 36.0f, (float)(38 - mouseX), (float)(80 - mouseY), (EntityLivingBase)entityVillager);
        RenderHelper.stopScissor();
        final int y = 22 * (6 - this.getPossibleLevels(this.focus).size()) / 2;
        for (int i = 0; i < this.getPossibleLevels(this.focus).size(); ++i) {
            RenderHelper.drawTexture(130, y + i * 22, 0, 120, 20, 20, Resources.Gui.Jei.VILLAGER.getResource());
        }
        int i = 0;
        for (final int level : this.getPossibleLevels(this.focus)) {
            Font.normal.print("lv. " + (level + 1), 72, y + i++ * 22 + 6);
        }
        Font.normal.print(TranslationHelper.translateToLocal(this.entry.getDisplayName()), 10, 25);
    }
}
