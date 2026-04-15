// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.page;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.Page;

public class PageTextImage extends Page
{
    public PageText pageText;
    public ResourceLocation image;
    public boolean drawAtTop;
    
    public PageTextImage(final String draw, final ResourceLocation image, final boolean drawAtTop) {
        this.pageText = new PageText(draw, drawAtTop ? 0 : 100);
        this.image = image;
        this.drawAtTop = drawAtTop;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final Book book, final CategoryAbstract category, final EntryAbstract entry, final int guiLeft, final int guiTop, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.image);
        GuiHelper.drawSizedIconWithoutColor(guiLeft + 50, guiTop + (this.drawAtTop ? 60 : 12), guiBase.xSize, guiBase.ySize, 0.0f);
        this.pageText.setUnicodeFlag(this.unicode);
        this.pageText.draw(book, category, entry, guiLeft, guiTop, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageTextImage)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final PageTextImage that = (PageTextImage)o;
        if (this.drawAtTop != that.drawAtTop) {
            return false;
        }
        if (this.pageText != null) {
            if (this.pageText.equals(that.pageText)) {
                return (this.image != null) ? this.image.equals((Object)that.image) : (that.image == null);
            }
        }
        else if (that.pageText == null) {
            return (this.image != null) ? this.image.equals((Object)that.image) : (that.image == null);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.pageText != null) ? this.pageText.hashCode() : 0;
        result = 31 * result + ((this.image != null) ? this.image.hashCode() : 0);
        result = 31 * result + (this.drawAtTop ? 1 : 0);
        return result;
    }
}
