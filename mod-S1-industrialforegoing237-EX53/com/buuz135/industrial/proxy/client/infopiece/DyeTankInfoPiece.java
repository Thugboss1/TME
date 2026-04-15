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
import net.minecraft.item.EnumDyeColor;
import com.buuz135.industrial.tile.misc.DyeMixerTile;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class DyeTankInfoPiece extends BasicRenderedGuiPiece
{
    private DyeMixerTile tile;
    private EnumDyeColor color;
    
    public DyeTankInfoPiece(final DyeMixerTile tile, final EnumDyeColor color, final int left, final int top, final int textureX, final int textureY) {
        super(left, top, 18, 33, ClientProxy.GUI, textureX, textureY);
        this.tile = tile;
        this.color = color;
    }
    
    public void drawBackgroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final float partialTicks, final int mouseX, final int mouseY) {
        super.drawBackgroundLayer(container, guiX, guiY, partialTicks, mouseX, mouseY);
        container.field_146297_k.func_110434_K().func_110577_a(ClientProxy.GUI);
        final double amount = this.getColorAmount() / 300.0;
        container.drawTexturedRect(this.getLeft() + 3, (int)(this.getTop() + 3 + (27.0 - 27.0 * amount)), 125 + 18 * this.getModifier(), (int)(105.0 + (27.0 - 27.0 * amount)), 12, (int)(amount * 27.0));
    }
    
    public void drawForegroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
        if (this.isInside(container, mouseX, mouseY)) {
            final double amount = this.getColorAmount() / 300.0;
            container.drawTooltip((List)Arrays.asList(new TextComponentTranslation("text.industrialforegoing.display.dye_amount", new Object[0]).func_150261_e() + " " + new DecimalFormat("##.##").format(100.0 * amount) + "%"), mouseX - guiX, mouseY - guiY);
        }
    }
    
    private int getColorAmount() {
        return (this.color == EnumDyeColor.RED) ? this.tile.getR() : ((this.color == EnumDyeColor.GREEN) ? this.tile.getG() : this.tile.getB());
    }
    
    private int getModifier() {
        return (this.color == EnumDyeColor.RED) ? 0 : ((this.color == EnumDyeColor.GREEN) ? 1 : 2);
    }
}
