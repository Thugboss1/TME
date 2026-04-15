// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import binnie.core.machines.transfer.TransferResult;
import net.minecraft.init.Items;
import java.util.Random;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.machines.transfer.TransferRequest;
import binnie.core.machines.MachineUtil;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class IncubatorRecipe implements IIncubatorRecipe
{
    private final FluidStack input;
    @Nullable
    private final FluidStack output;
    private final ItemStack itemStack;
    private final float lossChance;
    private final float tickChance;
    private ItemStack outputStack;
    
    public IncubatorRecipe(final ItemStack itemStack, final FluidStack input, @Nullable final FluidStack output, final float lossChance) {
        this(itemStack, input, output, lossChance, 1.0f);
    }
    
    public IncubatorRecipe(final ItemStack itemStack, final FluidStack input, @Nullable final FluidStack output, final float lossChance, final float chance) {
        this.itemStack = itemStack;
        this.outputStack = ItemStack.field_190927_a;
        this.input = input;
        this.output = output;
        this.lossChance = lossChance;
        this.tickChance = chance;
    }
    
    @Override
    public float getChance() {
        return this.tickChance;
    }
    
    @Override
    public float getLossChance() {
        return this.lossChance;
    }
    
    @Override
    public boolean isInputLiquid(@Nullable final FluidStack fluid) {
        return fluid != null && this.input.isFluidEqual(fluid);
    }
    
    @Override
    public boolean isInputLiquidSufficient(@Nullable final FluidStack fluid) {
        return fluid != null && fluid.amount >= this.input.amount;
    }
    
    @Override
    public FluidStack getInput() {
        return this.input;
    }
    
    @Nullable
    @Override
    public FluidStack getOutput() {
        return this.output;
    }
    
    @Override
    public ItemStack getInputStack() {
        return this.itemStack;
    }
    
    @Override
    public ItemStack getExpectedOutput() {
        return this.outputStack;
    }
    
    @Override
    public void doTask(final MachineUtil machine) {
        machine.drainTank(0, this.input.amount);
        if (this.output != null) {
            machine.fillTank(1, this.output);
        }
        this.outputStack = this.getOutputStack(machine);
        if (!this.outputStack.func_190926_b()) {
            final ItemStack output = this.outputStack.func_77946_l();
            final TransferRequest product = new TransferRequest(output, machine.getInventory()).setTargetSlots(Incubator.SLOT_OUTPUT).ignoreValidation();
            product.transfer(null, true);
        }
        final Random rand = machine.getRandom();
        if (rand.nextFloat() < this.lossChance) {
            machine.decreaseStack(3, 1);
        }
    }
    
    public IncubatorRecipe setOutputStack(final ItemStack stack) {
        this.outputStack = stack;
        return this;
    }
    
    protected ItemStack getOutputStack(final MachineUtil util) {
        return this.getExpectedOutput();
    }
    
    @Override
    public boolean roomForOutput(final MachineUtil machine) {
        if (this.output != null && !machine.isTankEmpty(1)) {
            if (!this.output.isFluidEqual(machine.getFluid(1))) {
                return false;
            }
            if (!machine.spaceInTank(1, this.output.amount)) {
                return false;
            }
        }
        final ItemStack outputStack = this.getOutputStack(machine);
        if (!outputStack.func_190926_b()) {
            final ItemStack output = outputStack.func_77946_l();
            final TransferRequest product = new TransferRequest(output, machine.getInventory()).setTargetSlots(Incubator.SLOT_OUTPUT).ignoreValidation();
            final TransferResult transferResult = product.transfer(null, false);
            return transferResult.isSuccess() && (transferResult.getRemaining().isEmpty() || ((ItemStack)transferResult.getRemaining().get(0)).func_77973_b() == Items.field_190931_a);
        }
        return true;
    }
}
