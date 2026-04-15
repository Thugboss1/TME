// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.recipe;

import java.util.stream.IntStream;
import it.unimi.dsi.fastutil.ints.IntRBTreeSet;
import java.util.function.Supplier;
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
import thelm.packagedauto.api.MiscUtil;
import java.util.Collections;
import thelm.packagedauto.integration.jei.PackagedAutoJEIPlugin;
import net.minecraftforge.fml.common.Loader;
import java.util.List;
import thelm.packagedauto.api.IRecipeInfo;
import net.minecraft.util.text.translation.I18n;
import java.awt.Color;
import it.unimi.dsi.fastutil.ints.IntSet;
import net.minecraft.util.ResourceLocation;
import thelm.packagedauto.api.IRecipeType;

public class RecipeTypeProcessing implements IRecipeType
{
    public static final RecipeTypeProcessing INSTANCE;
    public static final ResourceLocation NAME;
    public static final IntSet SLOTS;
    public static final Color COLOR;
    
    protected RecipeTypeProcessing() {
    }
    
    @Override
    public ResourceLocation getName() {
        return RecipeTypeProcessing.NAME;
    }
    
    @Override
    public String getLocalizedName() {
        return I18n.func_74838_a("recipe.packagedauto.processing");
    }
    
    @Override
    public String getLocalizedNameShort() {
        return I18n.func_74838_a("recipe.packagedauto.processing.short");
    }
    
    @Override
    public IRecipeInfo getNewRecipeInfo() {
        return new RecipeInfoProcessing();
    }
    
    @Override
    public IntSet getEnabledSlots() {
        return RecipeTypeProcessing.SLOTS;
    }
    
    @Override
    public boolean canSetOutput() {
        return true;
    }
    
    @Override
    public boolean hasMachine() {
        return false;
    }
    
    @Override
    public List<String> getJEICategories() {
        return MiscUtil.conditionalSupplier(() -> Loader.isModLoaded("jei"), () -> PackagedAutoJEIPlugin::getAllRecipeCategories, () -> Collections::emptyList).get();
    }
    
    @Optional.Method(modid = "jei")
    @Override
    public Int2ObjectMap<ItemStack> getRecipeTransferMap(final IRecipeLayout recipeLayout, final String category) {
        final Int2ObjectMap<ItemStack> map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
        final Map<Integer, ? extends IGuiIngredient<ItemStack>> ingredients = recipeLayout.getItemStacks().getGuiIngredients();
        int inputIndex = 0;
        int outputIndex = 81;
        for (final Map.Entry<Integer, ? extends IGuiIngredient<ItemStack>> entry : ingredients.entrySet()) {
            final IGuiIngredient<ItemStack> ingredient = (IGuiIngredient<ItemStack>)entry.getValue();
            if (ingredient.isInput()) {
                if (inputIndex >= 81) {
                    continue;
                }
                final ItemStack displayed = (ItemStack)((IGuiIngredient)entry.getValue()).getDisplayedIngredient();
                if (displayed != null && !displayed.func_190926_b()) {
                    map.put(inputIndex, (Object)displayed);
                }
                ++inputIndex;
            }
            else {
                if (outputIndex >= 90) {
                    continue;
                }
                final ItemStack displayed = (ItemStack)((IGuiIngredient)entry.getValue()).getDisplayedIngredient();
                if (displayed != null && !displayed.func_190926_b()) {
                    map.put(outputIndex, (Object)displayed);
                }
                ++outputIndex;
            }
            if (inputIndex >= 81 && outputIndex >= 90) {
                break;
            }
        }
        return map;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Object getRepresentation() {
        return new ItemStack(Blocks.field_150460_al);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public Color getSlotColor(final int slot) {
        return RecipeTypeProcessing.COLOR;
    }
    
    static {
        INSTANCE = new RecipeTypeProcessing();
        NAME = new ResourceLocation("packagedauto:processing");
        COLOR = new Color(139, 139, 139);
        SLOTS = (IntSet)new IntRBTreeSet();
        IntStream.range(0, 90).forEachOrdered(RecipeTypeProcessing.SLOTS::add);
    }
}
