// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.util;

import thelm.packagedauto.item.ItemPackage;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.item.ItemStack;
import java.util.List;
import thelm.packagedauto.api.IRecipeInfo;
import thelm.packagedauto.api.IPackagePattern;

public class PatternHelper implements IPackagePattern
{
    public final IRecipeInfo recipeInfo;
    public final int index;
    public final List<ItemStack> inputs;
    public final ItemStack output;
    
    public PatternHelper(final IRecipeInfo recipeInfo, final int index) {
        this(recipeInfo, index, false);
    }
    
    public PatternHelper(final IRecipeInfo recipeInfo, final int index, final boolean condense) {
        this.recipeInfo = recipeInfo;
        this.index = index;
        List<ItemStack> recipeInputs = recipeInfo.getInputs();
        recipeInputs = recipeInputs.subList(9 * index, Math.min(9 * index + 9, recipeInputs.size()));
        if (condense) {
            this.inputs = (List<ItemStack>)ImmutableList.copyOf((Collection)MiscUtil.condenseStacks(recipeInputs));
        }
        else {
            this.inputs = (List<ItemStack>)ImmutableList.copyOf((Collection)recipeInputs);
        }
        this.output = ItemPackage.makePackage(recipeInfo, index);
    }
    
    @Override
    public IRecipeInfo getRecipeInfo() {
        return this.recipeInfo;
    }
    
    @Override
    public int getIndex() {
        return this.index;
    }
    
    @Override
    public List<ItemStack> getInputs() {
        return this.inputs;
    }
    
    @Override
    public ItemStack getOutput() {
        return this.output.func_77946_l();
    }
}
