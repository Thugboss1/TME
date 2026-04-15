// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.inputs;

import mekanism.common.util.StackUtils;
import mekanism.api.gas.GasTank;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.util.NonNullList;
import net.minecraft.nbt.NBTTagCompound;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;

public class PressurizedInput extends MachineInput<PressurizedInput> implements IWildInput<PressurizedInput>
{
    private ItemStack theSolid;
    private FluidStack theFluid;
    private GasStack theGas;
    
    public PressurizedInput(final ItemStack solid, final FluidStack fluid, final GasStack gas) {
        this.theSolid = ItemStack.field_190927_a;
        this.theSolid = solid;
        this.theFluid = fluid;
        this.theGas = gas;
    }
    
    public PressurizedInput() {
        this.theSolid = ItemStack.field_190927_a;
    }
    
    @Override
    public void load(final NBTTagCompound nbtTags) {
        this.theSolid = new ItemStack(nbtTags.func_74775_l("itemInput"));
        this.theFluid = FluidStack.loadFluidStackFromNBT(nbtTags.func_74775_l("fluidInput"));
        this.theGas = GasStack.readFromNBT(nbtTags.func_74775_l("gasInput"));
    }
    
    @Override
    public boolean isValid() {
        return !this.theSolid.func_190926_b() && this.theFluid != null && this.theGas != null;
    }
    
    public boolean use(final NonNullList<ItemStack> inventory, final int index, final FluidTank fluidTank, final GasTank gasTank, final boolean deplete) {
        if (this.meets(new PressurizedInput((ItemStack)inventory.get(index), fluidTank.getFluid(), gasTank.getGas()))) {
            if (deplete) {
                inventory.set(index, (Object)StackUtils.subtract((ItemStack)inventory.get(index), this.theSolid));
                fluidTank.drain(this.theFluid.amount, true);
                gasTank.draw(this.theGas.amount, true);
            }
            return true;
        }
        return false;
    }
    
    public boolean containsType(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_190916_E() != 0 && MachineInput.inputItemMatches(stack, this.theSolid);
    }
    
    public boolean containsType(final FluidStack stack) {
        return stack != null && stack.amount != 0 && stack.isFluidEqual(this.theFluid);
    }
    
    public boolean containsType(final GasStack stack) {
        return stack != null && stack.amount != 0 && stack.isGasEqual(this.theGas);
    }
    
    public boolean meets(final PressurizedInput input) {
        return input != null && input.isValid() && StackUtils.equalsWildcard(input.theSolid, this.theSolid) && input.theFluid.isFluidEqual(this.theFluid) && input.theGas.isGasEqual(this.theGas) && input.theSolid.func_190916_E() >= this.theSolid.func_190916_E() && input.theFluid.amount >= this.theFluid.amount && input.theGas.amount >= this.theGas.amount;
    }
    
    @Override
    public PressurizedInput copy() {
        return new PressurizedInput(this.theSolid.func_77946_l(), this.theFluid.copy(), this.theGas.copy());
    }
    
    public ItemStack getSolid() {
        return this.theSolid;
    }
    
    public FluidStack getFluid() {
        return this.theFluid;
    }
    
    public GasStack getGas() {
        return this.theGas;
    }
    
    @Override
    public int hashIngredients() {
        return StackUtils.hashItemStack(this.theSolid) << 16 | ((this.theFluid.getFluid() != null) ? this.theFluid.getFluid().hashCode() : 0) << 8 | this.theGas.hashCode();
    }
    
    @Override
    public boolean testEquality(final PressurizedInput other) {
        return other.containsType(this.theSolid) && other.containsType(this.theFluid) && other.containsType(this.theGas);
    }
    
    @Override
    public boolean isInstance(final Object other) {
        return other instanceof PressurizedInput;
    }
    
    @Override
    public PressurizedInput wildCopy() {
        return new PressurizedInput(new ItemStack(this.theSolid.func_77973_b(), this.theSolid.func_190916_E(), 32767), this.theFluid, this.theGas);
    }
}
