// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.crafting;

import java.util.Iterator;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.Collection;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraftforge.oredict.OreDictionary;
import java.util.ArrayList;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import java.util.List;

public abstract class MultiblockRecipe implements IMultiblockRecipe, IJEIRecipe
{
    protected List<IngredientStack> inputList;
    protected NonNullList<ItemStack> outputList;
    protected List<FluidStack> fluidInputList;
    protected List<FluidStack> fluidOutputList;
    int totalProcessTime;
    int totalProcessEnergy;
    public List<ItemStack>[] jeiItemInputList;
    protected List<ItemStack> jeiTotalItemInputList;
    public List<ItemStack>[] jeiItemOutputList;
    protected List<ItemStack> jeiTotalItemOutputList;
    protected List<FluidStack> jeiFluidInputList;
    protected List<FluidStack> jeiFluidOutputList;
    
    @Override
    public List<IngredientStack> getItemInputs() {
        return this.inputList;
    }
    
    @Override
    public NonNullList<ItemStack> getItemOutputs() {
        return this.outputList;
    }
    
    @Override
    public List<FluidStack> getFluidInputs() {
        return this.fluidInputList;
    }
    
    @Override
    public List<FluidStack> getFluidOutputs() {
        return this.fluidOutputList;
    }
    
    @Override
    public int getTotalProcessTime() {
        return this.totalProcessTime;
    }
    
    @Override
    public int getTotalProcessEnergy() {
        return this.totalProcessEnergy;
    }
    
    public void setupJEI() {
        if (this.inputList != null) {
            this.jeiItemInputList = new ArrayList[this.inputList.size()];
            this.jeiTotalItemInputList = new ArrayList<ItemStack>();
            for (int i = 0; i < this.inputList.size(); ++i) {
                final IngredientStack ingr = this.inputList.get(i);
                final ArrayList list = new ArrayList();
                if (ingr.oreName != null) {
                    for (final ItemStack stack : OreDictionary.getOres(ingr.oreName)) {
                        list.add(ApiUtils.copyStackWithAmount(stack, ingr.inputSize));
                    }
                }
                else if (ingr.stackList != null) {
                    for (final ItemStack stack : ingr.stackList) {
                        list.add(ApiUtils.copyStackWithAmount(stack, ingr.inputSize));
                    }
                }
                else {
                    list.add(ApiUtils.copyStackWithAmount(ingr.stack, ingr.inputSize));
                }
                this.jeiItemInputList[i] = list;
                this.jeiTotalItemInputList.addAll(list);
            }
        }
        else {
            this.jeiTotalItemInputList = Collections.emptyList();
        }
        if (this.outputList != null) {
            this.jeiItemOutputList = new ArrayList[this.outputList.size()];
            this.jeiTotalItemOutputList = new ArrayList<ItemStack>();
            for (int i = 0; i < this.outputList.size(); ++i) {
                final ItemStack s = (ItemStack)this.outputList.get(i);
                final ArrayList<ItemStack> list2 = Lists.newArrayList((Object[])new ItemStack[] { s.func_190926_b() ? ItemStack.field_190927_a : s.func_77946_l() });
                this.jeiItemOutputList[i] = list2;
                this.jeiTotalItemOutputList.addAll(list2);
            }
        }
        else {
            this.jeiTotalItemOutputList = Collections.emptyList();
        }
        if (this.fluidInputList != null) {
            this.jeiFluidInputList = new ArrayList<FluidStack>();
            for (int i = 0; i < this.fluidInputList.size(); ++i) {
                final FluidStack fs = this.fluidInputList.get(i);
                if (fs != null) {
                    this.jeiFluidInputList.add(fs.copy());
                }
            }
        }
        else {
            this.jeiFluidInputList = Collections.emptyList();
        }
        if (this.fluidOutputList != null) {
            this.jeiFluidOutputList = new ArrayList<FluidStack>();
            for (int i = 0; i < this.fluidOutputList.size(); ++i) {
                final FluidStack fs = this.fluidOutputList.get(i);
                if (fs != null) {
                    this.jeiFluidOutputList.add(fs.copy());
                }
            }
        }
        else {
            this.jeiFluidOutputList = Collections.emptyList();
        }
    }
    
    @Override
    public List<ItemStack> getJEITotalItemInputs() {
        return this.jeiTotalItemInputList;
    }
    
    @Override
    public List<ItemStack> getJEITotalItemOutputs() {
        return this.jeiTotalItemOutputList;
    }
    
    @Override
    public List<FluidStack> getJEITotalFluidInputs() {
        return this.jeiFluidInputList;
    }
    
    @Override
    public List<FluidStack> getJEITotalFluidOutputs() {
        return this.jeiFluidOutputList;
    }
}
