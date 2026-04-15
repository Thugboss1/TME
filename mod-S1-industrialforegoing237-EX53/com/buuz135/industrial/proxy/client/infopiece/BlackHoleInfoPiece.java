// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.infopiece;

import net.minecraft.client.gui.FontRenderer;
import java.text.DecimalFormat;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.TextComponentTranslation;
import com.buuz135.industrial.utils.ItemStackUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.ndrei.teslacorelib.gui.BasicTeslaGuiContainer;
import com.buuz135.industrial.proxy.client.ClientProxy;
import net.ndrei.teslacorelib.gui.BasicRenderedGuiPiece;

public class BlackHoleInfoPiece extends BasicRenderedGuiPiece
{
    private IHasDisplayStack tile;
    
    public BlackHoleInfoPiece(final IHasDisplayStack tile, final int left, final int top) {
        super(left, top, 147, 55, ClientProxy.GUI, 110, 1);
        this.tile = tile;
    }
    
    public void drawForegroundLayer(final BasicTeslaGuiContainer container, final int guiX, final int guiY, final int mouseX, final int mouseY) {
        super.drawForegroundLayer(container, guiX, guiY, mouseX, mouseY);
        if (this.tile != null) {
            final FontRenderer renderer = Minecraft.func_71410_x().field_71466_p;
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(this.getLeft() + 2), (float)(this.getTop() + 8), 0.0f);
            GlStateManager.func_179152_a(1.0f, 1.0f, 1.0f);
            if (this.tile.getAmount() > 0) {
                if (!this.tile.getItemStack().func_190926_b()) {
                    ItemStackUtils.renderItemIntoGUI(this.tile.getItemStack(), 1, 0, 7);
                }
                final String display = new TextComponentTranslation(this.tile.getDisplayNameUnlocalized(), new Object[0]).func_150260_c();
                renderer.func_78276_b(TextFormatting.DARK_GRAY + display.substring(0, Math.min(display.length(), 21)) + ((display.length() > 21) ? "." : ""), 20, 4, 16777215);
                renderer.func_78276_b(TextFormatting.DARK_GRAY + new TextComponentTranslation("text.industrialforegoing.display.amount", new Object[0]).func_150260_c() + " " + new DecimalFormat().format(this.tile.getDisplayAmount()), 4, renderer.field_78288_b * 3, 16777215);
            }
            else {
                renderer.func_78276_b(TextFormatting.DARK_GRAY + new TextComponentTranslation("text.industrialforegoing.display.empty", new Object[0]).func_150254_d(), 4, 4, 16777215);
            }
            GlStateManager.func_179121_F();
        }
    }
}
