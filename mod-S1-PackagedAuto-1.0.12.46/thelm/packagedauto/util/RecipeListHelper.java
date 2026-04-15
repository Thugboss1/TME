// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.util;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import thelm.packagedauto.api.MiscUtil;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.nbt.NBTTagCompound;
import thelm.packagedauto.api.IRecipeInfo;
import java.util.List;
import thelm.packagedauto.api.IRecipeList;

public class RecipeListHelper implements IRecipeList
{
    private List<IRecipeInfo> recipeList;
    
    public RecipeListHelper(final NBTTagCompound nbt) {
        this.recipeList = new ArrayList<IRecipeInfo>();
        this.readFromNBT(nbt);
    }
    
    public RecipeListHelper(final List<IRecipeInfo> recipeList) {
        this.recipeList = new ArrayList<IRecipeInfo>();
        this.setRecipeList(recipeList);
    }
    
    @Override
    public List<IRecipeInfo> getRecipeList() {
        return Collections.unmodifiableList((List<? extends IRecipeInfo>)this.recipeList);
    }
    
    @Override
    public void setRecipeList(final List<IRecipeInfo> recipeList) {
        this.recipeList.clear();
        this.recipeList.addAll(recipeList);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.recipeList.clear();
        if (nbt != null) {
            final NBTTagList tagList = nbt.func_150295_c("Recipes", 10);
            for (int i = 0; i < tagList.func_74745_c(); ++i) {
                final NBTTagCompound tag = tagList.func_150305_b(i);
                final IRecipeInfo recipe = MiscUtil.readRecipeFromNBT(tag);
                if (recipe != null) {
                    this.recipeList.add(recipe);
                }
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        final NBTTagList tagList = new NBTTagList();
        for (final IRecipeInfo recipe : this.recipeList) {
            final NBTTagCompound tag = MiscUtil.writeRecipeToNBT(new NBTTagCompound(), recipe);
            tagList.func_74742_a((NBTBase)tag);
        }
        nbt.func_74782_a("Recipes", (NBTBase)tagList);
        return nbt;
    }
}
