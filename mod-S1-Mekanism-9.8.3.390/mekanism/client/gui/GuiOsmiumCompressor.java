// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.client.gui.element.GuiProgress;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.recipe.machines.OsmiumCompressorRecipe;

@SideOnly(Side.CLIENT)
public class GuiOsmiumCompressor extends GuiAdvancedElectricMachine<OsmiumCompressorRecipe>
{
    public GuiOsmiumCompressor(final InventoryPlayer inventory, final TileEntityAdvancedElectricMachine<OsmiumCompressorRecipe> tile) {
        super(inventory, tile);
    }
    
    @Override
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.RED;
    }
}
