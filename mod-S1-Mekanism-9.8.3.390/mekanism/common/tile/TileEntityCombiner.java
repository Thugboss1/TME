// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import java.util.Map;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.CombinerRecipe;
import mekanism.common.tile.prefab.TileEntityDoubleElectricMachine;

public class TileEntityCombiner extends TileEntityDoubleElectricMachine<CombinerRecipe>
{
    public TileEntityCombiner() {
        super("combiner", BlockStateMachine.MachineType.COMBINER, 200);
    }
    
    @Override
    public Map<DoubleMachineInput, CombinerRecipe> getRecipes() {
        return RecipeHandler.Recipe.COMBINER.get();
    }
}
