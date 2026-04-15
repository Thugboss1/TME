// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.incubator;

import binnie.core.machines.transfer.TransferResult;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import binnie.core.machines.transfer.TransferRequest;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import binnie.genetics.machine.GeneticsErrorCode;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.machines.errors.ErrorState;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import binnie.core.machines.IMachine;
import binnie.genetics.config.ConfigurationMain;
import binnie.core.machines.Machine;
import java.util.Random;
import javax.annotation.Nullable;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessIndefinate;

public class IncubatorLogic extends ComponentProcessIndefinate implements IProcess
{
    @Nullable
    private IIncubatorRecipe recipe;
    private final Random rand;
    private boolean roomForOutput;
    
    public IncubatorLogic(final Machine machine) {
        super(machine, (float)ConfigurationMain.incubatorEnergy);
        this.recipe = null;
        this.rand = new Random();
        this.roomForOutput = true;
    }
    
    private static boolean isStackValid(final ItemStack stack, final IIncubatorRecipe recipe) {
        return OreDictionary.itemMatches(recipe.getInputStack(), stack, false);
    }
    
    @Override
    public ErrorState canWork() {
        if (this.recipe == null) {
            return new ErrorState(CoreErrorCode.NO_RECIPE);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (this.recipe != null) {
            if (!this.recipe.isInputLiquidSufficient(this.getUtil().getFluid(0))) {
                return new ErrorState(GeneticsErrorCode.INCUBATOR_INSUFFICIENT_LIQUID, 0);
            }
            if (!this.roomForOutput) {
                return new ErrorState(CoreErrorCode.NO_SPACE_TANK, 1);
            }
        }
        return super.canProgress();
    }
    
    @Override
    protected void onTickTask() {
        if (this.recipe != null && this.rand.nextInt(20) == 0 && this.rand.nextFloat() < this.recipe.getChance()) {
            this.recipe.doTask(this.getUtil());
        }
    }
    
    public boolean inProgress() {
        return this.recipe != null;
    }
    
    @Nullable
    private IIncubatorRecipe getRecipe(final ItemStack stack, final FluidStack liquid) {
        for (final IIncubatorRecipe recipe : Incubator.getRecipes()) {
            final boolean rightLiquid = recipe.isInputLiquid(liquid);
            final boolean rightItem = isStackValid(stack, recipe);
            if (rightLiquid && rightItem) {
                return recipe;
            }
        }
        return null;
    }
    
    @Override
    public void onInventoryUpdate() {
        super.onInventoryUpdate();
        if (!this.getUtil().isServer()) {
            return;
        }
        final FluidStack liquid = this.getUtil().getFluid(0);
        final ItemStack incubator = this.getUtil().getStack(3);
        this.checkAvailability(liquid, incubator);
        this.addSameFromInputToIncubator(incubator);
        if (this.recipe == null && liquid != null) {
            if (!incubator.func_190926_b()) {
                final IIncubatorRecipe recipe = this.getRecipe(incubator, liquid);
                if (recipe != null) {
                    this.recipe = recipe;
                    return;
                }
            }
            IIncubatorRecipe potential = null;
            int potentialSlot = 0;
            for (final int slot : Incubator.SLOT_QUEUE) {
                final ItemStack stack = this.getUtil().getStack(slot);
                if (!stack.func_190926_b()) {
                    for (final IIncubatorRecipe recipe2 : Incubator.getRecipes()) {
                        final boolean rightLiquid = recipe2.isInputLiquid(liquid);
                        final boolean rightItem = isStackValid(stack, recipe2);
                        if (rightLiquid && rightItem) {
                            potential = recipe2;
                            potentialSlot = slot;
                            break;
                        }
                    }
                    if (potential != null) {
                        break;
                    }
                }
            }
            if (potential != null && this.tryEmptyIncubator(incubator)) {
                this.recipe = potential;
                final ItemStack stack2 = this.getUtil().getStack(potentialSlot);
                this.getUtil().setStack(potentialSlot, ItemStack.field_190927_a);
                this.getUtil().setStack(3, stack2);
            }
        }
        if (this.recipe != null) {
            this.roomForOutput = this.recipe.roomForOutput(this.getUtil());
        }
    }
    
    private void addSameFromInputToIncubator(final ItemStack incubator) {
        if (incubator.func_190926_b() || incubator.func_190916_E() == incubator.func_77976_d()) {
            return;
        }
        for (final int slot : Incubator.SLOT_QUEUE) {
            final ItemStack stack = this.getUtil().getStack(slot);
            if (!stack.func_190926_b()) {
                final NonNullList<ItemStack> result = TransferRequest.mergeStacks(stack, incubator);
                this.getUtil().setStack(slot, (ItemStack)result.get(0));
                this.getUtil().setStack(3, (ItemStack)result.get(1));
                if (incubator.func_190916_E() == incubator.func_77976_d()) {
                    break;
                }
            }
        }
    }
    
    private void checkAvailability(@Nullable final FluidStack liquid, final ItemStack incubator) {
        if (this.recipe != null && (incubator.func_190926_b() || liquid == null || !this.recipe.isInputLiquid(liquid) || !isStackValid(incubator, this.recipe))) {
            this.recipe = null;
        }
    }
    
    private boolean tryEmptyIncubator(final ItemStack incubator) {
        if (incubator.func_190926_b()) {
            return true;
        }
        final TransferRequest transferRequest = new TransferRequest(incubator, this.getInventory()).setTargetSlots(Incubator.SLOT_OUTPUT).ignoreValidation();
        final TransferResult transferResult = transferRequest.transfer(null, true);
        if (transferResult.isSuccess()) {
            final NonNullList<ItemStack> results = transferResult.getRemaining();
            if (results.size() == 1) {
                final ItemStack leftover = (ItemStack)results.get(0);
                this.getUtil().setStack(3, leftover);
                return leftover.func_190926_b();
            }
        }
        return false;
    }
}
