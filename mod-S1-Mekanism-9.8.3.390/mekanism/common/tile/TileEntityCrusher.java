// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.ItemStackInput;
import java.util.Map;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.CrusherRecipe;
import mekanism.common.tile.prefab.TileEntityElectricMachine;

public class TileEntityCrusher extends TileEntityElectricMachine<CrusherRecipe>
{
    public TileEntityCrusher() {
        super("crusher", BlockStateMachine.MachineType.CRUSHER, 200);
    }
    
    @Override
    public Map<ItemStackInput, CrusherRecipe> getRecipes() {
        return RecipeHandler.Recipe.CRUSHER.get();
    }
}
