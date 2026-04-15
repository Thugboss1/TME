// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.api.crafting;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.util.NonNullList;
import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.MultiblockRecipe;

public class DistillationRecipe extends MultiblockRecipe
{
    public static float energyModifier;
    public static float timeModifier;
    public final float[] chances;
    public final FluidStack[] fluidOutput;
    public final ItemStack[] itemOutput;
    public final FluidStack input;
    public static ArrayList<DistillationRecipe> recipeList;
    int totalProcessTime;
    int totalProcessEnergy;
    
    public DistillationRecipe(final FluidStack[] fluidOutput, final ItemStack[] itemOutput, final FluidStack input, final int energy, final int time, final float[] chances) {
        this.fluidOutput = fluidOutput;
        this.itemOutput = itemOutput;
        this.input = input;
        this.totalProcessEnergy = (int)Math.floor(energy * DistillationRecipe.energyModifier);
        this.totalProcessTime = (int)Math.floor(time * DistillationRecipe.timeModifier);
        this.chances = chances;
        this.fluidInputList = Collections.singletonList(this.input);
        this.fluidOutputList = Arrays.asList(this.fluidOutput);
        this.outputList = NonNullList.func_193580_a((Object)ItemStack.field_190927_a, (Object[])itemOutput);
    }
    
    public static DistillationRecipe addRecipe(final FluidStack[] fluidOutputs, final ItemStack[] itemOutputs, final FluidStack input, final int energy, final int time, final float[] chances) {
        final DistillationRecipe r = new DistillationRecipe(fluidOutputs, itemOutputs, input, energy, time, chances);
        DistillationRecipe.recipeList.add(r);
        return r;
    }
    
    public static DistillationRecipe findRecipe(final FluidStack input) {
        for (final DistillationRecipe recipe : DistillationRecipe.recipeList) {
            if (input != null && recipe.input != null && input.containsFluid(recipe.input)) {
                return recipe;
            }
        }
        return null;
    }
    
    public int getMultipleProcessTicks() {
        return 0;
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public static DistillationRecipe loadFromNBT(final NBTTagCompound nbt) {
        final FluidStack input = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("input"));
        return findRecipe(input);
    }
    
    public int getTotalProcessTime() {
        return this.totalProcessTime;
    }
    
    public int getTotalProcessEnergy() {
        return this.totalProcessEnergy;
    }
    
    public NonNullList<ItemStack> getActualItemOutputs(final TileEntity tile) {
        final NonNullList<ItemStack> output = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        for (int i = 0; i < this.itemOutput.length; ++i) {
            if (tile.func_145831_w().field_73012_v.nextFloat() <= this.chances[i]) {
                output.add((Object)this.itemOutput[i]);
            }
        }
        return output;
    }
    
    static {
        DistillationRecipe.energyModifier = 1.0f;
        DistillationRecipe.timeModifier = 1.0f;
        DistillationRecipe.recipeList = new ArrayList<DistillationRecipe>();
    }
}
