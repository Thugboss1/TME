// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.jei.forge;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import WayofTime.bloodmagic.util.helper.TextHelper;
import WayofTime.bloodmagic.compat.jei.BloodMagicJEIPlugin;
import javax.annotation.Nonnull;
import mezz.jei.api.ingredients.IIngredients;
import com.google.common.collect.Lists;
import net.minecraft.item.ItemStack;
import java.util.List;
import WayofTime.bloodmagic.api.impl.recipe.RecipeTartaricForge;
import mezz.jei.api.recipe.IRecipeWrapper;

public class TartaricForgeRecipeJEI implements IRecipeWrapper
{
    private RecipeTartaricForge recipe;
    private List<ItemStack> validGems;
    
    public TartaricForgeRecipeJEI(final RecipeTartaricForge recipe) {
        this.validGems = Lists.newArrayList();
        this.recipe = recipe;
        for (final DefaultWill will : DefaultWill.values()) {
            if (will.minSouls >= recipe.getMinimumSouls()) {
                this.validGems.add(will.willStack);
            }
        }
    }
    
    public void getIngredients(@Nonnull final IIngredients ingredients) {
        final List<List<ItemStack>> expandedInputs = BloodMagicJEIPlugin.jeiHelper.getStackHelper().expandRecipeItemStackInputs((List)this.recipe.getInput());
        expandedInputs.add(this.validGems);
        ingredients.setInputLists((Class)ItemStack.class, (List)expandedInputs);
        ingredients.setOutput((Class)ItemStack.class, (Object)this.recipe.getOutput());
    }
    
    @Nonnull
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final List<String> tooltip = Lists.newArrayList();
        if (mouseX >= 40 && mouseX <= 60 && mouseY >= 21 && mouseY <= 34) {
            tooltip.add(TextHelper.localize("jei.bloodmagic.recipe.minimumSouls", this.recipe.getMinimumSouls()));
            tooltip.add(TextHelper.localize("jei.bloodmagic.recipe.soulsDrained", this.recipe.getSoulDrain()));
        }
        return tooltip;
    }
    
    public RecipeTartaricForge getRecipe() {
        return this.recipe;
    }
    
    public enum DefaultWill
    {
        SOUL(new ItemStack(RegistrarBloodMagicItems.MONSTER_SOUL, 1, 0), 64.0), 
        PETTY(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 0), 64.0), 
        LESSER(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 1), 256.0), 
        COMMON(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 2), 1024.0), 
        GREATER(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 3), 4096.0), 
        GRAND(new ItemStack(RegistrarBloodMagicItems.SOUL_GEM, 1, 4), 16384.0);
        
        public final ItemStack willStack;
        public final double minSouls;
        
        private DefaultWill(final ItemStack willStack, final double minSouls) {
            this.willStack = willStack;
            this.minSouls = minSouls;
        }
    }
}
