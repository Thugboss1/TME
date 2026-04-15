// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.recipe;

import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import java.util.Collections;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.Optional;
import java.util.Iterator;
import mezz.jei.api.gui.IGuiIngredient;
import java.util.Map;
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

public class RecipeTypeCrafting implements IRecipeType
{
    public static final RecipeTypeCrafting INSTANCE;
    public static final ResourceLocation NAME;
    public static final IntSet SLOTS;
    public static final List<String> CATEGORIES;
    public static final Color COLOR;
    public static final Color COLOR_DISABLED;
    
    protected RecipeTypeCrafting() {
    }
    
    @Override
    public ResourceLocation getName() {
        return RecipeTypeCrafting.NAME;
    }
    
    @Override
    public String getLocalizedName() {
        return I18n.func_74838_a("recipe.packagedauto.crafting");
    }
    
    @Override
    public String getLocalizedNameShort() {
        return I18n.func_74838_a("recipe.packagedauto.crafting.short");
    }
    
    @Override
    public IRecipeInfo getNewRecipeInfo() {
        return new RecipeInfoCrafting();
    }
    
    @Override
    public IntSet getEnabledSlots() {
        return RecipeTypeCrafting.SLOTS;
    }
    
    @Override
    public List<String> getJEICategories() {
        return RecipeTypeCrafting.CATEGORIES;
    }
    
    @Optional.Method(modid = "jei")
    @Override
    public Int2ObjectMap<ItemStack> getRecipeTransferMap(final IRecipeLayout recipeLayout, final String category) {
        final Int2ObjectMap<ItemStack> map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = recipeLayout.getItemStacks().getGuiIngredients();
        int index = 0;
        final int[] slotArray = RecipeTypeCrafting.SLOTS.toIntArray();
        for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> entry : ingredients.entrySet()) {
            final IGuiIngredient<ItemStack> ingredient = (IGuiIngredient<ItemStack>)entry.getValue();
            if (ingredient.isInput()) {
                final ItemStack displayed = (ItemStack)((IGuiIngredient)entry.getValue()).getDisplayedIngredient();
                if (displayed != null && !displayed.func_190926_b()) {
                    map.put(slotArray[index], (Object)displayed);
                }
                ++index;
            }
            if (index >= 9) {
                break;
            }
        }
        return map;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Object getRepresentation() {
        return new ItemStack(Blocks.field_150462_ai);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Color getSlotColor(final int slot) {
        if (!RecipeTypeCrafting.SLOTS.contains(slot) && slot != 85) {
            return RecipeTypeCrafting.COLOR_DISABLED;
        }
        return RecipeTypeCrafting.COLOR;
    }
    
    static {
        INSTANCE = new RecipeTypeCrafting();
        NAME = new ResourceLocation("packagedauto:crafting");
        CATEGORIES = Collections.singletonList("minecraft.crafting");
        COLOR = new Color(139, 139, 139);
        COLOR_DISABLED = new Color(64, 64, 64);
        SLOTS = (IntSet)new IntRBTreeSet();
        for (int i = 3; i < 6; ++i) {
            for (int j = 3; j < 6; ++j) {
                RecipeTypeCrafting.SLOTS.add(9 * i + j);
            }
        }
    }
}
