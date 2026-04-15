// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import java.awt.Color;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;
import java.awt.Rectangle;
import mezz.jei.api.gui.IDrawable;
import mezz.jei.gui.elements.GuiIconButton;
import mezz.jei.Internal;
import net.minecraft.client.gui.GuiButton;
import mezz.jei.input.IPaged;

public class PageNavigation
{
    private final IPaged paged;
    private final GuiButton nextButton;
    private final GuiButton backButton;
    private final boolean hideOnSinglePage;
    private String pageNumDisplayString;
    private int pageNumDisplayX;
    private int pageNumDisplayY;
    
    public PageNavigation(final IPaged paged, final boolean hideOnSinglePage) {
        this.pageNumDisplayString = "1/1";
        this.paged = paged;
        final GuiHelper guiHelper = Internal.getHelpers().getGuiHelper();
        this.nextButton = new GuiIconButton(0, guiHelper.getArrowNext(), (mc, mouseX, mouseY) -> paged.nextPage());
        this.backButton = new GuiIconButton(1, guiHelper.getArrowPrevious(), (mc, mouseX, mouseY) -> paged.previousPage());
        this.hideOnSinglePage = hideOnSinglePage;
    }
    
    public void updateBounds(final Rectangle area) {
        final int buttonSize = area.height;
        this.nextButton.field_146128_h = area.x + area.width - buttonSize;
        this.nextButton.field_146129_i = area.y;
        final GuiButton nextButton = this.nextButton;
        final GuiButton nextButton2 = this.nextButton;
        final int n = buttonSize;
        nextButton2.field_146121_g = n;
        nextButton.field_146120_f = n;
        this.backButton.field_146128_h = area.x;
        this.backButton.field_146129_i = area.y;
        final GuiButton backButton = this.backButton;
        final GuiButton backButton2 = this.backButton;
        final int n2 = buttonSize;
        backButton2.field_146121_g = n2;
        backButton.field_146120_f = n2;
    }
    
    public void updatePageState() {
        final int pageNum = this.paged.getPageNumber();
        final int pageCount = this.paged.getPageCount();
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        this.pageNumDisplayString = pageNum + 1 + "/" + pageCount;
        final int pageDisplayWidth = fontRenderer.func_78256_a(this.pageNumDisplayString);
        this.pageNumDisplayX = (this.backButton.field_146128_h + this.backButton.field_146120_f + this.nextButton.field_146128_h) / 2 - pageDisplayWidth / 2;
        this.pageNumDisplayY = this.backButton.field_146129_i + Math.round((this.backButton.field_146121_g - fontRenderer.field_78288_b) / 2.0f);
    }
    
    public void draw(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.hideOnSinglePage || this.paged.hasNext() || this.paged.hasPrevious()) {
            minecraft.field_71466_p.func_175065_a(this.pageNumDisplayString, (float)this.pageNumDisplayX, (float)this.pageNumDisplayY, Color.white.getRGB(), true);
            this.nextButton.func_191745_a(minecraft, mouseX, mouseY, partialTicks);
            this.backButton.func_191745_a(minecraft, mouseX, mouseY, partialTicks);
        }
    }
    
    public boolean isMouseOver() {
        return this.nextButton.func_146115_a() || this.backButton.func_146115_a();
    }
    
    public boolean handleMouseClickedButtons(final int mouseX, final int mouseY) {
        final Minecraft minecraft = Minecraft.func_71410_x();
        return this.nextButton.func_146116_c(minecraft, mouseX, mouseY) || this.backButton.func_146116_c(minecraft, mouseX, mouseY);
    }
}
