// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import java.util.List;
import java.util.Arrays;
import java.text.DecimalFormat;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.proxy.client.ClientProxy;
import com.buuz135.industrial.tile.generator.AbstractReactorTile;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class BioreactorEfficiencyInfoPiece extends BasicRenderedGuiPiece
{
    private AbstractReactorTile tile;
    
    public BioreactorEfficiencyInfoPiece(final AbstractReactorTile tile, final int left, final int top) {
        super(left, top, 18, 54, ClientProxy.GUI, 93, 72);
        this.tile = tile;
    }
    
    @SideOnly(Side.CLIENT)
    public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
        container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
        final double work = this.tile.getEfficiency();
        container.drawTexturedRect(this.getLeft() + 3, (int)(this.getTop() + 3 + (50.0 - 50.0 * work)), 112, (int)(72.0 + (50.0 - 50.0 * work)), 12, (int)(work * 50.0));
    }
    
    @SideOnly(Side.CLIENT)
    public void drawForegroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
        if (this.isInside(container, mouseX, mouseY)) {
            float eff = this.tile.getEfficiency();
            eff = ((eff < 0.0f) ? 0.0f : eff);
            container.drawTooltip((List)Arrays.asList(new TextComponentTranslation("text.industrialforegoing.display.efficiency", new Object[0]).func_150261_e() + " " + new DecimalFormat("##.##").format(100.0f * eff) + "%", new TextComponentTranslation("text.industrialforegoing.display.producing", new Object[0]).func_150261_e() + " " + this.tile.getProducedAmountItem() + "mb/item"), mouseX - guiX, mouseY - guiY);
        }
    }
}
