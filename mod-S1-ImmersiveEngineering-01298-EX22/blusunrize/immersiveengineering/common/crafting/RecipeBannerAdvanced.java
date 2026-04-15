// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.crafting;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.tileentity.BannerPattern;
import java.util.LinkedHashMap;
import net.minecraft.item.crafting.RecipesBanners;

public class RecipeBannerAdvanced extends RecipesBanners.RecipeAddPattern
{
    public static LinkedHashMap<BannerPattern, RecipeReference> advancedPatterns;
    
    public static void addAdvancedPatternRecipe(final BannerPattern pattern, final IngredientStack stack, final int... offset) {
        if (offset != null && offset.length > 0) {
            final int[] slotOffset = { offset[0], 0 };
            if (offset.length > 1) {
                slotOffset[1] = offset[1];
            }
            RecipeBannerAdvanced.advancedPatterns.put(pattern, new RecipeReference(stack, slotOffset));
        }
        else {
            RecipeBannerAdvanced.advancedPatterns.put(pattern, new RecipeReference(stack));
        }
    }
    
    @Nullable
    protected BannerPattern func_190933_c(final InventoryCrafting invCrafting) {
        for (final BannerPattern pattern : BannerPattern.values()) {
            if (RecipeBannerAdvanced.advancedPatterns.containsKey(pattern)) {
                final RecipeReference ref = RecipeBannerAdvanced.advancedPatterns.get(pattern);
                boolean matchesPattern = true;
                boolean hasIngr = false;
                boolean hasColour = false;
                for (int i = 0; i < invCrafting.func_70302_i_() && matchesPattern; ++i) {
                    final ItemStack itemstack = invCrafting.func_70301_a(i);
                    if (!itemstack.func_190926_b() && itemstack.func_77973_b() != Items.field_179564_cE) {
                        if (Utils.isDye(itemstack)) {
                            if (hasColour) {
                                matchesPattern = false;
                                break;
                            }
                            hasColour = true;
                        }
                        else {
                            if (hasIngr || !ref.ingredient.matchesItemStack(itemstack)) {
                                matchesPattern = false;
                                break;
                            }
                            if (ref.offsetToBanner[0] != 0 || ref.offsetToBanner[1] != 0) {
                                final int w = invCrafting.func_174922_i();
                                final int h = invCrafting.func_174923_h();
                                final int bannerSlot = i - ref.offsetToBanner[0] - ref.offsetToBanner[1] * w;
                                if ((i % w == 0 && ref.offsetToBanner[0] > 0) || (i % w == w - 1 && ref.offsetToBanner[0] < 0) || (i / h == 0 && ref.offsetToBanner[1] > 0) || (i / h == h - 1 && ref.offsetToBanner[1] < 0) || bannerSlot < 0 || bannerSlot >= invCrafting.func_70302_i_()) {
                                    matchesPattern = false;
                                    break;
                                }
                                final ItemStack bannerCheck = invCrafting.func_70301_a(bannerSlot);
                                if (bannerCheck.func_190926_b() || bannerCheck.func_77973_b() != Items.field_179564_cE) {
                                    matchesPattern = false;
                                    break;
                                }
                            }
                            hasIngr = true;
                        }
                    }
                }
                if (!hasIngr) {
                    matchesPattern = false;
                }
                if (matchesPattern) {
                    return pattern;
                }
            }
        }
        return null;
    }
    
    static {
        RecipeBannerAdvanced.advancedPatterns = new LinkedHashMap<BannerPattern, RecipeReference>();
    }
    
    private static class RecipeReference
    {
        IngredientStack ingredient;
        int[] offsetToBanner;
        
        public RecipeReference(final IngredientStack ingredient) {
            this.offsetToBanner = new int[2];
            this.ingredient = ingredient;
        }
        
        public RecipeReference(final IngredientStack ingredient, final int[] offsetToBanner) {
            this.offsetToBanner = new int[2];
            this.ingredient = ingredient;
            this.offsetToBanner = offsetToBanner;
        }
    }
}
