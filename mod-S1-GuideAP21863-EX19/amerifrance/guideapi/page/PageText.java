// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.PageHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.impl.Page;

public class PageText extends Page
{
    public String draw;
    private int yOffset;
    
    public PageText(final String draw, final int yOffset) {
        this.draw = draw;
        this.yOffset = yOffset;
    }
    
    public PageText(final String draw) {
        this(draw, 0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        final boolean startFlag = fontRendererObj.func_82883_a();
        if (this.unicode) {
            fontRendererObj.func_78264_a(true);
        }
        PageHelper.drawFormattedText(guiLeft + 39, guiTop + 12 + this.yOffset, guiBase, I18n.func_135052_a(this.draw, new Object[0]));
        if (this.unicode && !startFlag) {
            fontRendererObj.func_78264_a(false);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageText)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final PageText pageText = (PageText)o;
        return this.yOffset == pageText.yOffset && ((this.draw != null) ? this.draw.equals(pageText.draw) : (pageText.draw == null));
    }
    
    @Override
    public int hashCode() {
        int result = (this.draw != null) ? this.draw.hashCode() : 0;
        result = 31 * result + this.yOffset;
        return result;
    }
}
