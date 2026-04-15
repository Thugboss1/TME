// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.distillery;

import binnie.core.util.I18N;
import java.util.Map;
import net.minecraft.entity.player.EntityPlayer;
import binnie.core.machines.MachineUtil;
import binnie.extratrees.machines.distillery.recipes.DistilleryRecipeManager;
import binnie.core.machines.errors.CoreErrorCode;
import binnie.core.machines.errors.IErrorStateDefinition;
import binnie.extratrees.machines.ExtraTreesErrorCode;
import binnie.core.machines.errors.ErrorState;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import binnie.core.machines.IMachine;
import binnie.core.machines.Machine;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import binnie.core.machines.network.INetwork;
import binnie.core.machines.power.IProcess;
import binnie.core.machines.power.ComponentProcessSetCost;

public class DistilleryLogic extends ComponentProcessSetCost implements IProcess, INetwork.SendGuiNBT, INetwork.ReceiveGuiNBT
{
    public static final int INPUT_FLUID_AMOUNT = 1000;
    @Nullable
    private FluidStack currentFluid;
    private int level;
    
    public DistilleryLogic(final Machine machine) {
        super(machine, 16000, 800);
        this.currentFluid = null;
        this.level = 0;
    }
    
    @Override
    public float getEnergyPerTick() {
        return 2.0f;
    }
    
    @Override
    public int getProcessLength() {
        return 2000 + 800 * this.level;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        super.readFromNBT(nbt);
        this.level = nbt.func_74771_c("dlevel");
        final NBTTagCompound fluidNbt = nbt.func_74775_l("fluid");
        this.currentFluid = FluidStack.loadFluidStackFromNBT(fluidNbt);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbt2) {
        final NBTTagCompound nbt3 = super.writeToNBT(nbt2);
        nbt3.func_74774_a("dlevel", (byte)this.level);
        final NBTTagCompound fluidNbt = new NBTTagCompound();
        if (this.currentFluid != null) {
            this.currentFluid.writeToNBT(fluidNbt);
        }
        nbt3.func_74782_a("fluid", (NBTBase)fluidNbt);
        return nbt3;
    }
    
    @Nullable
    @Override
    public ErrorState canWork() {
        if (this.getUtil().isTankEmpty(0) && this.currentFluid == null) {
            return new ErrorState(ExtraTreesErrorCode.DISTILLERY_INSUFFICIENT_LIQUID, 0);
        }
        return super.canWork();
    }
    
    @Override
    public ErrorState canProgress() {
        if (this.currentFluid == null) {
            return new ErrorState(CoreErrorCode.TANK_EMPTY);
        }
        final MachineUtil util = this.getUtil();
        final FluidStack fluidInOutputTank = util.getFluid(1);
        if (fluidInOutputTank != null) {
            final FluidStack inputFluid = util.getFluid(0);
            final FluidStack recipeOutput = DistilleryRecipeManager.getOutput(inputFluid, this.level);
            if (recipeOutput != null) {
                if (!recipeOutput.isFluidEqual(fluidInOutputTank)) {
                    return new ErrorState(CoreErrorCode.TANK_DIFFRENT_FLUID, 1);
                }
                if (!util.spaceInTank(1, recipeOutput.amount)) {
                    return new ErrorState(CoreErrorCode.NO_SPACE_TANK, 1);
                }
            }
        }
        return super.canProgress();
    }
    
    @Override
    protected void onFinishTask() {
        final FluidStack output = DistilleryRecipeManager.getOutput(this.currentFluid, this.level);
        if (output != null) {
            this.getUtil().fillTank(1, output);
        }
        this.currentFluid = null;
    }
    
    @Override
    public void receiveGuiNBTOnServer(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
    }
    
    @Override
    public void receiveGuiNBTOnClient(final EntityPlayer player, final String name, final NBTTagCompound nbt) {
        if (name.equals("still-level")) {
            this.level = nbt.func_74771_c("i");
            this.setProgress(0.0f);
        }
        if (name.equals("still-recipe")) {
            if (nbt.func_74767_n("null")) {
                this.currentFluid = null;
            }
            else {
                this.currentFluid = FluidStack.loadFluidStackFromNBT(nbt);
            }
        }
    }
    
    @Override
    public void sendGuiNBTToClient(final Map<String, NBTTagCompound> data) {
        final NBTTagCompound nbt = new NBTTagCompound();
        if (this.currentFluid == null) {
            nbt.func_74757_a("null", true);
        }
        else {
            this.currentFluid.writeToNBT(nbt);
        }
        data.put("still-recipe", nbt);
        nbt.func_74774_a("i", (byte)this.level);
        data.put("still-level", nbt);
    }
    
    @Override
    public void onUpdate() {
        super.onUpdate();
        if (this.canWork() == null && this.currentFluid == null && this.getUtil().getTank(0).getFluidAmount() >= 1000) {
            this.currentFluid = this.getUtil().drainTank(0, 1000);
        }
    }
    
    @Override
    public String getTooltip() {
        if (this.currentFluid == null) {
            return I18N.localise("extratrees.machine.distillery.tooltips.empty");
        }
        final FluidStack output = DistilleryRecipeManager.getOutput(this.currentFluid, this.level);
        if (output == null) {
            return I18N.localise("extratrees.machine.distillery.tooltips.empty");
        }
        return I18N.localise("extratrees.machine.distillery.tooltips.creating", output.getLocalizedName());
    }
    
    @Nullable
    public FluidStack getCurrentFluid() {
        return this.currentFluid;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public void setLevel(final int level) {
        this.level = level;
    }
}
