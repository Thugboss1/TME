// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.ItemStackInput;
import java.util.Map;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.SmeltingRecipe;
import mekanism.common.tile.prefab.TileEntityElectricMachine;

public class TileEntityEnergizedSmelter extends TileEntityElectricMachine<SmeltingRecipe>
{
    public TileEntityEnergizedSmelter() {
        super("smelter", BlockStateMachine.MachineType.ENERGIZED_SMELTER, 200);
    }
    
    @Override
    public Map<ItemStackInput, SmeltingRecipe> getRecipes() {
        return RecipeHandler.Recipe.ENERGIZED_SMELTER.get();
    }
}
