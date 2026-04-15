// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import java.net.URISyntaxException;
import java.io.IOException;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.util.text.translation.I18n;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.client.gui.GuiButton;

public class PageGuide extends PageText
{
    GuiButton button;
    
    public PageGuide(final String unlocalizedName) {
        super(unlocalizedName);
    }
    
    @Override
    public void onOpened(final IGuiLexiconEntry gui) {
        this.button = new GuiButton(101, gui.getLeft() + 30, gui.getTop() + gui.getHeight() - 50, gui.getWidth() - 60, 20, I18n.func_74838_a("botaniamisc.playVideo"));
        gui.getButtonList().add(this.button);
    }
    
    @Override
    public void onClosed(final IGuiLexiconEntry gui) {
        gui.getButtonList().remove(this.button);
    }
    
    @Override
    public void onActionPerformed(final IGuiLexiconEntry gui, final GuiButton button) {
        if (button == this.button && Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=rx0xyejC6fI"));
                if (Math.random() < 0.01) {
                    Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=dQw4w9WgXcQ"));
                }
            }
            catch (final IOException | URISyntaxException ex) {}
        }
    }
}
