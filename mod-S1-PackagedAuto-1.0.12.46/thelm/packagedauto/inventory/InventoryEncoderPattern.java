// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.inventory;

import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import java.util.function.Predicate;
import it.unimi.dsi.fastutil.ints.IntSet;
import thelm.packagedauto.api.IPackagePattern;
import java.util.List;
import java.util.Collections;
import thelm.packagedauto.recipe.RecipeTypeProcessing;
import thelm.packagedauto.api.RecipeTypeRegistry;
import net.minecraft.util.ResourceLocation;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.tile.TileBase;
import thelm.packagedauto.api.IRecipeInfo;
import thelm.packagedauto.api.IRecipeType;
import thelm.packagedauto.tile.TileEncoder;

public class InventoryEncoderPattern extends InventoryTileBase
{
    public final TileEncoder tile;
    public IRecipeType recipeType;
    public IRecipeInfo recipeInfo;
    
    public InventoryEncoderPattern(final TileEncoder tile) {
        super(tile, 99);
        this.tile = tile;
        this.validateRecipeType();
    }
    
    @Override
    public void func_70299_a(final int index, final ItemStack stack) {
        super.func_70299_a(index, stack);
        this.updateRecipeInfo(true);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.recipeType = RecipeTypeRegistry.getRecipeType(new ResourceLocation(nbt.func_74779_i("RecipeType")));
        this.validateRecipeType();
        this.updateRecipeInfo(false);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        super.writeToNBT(nbt);
        this.validateRecipeType();
        nbt.func_74778_a("RecipeType", this.recipeType.getName().toString());
        return nbt;
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack stack) {
        this.validateRecipeType();
        return (index < 81 || (this.recipeType.canSetOutput() && index < 90)) && this.recipeType.getEnabledSlots().contains(index);
    }
    
    public void validateRecipeType() {
        if (this.recipeType == null) {
            this.recipeType = RecipeTypeProcessing.INSTANCE;
        }
    }
    
    public void updateRecipeInfo(final boolean mark) {
        this.validateRecipeType();
        final IRecipeInfo info = this.recipeType.getNewRecipeInfo();
        info.generateFromStacks(this.stacks.subList(0, 81), this.recipeType.canSetOutput() ? this.stacks.subList(81, 90) : Collections.emptyList(), this.tile.func_145831_w());
        if (info.isValid()) {
            if (this.recipeInfo == null || !this.recipeInfo.equals(info)) {
                this.recipeInfo = info;
                if (!this.recipeType.canSetOutput()) {
                    for (int i = 81; i < 90; ++i) {
                        this.stacks.set(i, (Object)ItemStack.field_190927_a);
                    }
                    final List<ItemStack> outputs = info.getOutputs();
                    final int size = outputs.size();
                    int startIndex = 81;
                    switch (size) {
                        case 1: {
                            ++startIndex;
                        }
                        case 2:
                        case 3: {
                            startIndex += 3;
                            break;
                        }
                    }
                    for (int j = 0; j < size; ++j) {
                        this.stacks.set(startIndex + j, (Object)outputs.get(j).func_77946_l());
                    }
                }
                for (int i = 90; i < 99; ++i) {
                    this.stacks.set(i, (Object)ItemStack.field_190927_a);
                }
                final List<IPackagePattern> patterns = info.getPatterns();
                for (int k = 0; k < patterns.size() && k < 9; ++k) {
                    this.stacks.set(90 + k, (Object)patterns.get(k).getOutput().func_77946_l());
                }
                if (mark) {
                    this.syncTile(false);
                    this.func_70296_d();
                }
            }
        }
        else if (this.recipeInfo != null) {
            this.recipeInfo = null;
            if (!this.recipeType.canSetOutput()) {
                for (int i = 81; i < 90; ++i) {
                    this.stacks.set(i, (Object)ItemStack.field_190927_a);
                }
            }
            for (int i = 90; i < 99; ++i) {
                this.stacks.set(i, (Object)ItemStack.field_190927_a);
            }
            if (mark) {
                this.syncTile(false);
                this.func_70296_d();
            }
        }
    }
    
    public void cycleRecipeType(final boolean reverse) {
        this.validateRecipeType();
        this.recipeType = RecipeTypeRegistry.getNextRecipeType(this.recipeType, reverse);
        this.validateRecipeType();
        final IntSet enabledSlots = this.recipeType.getEnabledSlots();
        for (int i = 0; i < 90; ++i) {
            if (!enabledSlots.contains(i)) {
                this.stacks.set(i, (Object)ItemStack.field_190927_a);
            }
        }
        this.updateRecipeInfo(true);
        for (final InventoryEncoderPattern patternInventory : this.tile.patternInventories) {
            if (patternInventory != this) {
                patternInventory.setRecipeTypeIfEmpty(this.recipeType);
            }
        }
    }
    
    public void setRecipeTypeIfEmpty(final IRecipeType recipeType) {
        if (this.stacks.stream().allMatch(ItemStack::func_190926_b)) {
            this.recipeType = recipeType;
            this.validateRecipeType();
            this.updateRecipeInfo(true);
        }
    }
    
    public void setRecipe(final Int2ObjectMap<ItemStack> map) {
        if (this.recipeType.canSetOutput()) {
            for (int i = 0; i < 90; ++i) {
                this.stacks.set(i, (Object)ItemStack.field_190927_a);
            }
        }
        else {
            for (int i = 0; i < 81; ++i) {
                this.stacks.set(i, (Object)ItemStack.field_190927_a);
            }
        }
        if (map != null) {
            for (final Int2ObjectMap.Entry<ItemStack> entry : map.int2ObjectEntrySet()) {
                this.stacks.set(entry.getIntKey(), entry.getValue());
            }
        }
        this.updateRecipeInfo(true);
    }
}
