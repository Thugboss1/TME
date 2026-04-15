// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.ItemStackInput;
import java.util.Map;
import mekanism.common.util.MekanismUtils;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.SawmillRecipe;

public class TileEntityPrecisionSawmill extends TileEntityChanceMachine<SawmillRecipe>
{
    public TileEntityPrecisionSawmill() {
        super("sawmill", BlockStateMachine.MachineType.PRECISION_SAWMILL, 200, MekanismUtils.getResource(MekanismUtils.ResourceType.GUI, "GuiBasicMachine.png"));
    }
    
    @Override
    public Map<ItemStackInput, SawmillRecipe> getRecipes() {
        return RecipeHandler.Recipe.PRECISION_SAWMILL.get();
    }
}
