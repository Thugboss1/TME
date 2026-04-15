// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import java.util.HashMap;
import java.util.Map;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.ListUtils;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

public class FermenterRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final IngredientStack input;
    public final FluidStack fluidOutput;
    @Nonnull
    public final ItemStack itemOutput;
    public static ArrayList<FermenterRecipe> recipeList;
    
    public FermenterRecipe(final FluidStack fluidOutput, @Nonnull final ItemStack itemOutput, final Object input, final int energy) {
        this.fluidOutput = fluidOutput;
        this.itemOutput = itemOutput;
        this.input = ApiUtils.createIngredientStack(input);
        this.totalProcessEnergy = (int)Math.floor(energy * FermenterRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(80.0f * FermenterRecipe.timeModifier);
        this.inputList = Lists.newArrayList((Object[])new IngredientStack[] { this.input });
        this.fluidOutputList = Lists.newArrayList((Object[])new FluidStack[] { this.fluidOutput });
        this.outputList = ListUtils.fromItem(this.itemOutput);
    }
    
    public FermenterRecipe setInputSize(final int size) {
        this.input.inputSize = size;
        return this;
    }
    
    public static FermenterRecipe addRecipe(final FluidStack fluidOutput, @Nonnull final ItemStack itemOutput, final Object input, final int energy) {
        final FermenterRecipe r = new FermenterRecipe(fluidOutput, itemOutput, input, energy);
        FermenterRecipe.recipeList.add(r);
        return r;
    }
    
    public static FermenterRecipe findRecipe(final ItemStack input) {
        if (input.func_190926_b()) {
            return null;
        }
        for (final FermenterRecipe recipe : FermenterRecipe.recipeList) {
            if (recipe.input.matches(input)) {
                return recipe;
            }
        }
        return null;
    }
    
    @Override
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public static FermenterRecipe loadFromNBT(final NBTTagCompound nbt) {
        final IngredientStack input = IngredientStack.readFromNBT(nbt.func_74775_l("input"));
        for (final FermenterRecipe recipe : FermenterRecipe.recipeList) {
            if (recipe.input.equals(input)) {
                return recipe;
            }
        }
        return null;
    }
    
    public static Map<String, Integer> getFluidValuesSorted(final Fluid f, final boolean inverse) {
        final HashMap<String, Integer> map = new HashMap<String, Integer>();
        for (final FermenterRecipe recipe : FermenterRecipe.recipeList) {
            if (recipe.fluidOutput != null && recipe.fluidOutput.getFluid() == f) {
                final ItemStack is = recipe.input.getExampleStack();
                map.put(is.func_82833_r(), recipe.fluidOutput.amount);
            }
        }
        return ApiUtils.sortMap(map, inverse);
    }
    
    static {
        FermenterRecipe.energyModifier = 1.0f;
        FermenterRecipe.timeModifier = 1.0f;
        FermenterRecipe.recipeList = new ArrayList<FermenterRecipe>();
    }
}
