// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.entry;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import amerifrance.guideapi.api.util.GuiHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.abstraction.CategoryAbstract;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.IPage;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import amerifrance.guideapi.api.impl.Entry;

public class EntryResourceLocation extends Entry
{
    public ResourceLocation image;
    
    public EntryResourceLocation(final List<IPage> pageList, final String name, final ResourceLocation resourceLocation, final boolean unicode) {
        super(pageList, name, unicode);
        this.image = resourceLocation;
    }
    
    public EntryResourceLocation(final List<IPage> pageList, final String name, final ResourceLocation resourceLocation) {
        this(pageList, name, resourceLocation, false);
    }
    
    public EntryResourceLocation(final String name, final boolean unicode, final ResourceLocation image) {
        super(name, unicode);
        this.image = image;
    }
    
    public EntryResourceLocation(final String name, final ResourceLocation image) {
        super(name);
        this.image = image;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawExtras(final Book book, final CategoryAbstract category, final int entryX, final int entryY, final int entryWidth, final int entryHeight, final int mouseX, final int mouseY, final GuiBase guiBase, final FontRenderer fontRendererObj) {
        Minecraft.func_71410_x().func_110434_K().func_110577_a(this.image);
        GuiHelper.drawSizedIconWithoutColor(entryX + 2, entryY, 16, 16, 1.0f);
        super.drawExtras(book, category, entryX, entryY, entryWidth, entryHeight, mouseX, mouseY, guiBase, fontRendererObj);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof EntryResourceLocation)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        final EntryResourceLocation that = (EntryResourceLocation)o;
        return (this.image != null) ? this.image.equals((Object)that.image) : (that.image == null);
    }
    
    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + ((this.image != null) ? this.image.hashCode() : 0);
        return result;
    }
}
