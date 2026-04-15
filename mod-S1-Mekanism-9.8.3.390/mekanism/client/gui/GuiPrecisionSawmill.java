// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.client.gui.element.GuiProgress;
import mekanism.common.tile.TileEntityChanceMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.recipe.machines.SawmillRecipe;

@SideOnly(Side.CLIENT)
public class GuiPrecisionSawmill extends GuiChanceMachine<SawmillRecipe>
{
    public GuiPrecisionSawmill(final InventoryPlayer inventory, final TileEntityChanceMachine<SawmillRecipe> tile) {
        super(inventory, tile);
    }
    
    @Override
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.PURPLE;
    }
}
