// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.recipe;

import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import java.util.Collections;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraftforge.fml.common.Optional;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
import org.apache.commons.lang3.ArrayUtils;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.item.ItemStack;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import mezz.jei.api.gui.IRecipeLayout;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.util.text.translation.I18n;
import java.awt.Color;
import java.util.List;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.api.IRecipeType;

public class RecipeTypeFusion implements IRecipeType
{
    public static final RecipeTypeFusion INSTANCE;
    public static final ResourceLocation NAME;
    public static final IntSet SLOTS;
    public static final List<String> CATEGORIES;
    public static final Color COLOR;
    public static final Color COLOR_CENTER;
    public static final Color COLOR_DISABLED;
    
    public ResourceLocation getName() {
        return RecipeTypeFusion.NAME;
    }
    
    public String getLocalizedName() {
        return I18n.func_74838_a("recipe.packageddraconic.fusion");
    }
    
    public String getLocalizedNameShort() {
        return I18n.func_74838_a("recipe.packageddraconic.fusion.short");
    }
    
    public IRecipeInfo getNewRecipeInfo() {
        return (IRecipeInfo)new RecipeInfoFusion();
    }
    
    public IntSet getEnabledSlots() {
        return RecipeTypeFusion.SLOTS;
    }
    
    public List<String> getJEICategories() {
        return RecipeTypeFusion.CATEGORIES;
    }
    
    @Optional.Method(modid = "jei")
    public Int2ObjectMap<ItemStack> getRecipeTransferMap(final IRecipeLayout recipeLayout, final String category) {
        final Int2ObjectMap<ItemStack> map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = recipeLayout.getItemStacks().getGuiIngredients();
        int index = 0;
        final int[] slotArray = RecipeTypeFusion.SLOTS.toIntArray();
        ArrayUtils.shift(slotArray, 0, 25, 1);
        for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> entry : ingredients.entrySet()) {
            final IGuiIngredient<ItemStack> ingredient = (IGuiIngredient<ItemStack>)entry.getValue();
            if (ingredient.isInput()) {
                final ItemStack displayed = (ItemStack)((IGuiIngredient)entry.getValue()).getDisplayedIngredient();
                if (displayed != null && !displayed.func_190926_b()) {
                    map.put(slotArray[index], (Object)displayed);
                }
                ++index;
            }
            if (index >= 49) {
                break;
            }
        }
        return map;
    }
    
    @SideOnly(Side.CLIENT)
    public Object getRepresentation() {
        return new ItemStack((Block)DEFeatures.fusionCraftingCore);
    }
    
    @SideOnly(Side.CLIENT)
    public Color getSlotColor(final int slot) {
        if (!RecipeTypeFusion.SLOTS.contains(slot) && slot != 85) {
            return RecipeTypeFusion.COLOR_DISABLED;
        }
        if (slot == 40) {
            return RecipeTypeFusion.COLOR_CENTER;
        }
        return RecipeTypeFusion.COLOR;
    }
    
    static {
        INSTANCE = new RecipeTypeFusion();
        NAME = new ResourceLocation("packageddraconic:fusion");
        CATEGORIES = Collections.singletonList("DraconicEvolution.Fusion");
        COLOR = new Color(139, 139, 139);
        COLOR_CENTER = new Color(159, 139, 179);
        COLOR_DISABLED = new Color(64, 64, 64);
        SLOTS = (IntSet)new IntRBTreeSet();
        for (int i = 1; i < 8; ++i) {
            for (int j = 1; j < 8; ++j) {
                RecipeTypeFusion.SLOTS.add(9 * i + j);
            }
        }
    }
}
