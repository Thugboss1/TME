// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.brewery;

import binnie.core.util.I18N;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Map;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.machines.ExtraTreesErrorCode;
import binnie.extratrees.machines.brewery.recipes.BreweryRecipeManager;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.machines.errors.ErrorState;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import javax.annotation.Nullable;
import binnie.extratrees.machines.brewery.recipes.BreweryCrafting;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class BreweryLogic extends ComponentProcessSetCost implements IProcess, INetwork.GuiNBT
{
    @Nullable
    private BreweryCrafting currentCrafting;
    
    public BreweryLogic(final Machine machine) {
        super(machine, 16000, 800);
        this.currentCrafting = null;
    }
    
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isTankEmpty(0) && this.currentCrafting == null) {
            return new ErrorState(CoreErrorCode.TANK_EMPTY, 0);
        }
        if (BreweryRecipeManager.getOutput(this.getInputCrafting()) == null && this.currentCrafting == null) {
            return new ErrorState(ExtraTreesErrorCode.BREWERY_NO_RECIPE);
        }
        if (!this.getUtil().hasIngredients(new int[] { 0, 1, 2, 3, 4 }, BreweryMachine.SLOTS_INVENTORY) && this.currentCrafting == null) {
            return new ErrorState(ExtraTreesErrorCode.BREWERY_INSUFFICIENT_INGREDIENTS);
        }
        return super.canWork();
    }
    
    private BreweryCrafting getInputCrafting() {
        final FluidStack inputFluid = this.getUtil().getFluid(0);
        final ItemStack inputIngredient = this.getUtil().getStack(3);
        final ItemStack[] inputGrains = this.getUtil().getStacks(BreweryMachine.SLOT_RECIPE_GRAINS);
        final ItemStack inputYeast = this.getUtil().getStack(4);
        return new BreweryCrafting(inputFluid, inputIngredient, inputGrains, inputYeast);
    }
    
    @Override
    public ErrorState canProgress() {
        if (this.currentCrafting == null) {
            return new ErrorState(CoreErrorCode.TANK_EMPTY);
        }
        if (!this.getUtil().spaceInTank(1, 1000)) {
            return new ErrorState(CoreErrorCode.NO_SPACE_TANK, 1);
        }
        final FluidStack outputFluid = this.getUtil().getFluid(1);
        if (outputFluid != null) {
            final FluidStack craftingOutputFluid = BreweryRecipeManager.getOutput(this.currentCrafting);
            if (!outputFluid.isFluidEqual(craftingOutputFluid)) {
                return new ErrorState(CoreErrorCode.TANK_DIFFRENT_FLUID, 1);
            }
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        Preconditions.checkState(this.currentCrafting != null);
        final FluidStack output = BreweryRecipeManager.getOutput(this.currentCrafting);
        if (output != null) {
            this.getUtil().fillTank(1, output);
            this.currentCrafting = null;
        }
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.canWork() == null && this.currentCrafting == null && this.getUtil().getTank(0).getFluidAmount() >= 1000) {
            final FluidStack stack = this.getUtil().drainTank(0, 1000);
            (this.currentCrafting = this.getInputCrafting()).setInputFluid(stack);
            this.getUtil().drainTank(0, stack.amount);
            this.getUtil().removeIngredients(new int[] { 0, 1, 2, 3, 4 }, BreweryMachine.SLOTS_INVENTORY);
        }
    }
    
    @Override
    public void sendGuiNBTToClient(final Map<String, NBTTagCompound> data) {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (this.currentCrafting == null) {
            nbt.func_74757_a("null", true);
        }
        else {
            this.currentCrafting.writeToNBT(nbt);
        }
        data.put("brewery-recipe", nbt);
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
    }
    
    @Override
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("brewery-recipe")) {
            if (nbt.func_74767_n("null")) {
                this.currentCrafting = null;
            }
            else {
                this.currentCrafting = BreweryCrafting.create(nbt);
            }
        }
    }
    
    @Override
    public String getTooltip() {
        if (this.currentCrafting == null) {
            return I18N.localise("extratrees.machine.brewery.tooltips.empty");
        }
        final FluidStack output = BreweryRecipeManager.getOutput(this.currentCrafting);
        if (output == null) {
            return I18N.localise("extratrees.machine.brewery.tooltips.empty");
        }
        return I18N.localise("extratrees.machine.brewery.tooltips.creating", output.getFluid().getLocalizedName(output));
    }
    
    @Nullable
    public BreweryCrafting getCurrentCrafting() {
        return this.currentCrafting;
    }
}
