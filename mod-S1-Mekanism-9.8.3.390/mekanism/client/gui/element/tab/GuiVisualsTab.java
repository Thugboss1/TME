// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.gui.element.tab;

import java.util.Arrays;
import net.minecraft.util.text.TextFormatting;
import mekanism.common.util.LangUtils;
import mekanism.common.util.MekanismUtils;
import net.minecraft.util.ResourceLocation;
import mekanism.client.gui.IGuiWrapper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.tile.TileEntityDigitalMiner;

@SideOnly(Side.CLIENT)
public class GuiVisualsTab extends GuiTabElement<TileEntityDigitalMiner>
{
    public GuiVisualsTab(final IGuiWrapper gui, final TileEntityDigitalMiner tile, final ResourceLocation def) {
        super(MekanismUtils.getResource(MekanismUtils.ResourceType.GUI_ELEMENT, "GuiVisualsTab.png"), gui, def, tile, 6);
    }
    
    @Override
    public void displayForegroundTooltip(final int xAxis, final int yAxis) {
        if (((TileEntityDigitalMiner)this.tileEntity).getRadius() <= 64) {
            this.displayTooltip(LangUtils.localize("gui.visuals") + ": " + LangUtils.transOnOff(((TileEntityDigitalMiner)this.tileEntity).clientRendering), xAxis, yAxis);
        }
        else {
            this.displayTooltips(Arrays.asList(LangUtils.localize("gui.visuals") + ": " + LangUtils.transOnOff(((TileEntityDigitalMiner)this.tileEntity).clientRendering), TextFormatting.RED.toString() + LangUtils.localize("mekanism.gui.visuals.toobig")), xAxis, yAxis);
        }
    }
    
    @Override
    public void buttonClicked() {
        ((TileEntityDigitalMiner)this.tileEntity).clientRendering = !((TileEntityDigitalMiner)this.tileEntity).clientRendering;
    }
}
