// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.chemical;

import mekanism.client.gui.element.GuiProgress;
import mekanism.common.tile.prefab.TileEntityAdvancedElectricMachine;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.recipe.machines.InjectionRecipe;
import mekanism.client.gui.GuiAdvancedElectricMachine;

@SideOnly(Side.CLIENT)
public class GuiChemicalInjectionChamber extends GuiAdvancedElectricMachine<InjectionRecipe>
{
    public GuiChemicalInjectionChamber(final InventoryPlayer inventory, final TileEntityAdvancedElectricMachine<InjectionRecipe> tile) {
        super(inventory, tile);
    }
    
    @Override
    public GuiProgress.ProgressBar getProgressType() {
        return GuiProgress.ProgressBar.YELLOW;
    }
}
