// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery.recipes;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.IBreweryCrafting;
import forestry.api.core.INbtWritable;

public class BreweryCrafting implements INbtWritable, IBreweryCrafting
{
    @Nullable
    private FluidStack inputFluid;
    @Nullable
    private final ItemStack[] inputGrains;
    private final ItemStack ingredient;
    private final ItemStack yeast;
    
    public BreweryCrafting(@Nullable final FluidStack inputFluid, final ItemStack ingredient, @Nullable final ItemStack[] inputGrains, final ItemStack yeast) {
        this.inputFluid = inputFluid;
        this.inputGrains = ((inputGrains == null) ? new ItemStack[3] : inputGrains);
        this.ingredient = ingredient;
        this.yeast = yeast;
    }
    
    public static BreweryCrafting create(final NBTTagCompound nbt) {
        final FluidStack inputFluid = FluidStack.loadFluidStackFromNBT(nbt.func_74775_l("fluid"));
        final ItemStack ingredient = new ItemStack(nbt.func_74775_l("ingr"));
        final ItemStack[] inputGrains = { new ItemStack(nbt.func_74775_l("in1")), new ItemStack(nbt.func_74775_l("in2")), new ItemStack(nbt.func_74775_l("in3")) };
        final ItemStack yeast = new ItemStack(nbt.func_74775_l("yeast"));
        return new BreweryCrafting(inputFluid, ingredient, inputGrains, yeast);
    }
    
    public boolean hasInputGrainsEmpty() {
        return this.inputGrains == null || (this.isEmptyStack(this.inputGrains[0]) && this.isEmptyStack(this.inputGrains[1]) && this.isEmptyStack(this.inputGrains[2]));
    }
    
    private boolean isEmptyStack(final ItemStack stack) {
        return stack == null || stack.func_190926_b();
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt) {
        if (this.inputFluid != null) {
            final NBTTagCompound fluidTag = new NBTTagCompound();
            this.inputFluid.writeToNBT(fluidTag);
            nbt.func_74782_a("fluid", (NBTBase)fluidTag);
        }
        nbt.func_74782_a("ingr", (NBTBase)this.getNBT(this.ingredient));
        nbt.func_74782_a("in1", (NBTBase)this.getNBT(this.inputGrains[0]));
        nbt.func_74782_a("in2", (NBTBase)this.getNBT(this.inputGrains[1]));
        nbt.func_74782_a("in3", (NBTBase)this.getNBT(this.inputGrains[2]));
        nbt.func_74782_a("yeast", (NBTBase)this.getNBT(this.yeast));
        return nbt;
    }
    
    private NBTTagCompound getNBT(final ItemStack ingr) {
        if (ingr.func_190926_b()) {
            return new NBTTagCompound();
        }
        final NBTTagCompound nbt = new NBTTagCompound();
        ingr.func_77955_b(nbt);
        return nbt;
    }
    
    @Nullable
    public FluidStack getInputFluid() {
        return this.inputFluid;
    }
    
    @Nullable
    public ItemStack[] getInputGrains() {
        return this.inputGrains;
    }
    
    public ItemStack getIngredient() {
        return this.ingredient;
    }
    
    public ItemStack getYeast() {
        return this.yeast;
    }
    
    public void setInputFluid(@Nullable final FluidStack inputFluid) {
        this.inputFluid = inputFluid;
    }
}
