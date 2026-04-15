// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.recipe;

import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.world.World;
import java.util.Collections;
import thelm.packagedauto.api.IRecipeType;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import thelm.packagedauto.api.IRecipeInfo;
import thelm.packagedauto.util.PatternHelper;
import java.util.Collection;
import net.minecraft.inventory.IInventory;
import thelm.packagedauto.api.MiscUtil;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.Container;
import thelm.packagedauto.container.ContainerEmpty;
import java.util.ArrayList;
import thelm.packagedauto.api.IPackagePattern;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.item.crafting.IRecipe;

public class RecipeInfoCrafting implements IRecipeInfoCrafting
{
    IRecipe recipe;
    List<ItemStack> input;
    InventoryCrafting matrix;
    ItemStack output;
    List<IPackagePattern> patterns;
    
    public RecipeInfoCrafting() {
        this.input = new ArrayList<ItemStack>();
        this.matrix = new InventoryCrafting((Container)new ContainerEmpty(), 3, 3);
        this.patterns = new ArrayList<IPackagePattern>();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.input.clear();
        this.output = ItemStack.field_190927_a;
        this.patterns.clear();
        this.recipe = CraftingManager.func_193373_a(new ResourceLocation(nbt.func_74779_i("Recipe")));
        final List<ItemStack> matrixList = new ArrayList<ItemStack>();
        MiscUtil.loadAllItems(nbt.func_150295_c("Matrix", 10), matrixList);
        for (int i = 0; i < 9 && i < matrixList.size(); ++i) {
            this.matrix.func_70299_a(i, (ItemStack)matrixList.get(i));
        }
        if (this.recipe != null) {
            this.input.addAll(MiscUtil.condenseStacks((IInventory)this.matrix));
            this.output = this.recipe.func_77572_b(this.matrix).func_77946_l();
            for (int i = 0; i * 9 < this.input.size(); ++i) {
                this.patterns.add(new PatternHelper(this, i));
            }
        }
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.recipe != null) {
            nbt.func_74778_a("Recipe", this.recipe.getRegistryName().toString());
        }
        final List<ItemStack> matrixList = new ArrayList<ItemStack>();
        for (int i = 0; i < 9; ++i) {
            matrixList.add(this.matrix.func_70301_a(i));
        }
        final NBTTagList matrixTag = MiscUtil.saveAllItems(new NBTTagList(), matrixList);
        nbt.func_74782_a("Matrix", (NBTBase)matrixTag);
        return nbt;
    }
    
    @Override
    public IRecipeType getRecipeType() {
        return RecipeTypeCrafting.INSTANCE;
    }
    
    @Override
    public boolean isValid() {
        return this.recipe != null;
    }
    
    @Override
    public List<IPackagePattern> getPatterns() {
        return Collections.unmodifiableList((List<? extends IPackagePattern>)this.patterns);
    }
    
    @Override
    public List<ItemStack> getInputs() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.input);
    }
    
    @Override
    public ItemStack getOutput() {
        return this.output.func_77946_l();
    }
    
    @Override
    public IRecipe getRecipe() {
        return this.recipe;
    }
    
    @Override
    public InventoryCrafting getMatrix() {
        return this.matrix;
    }
    
    @Override
    public List<ItemStack> getRemainingItems() {
        return (List<ItemStack>)this.recipe.func_179532_b(this.matrix);
    }
    
    @Override
    public void generateFromStacks(final List<ItemStack> input, final List<ItemStack> output, final World world) {
        this.recipe = null;
        this.input.clear();
        this.patterns.clear();
        if (world != null) {
            final int[] slotArray = RecipeTypeCrafting.SLOTS.toIntArray();
            for (int i = 0; i < 9; ++i) {
                final ItemStack toSet = input.get(slotArray[i]);
                toSet.func_190920_e(1);
                this.matrix.func_70299_a(i, toSet.func_77946_l());
            }
            final IRecipe recipe = CraftingManager.func_192413_b(this.matrix, world);
            if (recipe != null) {
                this.recipe = recipe;
                this.input.addAll(MiscUtil.condenseStacks((IInventory)this.matrix));
                this.output = recipe.func_77572_b(this.matrix).func_77946_l();
                for (int j = 0; j * 9 < this.input.size(); ++j) {
                    this.patterns.add(new PatternHelper(this, j));
                }
                return;
            }
        }
        this.matrix.func_174888_l();
    }
    
    @Override
    public Int2ObjectMap<ItemStack> getEncoderStacks() {
        final Int2ObjectMap<ItemStack> map = (Int2ObjectMap<ItemStack>)new Int2ObjectOpenHashMap();
        final int[] slotArray = RecipeTypeCrafting.SLOTS.toIntArray();
        for (int i = 0; i < 9; ++i) {
            map.put(slotArray[i], (Object)this.matrix.func_70301_a(i));
        }
        return map;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof RecipeInfoCrafting) {
            final RecipeInfoCrafting other = (RecipeInfoCrafting)obj;
            return MiscUtil.recipeEquals(this, this.recipe, other, other.recipe);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return MiscUtil.recipeHashCode(this, this.recipe);
    }
}
