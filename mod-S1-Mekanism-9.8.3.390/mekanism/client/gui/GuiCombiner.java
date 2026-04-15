// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.client.gui.element.GuiProgress;
import mekanism.common.tile.prefab.TileEntityDoubleElectricMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.recipe.machines.CombinerRecipe;

@SideOnly(Side.CLIENT)
public class GuiCombiner extends GuiDoubleElectricMachine<CombinerRecipe>
{
    public GuiCombiner(final InventoryPlayer inventory, final TileEntityDoubleElectricMachine<CombinerRecipe> tile) {
        super(inventory, tile);
    }
    
    @Override
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.STONE;
    }
}
