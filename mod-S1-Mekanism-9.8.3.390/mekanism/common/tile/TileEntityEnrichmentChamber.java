// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.tile;

import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.inputs.ItemStackInput;
import java.util.Map;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.recipe.machines.EnrichmentRecipe;
import mekanism.common.tile.prefab.TileEntityElectricMachine;

public class TileEntityEnrichmentChamber extends TileEntityElectricMachine<EnrichmentRecipe>
{
    public TileEntityEnrichmentChamber() {
        super("enrichment", BlockStateMachine.MachineType.ENRICHMENT_CHAMBER, 200);
    }
    
    @Override
    public Map<ItemStackInput, EnrichmentRecipe> getRecipes() {
        return RecipeHandler.Recipe.ENRICHMENT_CHAMBER.get();
    }
}
