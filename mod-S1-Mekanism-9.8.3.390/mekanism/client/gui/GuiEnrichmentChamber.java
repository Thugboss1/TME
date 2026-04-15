// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.client.gui.element.GuiProgress;
import mekanism.common.tile.prefab.TileEntityElectricMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.recipe.machines.EnrichmentRecipe;

@SideOnly(Side.CLIENT)
public class GuiEnrichmentChamber extends GuiElectricMachine<EnrichmentRecipe>
{
    public GuiEnrichmentChamber(final InventoryPlayer inventory, final TileEntityElectricMachine<EnrichmentRecipe> tile) {
        super(inventory, tile);
    }
    
    @Override
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.BLUE;
    }
}
