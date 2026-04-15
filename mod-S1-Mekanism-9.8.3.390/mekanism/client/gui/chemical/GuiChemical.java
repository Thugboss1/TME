// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.chemical;

import mekanism.common.util.MekanismUtils;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.client.gui.GuiMekanismTile;
import mekanism.common.tile.prefab.TileEntityElectricBlock;

@SideOnly(Side.CLIENT)
public abstract class GuiChemical<TILE extends TileEntityElectricBlock> extends GuiMekanismTile<TILE>
{
    protected GuiChemical(final TILE tile, final Container container) {
        super(tile, container);
    }
    
    protected abstract void drawForegroundText();
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        this.func_73729_b(this.field_147003_i + 116, this.field_147009_r + 76, 176, 0, this.tileEntity.getScaledEnergyLevel(52), 4);
    }
    
    @Override
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawForegroundText();
        final int xAxis = mouseX - this.field_147003_i;
        final int yAxis = mouseY - this.field_147009_r;
        if (xAxis >= 116 && xAxis <= 168 && yAxis >= 76 && yAxis <= 80) {
            this.displayTooltip(MekanismUtils.getEnergyDisplay(this.tileEntity.getEnergy(), this.tileEntity.getMaxEnergy()), xAxis, yAxis);
        }
        super.func_146979_b(mouseX, mouseY);
    }
}
