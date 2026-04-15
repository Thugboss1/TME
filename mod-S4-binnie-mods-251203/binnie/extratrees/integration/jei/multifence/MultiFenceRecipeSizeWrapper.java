// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.multifence;

import java.util.List;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import binnie.extratrees.wood.WoodManager;
import java.util.Collections;
import net.minecraft.util.NonNullList;
import mezz.jei.api.ingredients.IIngredients;
import binnie.extratrees.blocks.decor.MultiFenceRecipePattern;
import javax.annotation.Nullable;
import binnie.extratrees.wood.planks.IPlankType;
import mezz.jei.api.recipe.IRecipeWrapper;

public class MultiFenceRecipeSizeWrapper implements IRecipeWrapper
{
    @Nullable
    private final IPlankType plankType;
    @Nullable
    private final IPlankType plankTypeSecond;
    private final MultiFenceRecipePattern pattern;
    private final String[] recipePattern;
    
    public MultiFenceRecipeSizeWrapper(final MultiFenceRecipePattern pattern) {
        this(pattern, null, null);
    }
    
    public MultiFenceRecipeSizeWrapper(final MultiFenceRecipePattern pattern, @Nullable final IPlankType plankType) {
        this(pattern, plankType, null);
    }
    
    public MultiFenceRecipeSizeWrapper(final MultiFenceRecipePattern pattern, @Nullable final IPlankType plankType, @Nullable final IPlankType plankTypeSecond) {
        this.pattern = pattern;
        final String recipe = pattern.getPattern();
        (this.recipePattern = new String[3])[0] = recipe.substring(0, 3);
        this.recipePattern[1] = recipe.substring(3, 6);
        this.recipePattern[2] = recipe.substring(6);
        this.plankType = plankType;
        this.plankTypeSecond = plankTypeSecond;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        final int typeCount = this.pattern.getTypeCount();
        final List<List<ItemStack>> types = (List<List<ItemStack>>)NonNullList.func_191196_a();
        if (this.plankType != null) {
            types.add(Collections.singletonList(this.plankType.getStack(false)));
        }
        else {
            final List<ItemStack> planks = new ArrayList<ItemStack>(WoodManager.getAllPlankStacks().values());
            Collections.shuffle(planks);
            types.add(planks);
        }
        if (typeCount > 1) {
            if (this.plankTypeSecond != null) {
                types.add(Collections.singletonList(this.plankTypeSecond.getStack(false)));
            }
            else {
                List<ItemStack> planks;
                if (this.plankType != null) {
                    planks = new ArrayList<ItemStack>(WoodManager.getAllPlankStacks(this.plankType));
                }
                else {
                    planks = new ArrayList<ItemStack>(WoodManager.getAllPlankStacks().values());
                }
                Collections.shuffle(planks);
                types.add(planks);
            }
        }
        else {
            types.add(types.get(0));
        }
        final List<List<ItemStack>> itemInputs = (List<List<ItemStack>>)NonNullList.func_191197_a(9, (Object)NonNullList.func_191196_a());
        for (int p = 0; p < 3; ++p) {
            final String pattern = this.recipePattern[p];
            for (int index = 0; index < 3; ++index) {
                final char c = pattern.charAt(index);
                if (c == '0') {
                    itemInputs.set(p * 3 + index, types.get(0));
                }
                else if (c == '1') {
                    itemInputs.set(p * 3 + index, types.get(1));
                }
                else {
                    itemInputs.set(p * 3 + index, (List<ItemStack>)NonNullList.func_191197_a(1, (Object)ItemStack.field_190927_a));
                }
            }
        }
        final List<List<ItemStack>> itemOutputs = new ArrayList<List<ItemStack>>();
        final int size = (typeCount > 1 || this.plankType == null) ? types.get(1).size() : 1;
        final List<ItemStack> outputs = new ArrayList<ItemStack>();
        itemOutputs.add(outputs);
        for (int i = 0; i < size; ++i) {
            IPlankType primary = this.plankType;
            if (primary == null) {
                final ItemStack item = types.get(0).get(i);
                primary = WoodManager.getPlankType(item);
            }
            IPlankType secondary = this.plankTypeSecond;
            if (secondary == null) {
                final ItemStack itemSecond = types.get(1).get(i);
                secondary = WoodManager.getPlankType(itemSecond);
            }
            outputs.add(this.pattern.createFence(primary, secondary));
        }
        ingredients.setOutputLists((Class)ItemStack.class, (List)itemOutputs);
        ingredients.setInputLists((Class)ItemStack.class, (List)itemInputs);
    }
}
