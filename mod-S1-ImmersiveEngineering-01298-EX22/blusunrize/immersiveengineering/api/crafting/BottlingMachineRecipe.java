// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.oredict.OreDictionary;
import java.util.List;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.util.ListUtils;
import com.google.common.collect.Lists;
import blusunrize.immersiveengineering.api.ApiUtils;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

public class BottlingMachineRecipe extends MultiblockRecipe
{
    public final IngredientStack input;
    public final FluidStack fluidInput;
    public final ItemStack output;
    public static ArrayList<BottlingMachineRecipe> recipeList;
    
    public BottlingMachineRecipe(final ItemStack output, final Object input, final FluidStack fluidInput) {
        this.output = output;
        this.input = ApiUtils.createIngredientStack(input);
        this.fluidInput = fluidInput;
        this.inputList = Lists.newArrayList((Object[])new IngredientStack[] { this.input });
        this.fluidInputList = Lists.newArrayList((Object[])new FluidStack[] { this.fluidInput });
        this.outputList = ListUtils.fromItem(this.output);
    }
    
    public static void addRecipe(final ItemStack output, final Object input, final FluidStack fluidInput) {
        final BottlingMachineRecipe recipe = new BottlingMachineRecipe(output, input, fluidInput);
        if (recipe.input != null) {
            BottlingMachineRecipe.recipeList.add(recipe);
        }
    }
    
    public static BottlingMachineRecipe findRecipe(final ItemStack input, final FluidStack fluid) {
        if (!input.func_190926_b() && fluid != null) {
            for (final BottlingMachineRecipe recipe : BottlingMachineRecipe.recipeList) {
                if (ApiUtils.stackMatchesObject(input, recipe.input) && fluid.containsFluid(recipe.fluidInput)) {
                    return recipe;
                }
            }
        }
        return null;
    }
    
    public static List<BottlingMachineRecipe> removeRecipes(final ItemStack stack) {
        final List<BottlingMachineRecipe> list = new ArrayList<BottlingMachineRecipe>();
        final Iterator<BottlingMachineRecipe> it = BottlingMachineRecipe.recipeList.iterator();
        while (it.hasNext()) {
            final BottlingMachineRecipe ir = it.next();
            if (OreDictionary.itemMatches(ir.output, stack, true)) {
                list.add(ir);
                it.remove();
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
        nbt.func_74782_a("input", (NBTBase)this.input.writeToNBT(new NBTTagCompound()));
        return nbt;
    }
    
    public static BottlingMachineRecipe loadFromNBT(final NBTTagCompound nbt) {
        final IngredientStack input = IngredientStack.readFromNBT(nbt.func_74775_l("input"));
        for (final BottlingMachineRecipe recipe : BottlingMachineRecipe.recipeList) {
            if (recipe.input.equals(input)) {
                return recipe;
            }
        }
        return null;
    }
    
    static {
        BottlingMachineRecipe.recipeList = new ArrayList<BottlingMachineRecipe>();
    }
}
