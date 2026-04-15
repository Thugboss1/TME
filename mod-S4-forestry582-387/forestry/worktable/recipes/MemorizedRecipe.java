// 
// Decompiled by Procyon v0.6.0
// 

package forestry.worktable.recipes;

import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.nbt.NBTTagList;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import forestry.core.utils.NBTUtilForestry;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import forestry.core.utils.InventoryUtil;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import java.util.ArrayList;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.item.crafting.IRecipe;
import java.util.List;
import forestry.worktable.inventory.InventoryCraftingForestry;
import forestry.core.network.IStreamable;
import forestry.api.core.INbtReadable;
import forestry.api.core.INbtWritable;

public final class MemorizedRecipe implements INbtWritable, INbtReadable, IStreamable
{
    private InventoryCraftingForestry craftMatrix;
    private List<IRecipe> recipes;
    private int selectedRecipe;
    private long lastUsed;
    private boolean locked;
    
    public MemorizedRecipe(final PacketBufferForestry data) throws IOException {
        this.craftMatrix = new InventoryCraftingForestry();
        this.recipes = new ArrayList<IRecipe>();
        this.readData(data);
    }
    
    public MemorizedRecipe(final NBTTagCompound nbt) {
        this.craftMatrix = new InventoryCraftingForestry();
        this.recipes = new ArrayList<IRecipe>();
        this.readFromNBT(nbt);
    }
    
    public MemorizedRecipe(final InventoryCraftingForestry craftMatrix, final List<IRecipe> recipes) {
        this.craftMatrix = new InventoryCraftingForestry();
        this.recipes = new ArrayList<IRecipe>();
        InventoryUtil.deepCopyInventoryContents((IInventory)craftMatrix, (IInventory)this.craftMatrix);
        this.recipes = recipes;
    }
    
    public InventoryCraftingForestry getCraftMatrix() {
        return this.craftMatrix;
    }
    
    public void setCraftMatrix(final InventoryCraftingForestry craftMatrix) {
        this.craftMatrix = craftMatrix;
    }
    
    public void incrementRecipe() {
        ++this.selectedRecipe;
        if (this.selectedRecipe >= this.recipes.size()) {
            this.selectedRecipe = 0;
        }
    }
    
    public void decrementRecipe() {
        --this.selectedRecipe;
        if (this.selectedRecipe < 0) {
            this.selectedRecipe = this.recipes.size() - 1;
        }
    }
    
    public boolean hasRecipeConflict() {
        return this.recipes.size() > 1;
    }
    
    public void removeRecipeConflicts() {
        final IRecipe recipe = this.getSelectedRecipe();
        this.recipes.clear();
        this.recipes.add(recipe);
        this.selectedRecipe = 0;
    }
    
    public ItemStack getOutputIcon() {
        final IRecipe selectedRecipe = this.getSelectedRecipe();
        if (selectedRecipe != null) {
            final ItemStack recipeOutput = selectedRecipe.func_77572_b((InventoryCrafting)this.craftMatrix);
            if (!recipeOutput.func_190926_b()) {
                return recipeOutput;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public ItemStack getCraftingResult(final InventoryCrafting inventoryCrafting, final World world) {
        final IRecipe selectedRecipe = this.getSelectedRecipe();
        if (selectedRecipe != null && selectedRecipe.func_77569_a(inventoryCrafting, world)) {
            final ItemStack recipeOutput = selectedRecipe.func_77572_b(inventoryCrafting);
            if (!recipeOutput.func_190926_b()) {
                return recipeOutput;
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Nullable
    public IRecipe getSelectedRecipe() {
        if (this.recipes.isEmpty()) {
            return null;
        }
        return this.recipes.get(this.selectedRecipe);
    }
    
    public boolean hasRecipe(@Nullable final IRecipe recipe) {
        return this.recipes.contains(recipe);
    }
    
    public void updateLastUse(final long lastUsed) {
        this.lastUsed = lastUsed;
    }
    
    public long getLastUsed() {
        return this.lastUsed;
    }
    
    public void toggleLock() {
        this.locked = !this.locked;
    }
    
    public boolean isLocked() {
        return this.locked;
    }
    
    @Override
    public final void readFromNBT(final NBTTagCompound nbttagcompound) {
        InventoryUtil.readFromNBT((IInventory)this.craftMatrix, nbttagcompound);
        this.lastUsed = nbttagcompound.func_74763_f("LastUsed");
        this.locked = nbttagcompound.func_74767_n("Locked");
        if (nbttagcompound.func_74764_b("SelectedRecipe")) {
            this.selectedRecipe = nbttagcompound.func_74762_e("SelectedRecipe");
        }
        this.recipes.clear();
        final NBTTagList recipesNbt = nbttagcompound.func_150295_c("Recipes", NBTUtilForestry.EnumNBTType.STRING.ordinal());
        for (int i = 0; i < recipesNbt.func_74745_c(); ++i) {
            final String recipeKey = recipesNbt.func_150307_f(i);
            final ResourceLocation key = new ResourceLocation(recipeKey);
            final IRecipe recipe = (IRecipe)ForgeRegistries.RECIPES.getValue(key);
            if (recipe != null) {
                this.recipes.add(recipe);
            }
        }
        if (this.selectedRecipe > this.recipes.size()) {
            this.selectedRecipe = 0;
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        InventoryUtil.writeToNBT((IInventory)this.craftMatrix, nbttagcompound);
        nbttagcompound.func_74772_a("LastUsed", this.lastUsed);
        nbttagcompound.func_74757_a("Locked", this.locked);
        nbttagcompound.func_74768_a("SelectedRecipe", this.selectedRecipe);
        final NBTTagList recipesNbt = new NBTTagList();
        for (final IRecipe recipe : this.recipes) {
            final ResourceLocation recipeKey = ForgeRegistries.RECIPES.getKey((IForgeRegistryEntry)recipe);
            if (recipeKey != null) {
                recipesNbt.func_74742_a((NBTBase)new NBTTagString(recipeKey.toString()));
            }
        }
        nbttagcompound.func_74782_a("Recipes", (NBTBase)recipesNbt);
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBufferForestry data) {
        data.writeInventory((IInventory)this.craftMatrix);
        data.writeBoolean(this.locked);
        data.func_150787_b(this.selectedRecipe);
        data.func_150787_b(this.recipes.size());
        for (final IRecipe recipe : this.recipes) {
            final ResourceLocation recipeId = ForgeRegistries.RECIPES.getKey((IForgeRegistryEntry)recipe);
            if (recipeId != null) {
                data.func_180714_a(recipeId.toString());
            }
        }
    }
    
    @Override
    public void readData(final PacketBufferForestry data) throws IOException {
        data.readInventory((IInventory)this.craftMatrix);
        this.locked = data.readBoolean();
        this.selectedRecipe = data.func_150792_a();
        this.recipes.clear();
        for (int recipeCount = data.func_150792_a(), i = 0; i < recipeCount; ++i) {
            final String recipeId = data.readString();
            final IRecipe recipe = (IRecipe)ForgeRegistries.RECIPES.getValue(new ResourceLocation(recipeId));
            if (recipe != null) {
                this.recipes.add(recipe);
            }
        }
    }
}
