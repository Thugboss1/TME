// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.gui.widget;

import java.net.URISyntaxException;
import java.io.IOException;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNoCallback;

public class WidgetUrlClickHandler implements WidgetClickHandler, GuiYesNoCallback
{
    private GuiScreen clickedScreen;
    private String clickedURL;
    
    @Override
    public void onClick(final GuiScreen screen, final Widget widget) {
        this.clickedScreen = screen;
        this.clickedURL = widget.getUrl();
        final GuiConfirmOpenLink linkScreen;
        Minecraft.func_71410_x().func_147108_a((GuiScreen)(linkScreen = new GuiConfirmOpenLink((GuiYesNoCallback)this, this.clickedURL, -1, true)));
        linkScreen.func_146358_g();
    }
    
    public void func_73878_a(final boolean confirmed, final int id) {
        if (confirmed) {
            try {
                final Desktop d = Desktop.getDesktop();
                d.browse(new URI(this.clickedURL));
            }
            catch (final IOException | URISyntaxException e) {
                e.printStackTrace();
            }
        }
        Minecraft.func_71410_x().func_147108_a(this.clickedScreen);
    }
}
