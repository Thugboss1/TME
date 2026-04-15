// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui;

import mekanism.client.gui.element.GuiProgress;
import mekanism.common.tile.prefab.TileEntityElectricMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.recipe.machines.SmeltingRecipe;

@SideOnly(Side.CLIENT)
public class GuiEnergizedSmelter extends GuiElectricMachine<SmeltingRecipe>
{
    public GuiEnergizedSmelter(final InventoryPlayer inventory, final TileEntityElectricMachine<SmeltingRecipe> tile) {
        super(inventory, tile);
    }
    
    @Override
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.GREEN;
    }
}
