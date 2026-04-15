// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.recipes;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.io.IOException;
import java.util.List;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.nbt.NBTBase;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.LinkedList;
import forestry.core.network.IStreamable;
import forestry.api.core.INbtWritable;

public class RecipeMemory implements INbtWritable, IStreamable
{
    private static final int capacity = 9;
    private final LinkedList<MemorizedRecipe> memorizedRecipes;
    private long lastUpdate;
    
    public RecipeMemory() {
        this.memorizedRecipes = new LinkedList<MemorizedRecipe>();
    }
    
    public RecipeMemory(final NBTTagCompound nbt) {
        this.memorizedRecipes = new LinkedList<MemorizedRecipe>();
        if (!nbt.func_74764_b("RecipeMemory")) {
            return;
        }
        final NBTTagList nbttaglist = nbt.func_150295_c("RecipeMemory", 10);
        for (int j = 0; j < nbttaglist.func_74745_c(); ++j) {
            final NBTTagCompound recipeNbt = nbttaglist.func_150305_b(j);
            final MemorizedRecipe recipe = new MemorizedRecipe(recipeNbt);
            if (recipe.getSelectedRecipe() != null) {
                this.memorizedRecipes.add(recipe);
            }
        }
    }
    
    public long getLastUpdate() {
        return this.lastUpdate;
    }
    
    public void memorizeRecipe(final long worldTime, final MemorizedRecipe recipe) {
        if (recipe.getSelectedRecipe() == null) {
            return;
        }
        recipe.updateLastUse(this.lastUpdate = worldTime);
        if (recipe.hasRecipeConflict()) {
            recipe.removeRecipeConflicts();
        }
        final MemorizedRecipe memory = this.getExistingMemorizedRecipe(recipe.getSelectedRecipe());
        if (memory != null) {
            this.updateExistingRecipe(memory, recipe);
            return;
        }
        if (this.memorizedRecipes.size() < 9) {
            this.memorizedRecipes.add(recipe);
        }
        else {
            final MemorizedRecipe oldest = this.getOldestUnlockedRecipe();
            if (oldest != null) {
                this.memorizedRecipes.remove(oldest);
                this.memorizedRecipes.add(recipe);
            }
        }
    }
    
    private void updateExistingRecipe(final MemorizedRecipe existingRecipe, final MemorizedRecipe updatedRecipe) {
        if (existingRecipe.isLocked() != updatedRecipe.isLocked()) {
            updatedRecipe.toggleLock();
        }
        final int index = this.memorizedRecipes.indexOf(existingRecipe);
        this.memorizedRecipes.set(index, updatedRecipe);
    }
    
    @Nullable
    private MemorizedRecipe getOldestUnlockedRecipe() {
        MemorizedRecipe oldest = null;
        for (final MemorizedRecipe existing : this.memorizedRecipes) {
            if (oldest != null && oldest.getLastUsed() < existing.getLastUsed()) {
                continue;
            }
            if (existing.isLocked()) {
                continue;
            }
            oldest = existing;
        }
        return oldest;
    }
    
    @Nullable
    public MemorizedRecipe getRecipe(final int recipeIndex) {
        if (recipeIndex < 0 || recipeIndex >= this.memorizedRecipes.size()) {
            return null;
        }
        return this.memorizedRecipes.get(recipeIndex);
    }
    
    public ItemStack getRecipeDisplayOutput(final int recipeIndex) {
        final MemorizedRecipe recipe = this.getRecipe(recipeIndex);
        if (recipe == null) {
            return ItemStack.field_190927_a;
        }
        return recipe.getOutputIcon();
    }
    
    public boolean isLocked(final int recipeIndex) {
        final MemorizedRecipe recipe = this.getRecipe(recipeIndex);
        return recipe != null && recipe.isLocked();
    }
    
    public void toggleLock(final long worldTime, final int recipeIndex) {
        this.lastUpdate = worldTime;
        if (this.memorizedRecipes.size() > recipeIndex) {
            this.memorizedRecipes.get(recipeIndex).toggleLock();
        }
    }
    
    @Nullable
    private MemorizedRecipe getExistingMemorizedRecipe(@Nullable final IRecipe recipe) {
        if (recipe != null) {
            for (final MemorizedRecipe memorizedRecipe : this.memorizedRecipes) {
                if (memorizedRecipe.hasRecipe(recipe)) {
                    return memorizedRecipe;
                }
            }
        }
        return null;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        final NBTTagList nbttaglist = new NBTTagList();
        for (final MemorizedRecipe recipe : this.memorizedRecipes) {
            if (recipe != null && recipe.getSelectedRecipe() != null) {
                final NBTTagCompound recipeNbt = new NBTTagCompound();
                recipe.writeToNBT(recipeNbt);
                nbttaglist.func_74742_a((NBTBase)recipeNbt);
            }
        }
        nbttagcompound.func_74782_a("RecipeMemory", (NBTBase)nbttaglist);
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.writeStreamables(this.memorizedRecipes);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        data.readStreamables(this.memorizedRecipes, MemorizedRecipe::new);
    }
}
