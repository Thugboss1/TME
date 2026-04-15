// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Set;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;

public class MixerRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final IngredientStack[] itemInputs;
    public final FluidStack fluidInput;
    public final FluidStack fluidOutput;
    public final int fluidAmount;
    public static ArrayList<MixerRecipe> recipeList;
    
    public MixerRecipe(final FluidStack fluidOutput, final FluidStack fluidInput, final Object[] itemInputs, final int energy) {
        this.fluidOutput = fluidOutput;
        this.fluidAmount = fluidOutput.amount;
        this.fluidInput = fluidInput;
        this.itemInputs = new IngredientStack[(itemInputs == null) ? 0 : itemInputs.length];
        if (itemInputs != null) {
            for (int i = 0; i < itemInputs.length; ++i) {
                this.itemInputs[i] = ApiUtils.createIngredientStack(itemInputs[i]);
            }
        }
        this.totalProcessEnergy = (int)Math.floor(energy * MixerRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(fluidOutput.amount * MixerRecipe.timeModifier);
        this.fluidInputList = Lists.newArrayList((Object[])new FluidStack[] { this.fluidInput });
        this.inputList = Lists.newArrayList((Object[])this.itemInputs);
        this.fluidOutputList = Lists.newArrayList((Object[])new FluidStack[] { this.fluidOutput });
    }
    
    public static MixerRecipe addRecipe(final FluidStack fluidOutput, final FluidStack fluidInput, final Object[] itemInput, final int energy) {
        final MixerRecipe r = new MixerRecipe(fluidOutput, fluidInput, itemInput, energy);
        MixerRecipe.recipeList.add(r);
        return r;
    }
    
    public static MixerRecipe findRecipe(final FluidStack fluid, final NonNullList<ItemStack> components) {
        if (fluid == null) {
            return null;
        }
        for (final MixerRecipe recipe : MixerRecipe.recipeList) {
            if (recipe.matches(fluid, components)) {
                return recipe;
            }
        }
        return null;
    }
    
    public FluidStack getFluidOutput(final FluidStack input, final NonNullList<ItemStack> components) {
        return this.fluidOutput;
    }
    
    public boolean matches(final FluidStack fluid, final NonNullList<ItemStack> components) {
        return this.compareToInputs(fluid, components, this.fluidInput, this.itemInputs);
    }
    
    protected boolean compareToInputs(final FluidStack fluid, final NonNullList<ItemStack> components, final FluidStack fluidInput, final IngredientStack[] itemInputs) {
        if (fluid != null && fluid.containsFluid(fluidInput)) {
            final ArrayList<ItemStack> queryList = new ArrayList<ItemStack>(components.size());
            for (final ItemStack s : components) {
                if (!s.func_190926_b()) {
                    queryList.add(s.func_77946_l());
                }
            }
            for (final IngredientStack add : itemInputs) {
                if (add != null) {
                    int addAmount = add.inputSize;
                    final Iterator<ItemStack> it = queryList.iterator();
                    while (it.hasNext()) {
                        final ItemStack query = it.next();
                        if (!query.func_190926_b()) {
                            if (add.matches(query)) {
                                if (query.func_190916_E() > addAmount) {
                                    query.func_190918_g(addAmount);
                                    addAmount = 0;
                                }
                                else {
                                    addAmount -= query.func_190916_E();
                                    query.func_190920_e(0);
                                }
                            }
                            if (query.func_190916_E() <= 0) {
                                it.remove();
                            }
                            if (addAmount <= 0) {
                                break;
                            }
                            continue;
                        }
                    }
                    if (addAmount > 0) {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    public int[] getUsedSlots(final FluidStack input, final NonNullList<ItemStack> components) {
        final Set<Integer> usedSlotSet = new HashSet<Integer>();
        for (int i = 0; i < this.itemInputs.length; ++i) {
            final IngredientStack ingr = this.itemInputs[i];
            for (int j = 0; j < components.size(); ++j) {
                if (!usedSlotSet.contains(j) && !((ItemStack)components.get(j)).func_190926_b() && ingr.matchesItemStack((ItemStack)components.get(j))) {
                    usedSlotSet.add(j);
                    break;
                }
            }
        }
        int it = 0;
        final int[] processSlots = new int[usedSlotSet.size()];
        for (final Integer slot : usedSlotSet) {
            processSlots[it++] = slot;
        }
        return processSlots;
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("fluidInput", (NBTBase)this.fluidInput.writeToNBT(new NBTTagCompound()));
        if (this.itemInputs.length > 0) {
            final NBTTagList list = new NBTTagList();
            for (final IngredientStack add : this.itemInputs) {
                list.func_74742_a((NBTBase)add.writeToNBT(new NBTTagCompound()));
            }
            nbt.func_74782_a("itemInputs", (NBTBase)list);
        }
        return nbt;
    }
    
    public static MixerRecipe loadFromNBT(final NBTTagCompound nbt) {
        final FluidStack fluidInput = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluidInput"));
        IngredientStack[] itemInputs = null;
        if (nbt.func_74764_b("itemInputs")) {
            final NBTTagList list = nbt.func_150295_c("itemInputs", 10);
            itemInputs = new IngredientStack[list.func_74745_c()];
            for (int i = 0; i < itemInputs.length; ++i) {
                itemInputs[i] = IngredientStack.readFromNBT(list.func_150305_b(i));
            }
        }
        for (final MixerRecipe recipe : MixerRecipe.recipeList) {
            if (recipe.fluidInput.equals((Object)fluidInput)) {
                if (itemInputs == null && recipe.itemInputs.length < 1) {
                    return recipe;
                }
                if (itemInputs == null || recipe.itemInputs.length != itemInputs.length) {
                    continue;
                }
                boolean b = true;
                for (int j = 0; j < itemInputs.length; ++j) {
                    if (!itemInputs[j].equals(recipe.itemInputs[j])) {
                        b = false;
                        break;
                    }
                }
                if (b) {
                    return recipe;
                }
                continue;
            }
        }
        return null;
    }
    
    @Override
    public boolean shouldCheckItemAvailability() {
        return false;
    }
    
    static {
        MixerRecipe.energyModifier = 1.0f;
        MixerRecipe.timeModifier = 1.0f;
        MixerRecipe.recipeList = new ArrayList<MixerRecipe>();
    }
}
