// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.client.renderer.GlStateManager;
import forestry.core.render.ColourProperties;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class TextLayoutHelper
{
    private static final int LINE_HEIGHT = 12;
    private final GuiForestry guiForestry;
    private final int defaultFontColor;
    public int column0;
    public int column1;
    public int column2;
    public int line;
    
    public TextLayoutHelper(final GuiForestry guiForestry, final ColourProperties fontColour) {
        this.guiForestry = guiForestry;
        this.defaultFontColor = fontColour.get("gui.screen");
    }
    
    public void startPage() {
        this.line = 12;
        GlStateManager.func_179094_E();
    }
    
    public void startPage(final int column0, final int column1) {
        this.startPage(column0, column1, 0);
    }
    
    public void startPage(final int column0, final int column1, final int column2) {
        this.column0 = column0;
        this.column1 = column1;
        this.column2 = column2;
        this.startPage();
    }
    
    public int getLineY() {
        return this.line;
    }
    
    public void newLine() {
        this.line += 12;
    }
    
    public void newLineCompressed() {
        this.line += 10;
    }
    
    public void newLine(final int lineHeight) {
        this.line += lineHeight;
    }
    
    public void endPage() {
        GlStateManager.func_179121_F();
    }
    
    public void drawRow(final String text0, final String text1, final String text2, final int colour0, final int colour1, final int colour2) {
        this.drawLine(text0, this.column0, colour0);
        this.drawLine(text1, this.column1, colour1);
        this.drawLine(text2, this.column2, colour2);
    }
    
    public void drawLine(final String text, final int x) {
        this.drawLine(text, x, this.defaultFontColor);
    }
    
    public void drawSplitLine(final String text, final int x, final int maxWidth) {
        this.drawSplitLine(text, x, maxWidth, this.defaultFontColor);
    }
    
    public void drawCenteredLine(final String text, final int x, final int color) {
        this.drawCenteredLine(text, x, this.guiForestry.getSizeX(), color);
    }
    
    public void drawCenteredLine(final String text, final int x, final int width, final int color) {
        this.drawCenteredLine(text, x, 0, width, color);
    }
    
    public void drawCenteredLine(final String text, final int x, final int y, final int width, final int color) {
        this.guiForestry.getFontRenderer().func_78276_b(text, this.guiForestry.getGuiLeft() + x + this.getCenteredOffset(text, width), this.guiForestry.getGuiTop() + y + this.line, color);
    }
    
    public void drawLine(final String text, final int x, final int color) {
        this.drawLine(text, x, 0, color);
    }
    
    public void drawLine(final String text, final int x, final int y, final int color) {
        this.guiForestry.getFontRenderer().func_78276_b(text, this.guiForestry.getGuiLeft() + x, this.guiForestry.getGuiTop() + y + this.line, color);
    }
    
    public void drawSplitLine(final String text, final int x, final int maxWidth, final int color) {
        this.guiForestry.getFontRenderer().func_78279_b(text, this.guiForestry.getGuiLeft() + x, this.guiForestry.getGuiTop() + this.line, maxWidth, color);
    }
    
    public int getCenteredOffset(final String string) {
        return this.getCenteredOffset(string, this.guiForestry.getSizeX());
    }
    
    public int getCenteredOffset(final String string, final int xWidth) {
        return (xWidth - this.guiForestry.getFontRenderer().func_78256_a(string)) / 2;
    }
}
