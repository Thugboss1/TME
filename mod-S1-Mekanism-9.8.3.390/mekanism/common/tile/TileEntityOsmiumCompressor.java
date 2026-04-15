// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.api.gas.GasStack;
import net.minecraft.util.EnumFacing;
import mekanism.api.gas.Gas;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import java.util.Map;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.OsmiumCompressorRecipe;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;

public class TileEntityOsmiumCompressor extends TileEntityAdvancedElectricMachine<OsmiumCompressorRecipe>
{
    public TileEntityOsmiumCompressor() {
        super("compressor", BlockStateMachine.MachineType.OSMIUM_COMPRESSOR, 200, 1);
    }
    
    @Override
    public Map<AdvancedMachineInput, OsmiumCompressorRecipe> getRecipes() {
        return RecipeHandler.Recipe.OSMIUM_COMPRESSOR.get();
    }
    
    @Override
    public boolean isValidGas(final Gas gas) {
        return RecipeHandler.Recipe.OSMIUM_COMPRESSOR.containsRecipe(gas);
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
        return this.gasTank.canReceive(type) && this.isValidGas(type);
    }
}
