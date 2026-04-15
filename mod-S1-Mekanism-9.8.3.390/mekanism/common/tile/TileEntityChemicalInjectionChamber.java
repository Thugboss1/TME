// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.api.gas.Gas;
import mekanism.api.gas.GasStack;
import net.minecraft.util.EnumFacing;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import java.util.Map;
import mekanism.common.SideData;
import mekanism.common.util.InventoryUtils;
import mekanism.api.EnumColor;
import mekanism.api.transmitters.TransmissionType;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.InjectionRecipe;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;

public class TileEntityChemicalInjectionChamber extends TileEntityAdvancedElectricMachine<InjectionRecipe>
{
    public TileEntityChemicalInjectionChamber() {
        super("injection", BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER, 200, 1);
        this.configComponent.addSupported(TransmissionType.GAS);
        this.configComponent.addOutput(TransmissionType.GAS, new SideData("None", EnumColor.GREY, InventoryUtils.EMPTY));
        this.configComponent.addOutput(TransmissionType.GAS, new SideData("Gas", EnumColor.DARK_RED, new int[] { 0 }));
        this.configComponent.fillConfig(TransmissionType.GAS, 1);
        this.configComponent.setCanEject(TransmissionType.GAS, false);
    }
    
    @Override
    public Map<AdvancedMachineInput, InjectionRecipe> getRecipes() {
        return RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER.get();
    }
    
    @Override
    public int receiveGas(final EnumFacing side, final GasStack stack, final boolean doTransfer) {
        if (this.canReceiveGas(side, stack.getGas())) {
            return this.gasTank.receive(stack, doTransfer);
        }
        return 0;
    }
    
    @Override
    public boolean canReceiveGas(final EnumFacing side, final Gas type) {
        return this.configComponent.getOutput(TransmissionType.GAS, side, this.facing).hasSlot(0) && this.gasTank.canReceive(type) && this.isValidGas(type);
    }
    
    @Override
    public boolean isValidGas(final Gas gas) {
        return RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER.containsRecipe(gas);
    }
    
    @Override
    public boolean upgradeableSecondaryEfficiency() {
        return true;
    }
    
    @Override
    public boolean useStatisticalMechanics() {
        return true;
    }
}
