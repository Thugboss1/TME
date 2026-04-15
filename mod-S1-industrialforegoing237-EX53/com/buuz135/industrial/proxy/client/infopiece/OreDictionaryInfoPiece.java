// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.proxy.client.ClientProxy;
import com.buuz135.industrial.tile.misc.OreDictionaryConverterTile;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class OreDictionaryInfoPiece extends BasicRenderedGuiPiece
{
    private OreDictionaryConverterTile tile;
    
    public OreDictionaryInfoPiece(final OreDictionaryConverterTile tile, final int left, final int top) {
        super(left, top, 131, 26, ClientProxy.GUI, 1, 187);
        this.tile = tile;
    }
    
    public void drawForegroundLayer(final BasicTeslaGuiContainer<?> container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundLayer((BasicTeslaGuiContainer)container, guiX, guiY, mouseX, mouseY);
        if (!this.tile.getFilter().getStackInSlot(0).func_190926_b()) {
            final FontRenderer renderer = Minecraft.func_71410_x().field_71466_p;
            GlStateManager.func_179094_E();
            renderer.func_78276_b(TextFormatting.DARK_GRAY + "MOD: " + this.tile.getModid(), 48, 26, 16777215);
            renderer.func_78276_b(TextFormatting.DARK_GRAY + "ORE: " + this.tile.getOreDict(), 48, 26 + renderer.field_78288_b, 16777215);
            GlStateManager.func_179121_F();
        }
    }
}
