// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import java.util.List;
import java.util.Arrays;
import java.text.DecimalFormat;
import net.minecraft.util.text.TextComponentTranslation;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.proxy.client.ClientProxy;
import com.buuz135.industrial.tile.world.LaserBaseTile;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class LaserBaseInfoPiece extends BasicRenderedGuiPiece
{
    private LaserBaseTile tile;
    
    public LaserBaseInfoPiece(final LaserBaseTile tile, final int left, final int top) {
        super(left, top, 18, 54, ClientProxy.GUI, 93, 72);
        this.tile = tile;
    }
    
    public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
        container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
        final double work = this.tile.getCurrentWork() / (double)this.tile.getMaxWork();
        container.drawTexturedRect(this.getLeft() + 3, (int)(this.getTop() + 3 + (50.0 - 50.0 * work)), 112, (int)(72.0 + (50.0 - 50.0 * work)), 12, (int)(work * 50.0));
    }
    
    public void drawForegroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
        if (this.isInside(container, mouseX, mouseY)) {
            final double eff = this.tile.getCurrentWork() / (double)this.tile.getMaxWork();
            container.drawTooltip((List)Arrays.asList(new TextComponentTranslation("text.industrialforegoing.display.work", new Object[0]).func_150261_e() + " " + new DecimalFormat("##.##").format(100.0 * eff) + "%"), mouseX - guiX, mouseY - guiY);
        }
    }
}
