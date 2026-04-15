// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.filter;

import mekanism.client.render.MekanismRenderer;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.common.tile.TileEntityDigitalMiner;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.common.content.filter.IFilter;

@SideOnly(Side.CLIENT)
public abstract class GuiTypeFilter<FILTER extends IFilter, TILE extends TileEntityContainerBlock> extends GuiFilterBase<FILTER, TILE>
{
    protected GuiTypeFilter(final EntityPlayer player, final TILE tile) {
        super(player, tile);
    }
    
    protected void drawItemStackBackground(final int xAxis, final int yAxis) {
    }
    
    protected boolean overTypeInput(final int xAxis, final int yAxis) {
        return xAxis >= 12 && xAxis <= 28 && yAxis >= 19 && yAxis <= 35;
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final int xAxis, final int yAxis) {
        super.drawGuiContainerBackgroundLayer(xAxis, yAxis);
        if (this.tileEntity instanceof TileEntityDigitalMiner && this.overReplaceOutput(xAxis, yAxis)) {
            func_73734_a(this.field_147003_i + 149, this.field_147009_r + 19, this.field_147003_i + 165, this.field_147009_r + 35, -2130706433);
        }
        else if (this.tileEntity instanceof TileEntityLogisticalSorter) {
            this.drawItemStackBackground(xAxis, yAxis);
        }
        if (this.overTypeInput(xAxis, yAxis)) {
            func_73734_a(this.field_147003_i + 12, this.field_147009_r + 19, this.field_147003_i + 28, this.field_147009_r + 35, -2130706433);
        }
        MekanismRenderer.resetColor();
    }
    
    protected abstract void drawForegroundLayer(final int p0, final int p1);
}
