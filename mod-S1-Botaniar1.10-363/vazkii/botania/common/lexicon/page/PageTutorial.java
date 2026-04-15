// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.net.URI;
import java.awt.Desktop;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import vazkii.botania.client.gui.lexicon.GuiLexicon;
import net.minecraft.util.text.translation.I18n;
import vazkii.botania.api.internal.IGuiLexiconEntry;
import net.minecraft.client.gui.GuiButton;

public class PageTutorial extends PageText
{
    private static final boolean VIDEO_ENABLED = true;
    GuiButton buttonText;
    GuiButton buttonVideo;
    
    public PageTutorial(final String unlocalizedName) {
        super(unlocalizedName);
    }
    
    @Override
    public void onOpened(final IGuiLexiconEntry gui) {
        this.buttonText = new GuiButton(101, gui.getLeft() + 20, gui.getTop() + gui.getHeight() - 40, 50, 20, I18n.func_74838_a("botaniamisc.tutorialText"));
        this.buttonVideo = new GuiButton(101, gui.getLeft() + 75, gui.getTop() + gui.getHeight() - 40, 50, 20, I18n.func_74838_a("botaniamisc.tutorialVideo"));
        gui.getButtonList().add(this.buttonText);
        gui.getButtonList().add(this.buttonVideo);
    }
    
    @Override
    public void onClosed(final IGuiLexiconEntry gui) {
        gui.getButtonList().remove(this.buttonText);
        gui.getButtonList().remove(this.buttonVideo);
    }
    
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int mx, final int my) {
        super.renderScreen(gui, mx, my);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onActionPerformed(final IGuiLexiconEntry gui, final GuiButton button) {
        if (button == this.buttonText) {
            GuiLexicon.startTutorial();
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiLexicon());
            Minecraft.func_71410_x().field_71439_g.func_145747_a(new TextComponentTranslation("botaniamisc.tutorialStarted", new Object[0]).func_150255_a(new Style().func_150238_a(TextFormatting.GREEN)));
        }
        else if (button == this.buttonVideo && Desktop.isDesktopSupported()) {
            try {
                Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=D75Aad-5QgQ"));
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
    }
}
