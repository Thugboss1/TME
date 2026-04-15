// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.List;
import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;

public class RefineryRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final FluidStack output;
    public final FluidStack input0;
    public final FluidStack input1;
    public static ArrayList<RefineryRecipe> recipeList;
    
    public RefineryRecipe(final FluidStack output, final FluidStack input0, final FluidStack input1, final int energy) {
        this.output = output;
        this.input0 = input0;
        this.input1 = input1;
        this.totalProcessEnergy = (int)Math.floor(energy * RefineryRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(1.0f * RefineryRecipe.timeModifier);
        this.fluidInputList = Lists.newArrayList((Object[])new FluidStack[] { this.input0, this.input1 });
        this.fluidOutputList = Lists.newArrayList((Object[])new FluidStack[] { this.output });
    }
    
    public static RefineryRecipe addRecipe(final FluidStack output, final FluidStack input0, final FluidStack input1, final int energy) {
        final RefineryRecipe r = new RefineryRecipe(output, input0, input1, energy);
        RefineryRecipe.recipeList.add(r);
        return r;
    }
    
    public static RefineryRecipe findRecipe(final FluidStack input0, final FluidStack input1) {
        for (final RefineryRecipe recipe : RefineryRecipe.recipeList) {
            if (input0 != null) {
                if (recipe.input0 != null && input0.containsFluid(recipe.input0) && ((recipe.input1 == null && input1 == null) || (recipe.input1 != null && input1 != null && input1.containsFluid(recipe.input1)))) {
                    return recipe;
                }
                if (recipe.input1 != null && input0.containsFluid(recipe.input1) && ((recipe.input0 == null && input1 == null) || (recipe.input0 != null && input1 != null && input1.containsFluid(recipe.input0)))) {
                    return recipe;
                }
                continue;
            }
            else {
                if (input1 == null) {
                    continue;
                }
                if (recipe.input0 != null && input1.containsFluid(recipe.input0) && recipe.input1 == null) {
                    return recipe;
                }
                if (recipe.input1 != null && input1.containsFluid(recipe.input1) && recipe.input0 == null) {
                    return recipe;
                }
                continue;
            }
        }
        return null;
    }
    
    public static List<RefineryRecipe> findIncompleteRefineryRecipe(final FluidStack input0, final FluidStack input1) {
        if (input0 == null && input1 == null) {
            return null;
        }
        final List<RefineryRecipe> list = Lists.newArrayList();
        for (final RefineryRecipe recipe : RefineryRecipe.recipeList) {
            if (input0 != null && input1 == null) {
                if (input0.isFluidEqual(recipe.input0) || input0.isFluidEqual(recipe.input1)) {
                    list.add(recipe);
                    break;
                }
                continue;
            }
            else if (input0 == null && input1 != null) {
                if (input1.isFluidEqual(recipe.input0) || input1.isFluidEqual(recipe.input1)) {
                    list.add(recipe);
                    break;
                }
                continue;
            }
            else {
                if ((input0.isFluidEqual(recipe.input0) && input1.isFluidEqual(recipe.input1)) || (input0.isFluidEqual(recipe.input1) && input1.isFluidEqual(recipe.input0))) {
                    list.add(recipe);
                    break;
                }
                continue;
            }
        }
        return list;
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("input0", (NBTBase)this.input0.writeToNBT(new NBTTagCompound()));
        nbt.func_74782_a("input1", (NBTBase)this.input1.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public static RefineryRecipe loadFromNBT(final NBTTagCompound nbt) {
        final FluidStack input0 = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("input0"));
        final FluidStack input2 = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("input1"));
        return findRecipe(input0, input2);
    }
    
    static {
        RefineryRecipe.energyModifier = 1.0f;
        RefineryRecipe.timeModifier = 1.0f;
        RefineryRecipe.recipeList = new ArrayList<RefineryRecipe>();
    }
}
