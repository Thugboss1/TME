// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiErrorScreen;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.client.CustomModLoadingErrorDisplayException;

@SideOnly(Side.CLIENT)
public class XUGuiDisplayError extends CustomModLoadingErrorDisplayException
{
    final String title;
    final String message;
    
    public XUGuiDisplayError(final String title, final String message) {
        this.title = title;
        this.message = message;
    }
    
    @SideOnly(Side.CLIENT)
    public void initGui(final GuiErrorScreen errorScreen, final FontRenderer fontRenderer) {
    }
    
    public void drawScreen(final GuiErrorScreen gui, final FontRenderer fontRenderer, final int mouseRelX, final int mouseRelY, final float tickTime) {
        gui.func_73732_a(fontRenderer, this.title, gui.field_146294_l / 2, 90, 16777215);
        int y = 110;
        for (final String s : fontRenderer.func_78271_c(this.message, gui.field_146294_l * 9 / 10)) {
            gui.func_73732_a(fontRenderer, s, gui.field_146294_l / 2, y, 16777215);
            y += fontRenderer.field_78288_b + 1;
        }
    }
}
