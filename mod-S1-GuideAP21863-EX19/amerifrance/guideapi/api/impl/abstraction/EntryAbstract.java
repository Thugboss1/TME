// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi.api.impl.abstraction;

import amerifrance.guideapi.gui.GuiCategory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.FontRenderer;
import amerifrance.guideapi.gui.GuiBase;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.util.TextHelper;
import java.util.Collection;
import com.google.common.collect.Lists;
import amerifrance.guideapi.api.IPage;
import java.util.List;

public abstract class EntryAbstract
{
    public final List<IPage> pageList;
    public final String name;
    public boolean unicode;
    
    public EntryAbstract(final List<IPage> pageList, final String name, final boolean unicode) {
        this.pageList = pageList;
        this.name = name;
        this.unicode = unicode;
    }
    
    public EntryAbstract(final List<IPage> pageList, final String name) {
        this(pageList, name, false);
    }
    
    public EntryAbstract(final String name, final boolean unicode) {
        this(Lists.newArrayList(), name, unicode);
    }
    
    public EntryAbstract(final String name) {
        this(name, false);
    }
    
    public void addPage(final IPage page) {
        this.pageList.add(page);
    }
    
    public void removePage(final IPage page) {
        this.pageList.remove(page);
    }
    
    public void addPageList(final List<IPage> pages) {
        this.pageList.addAll(pages);
    }
    
    public void removePageList(final List<IPage> pages) {
        this.pageList.removeAll(pages);
    }
    
    public String getLocalizedName() {
        return TextHelper.localizeEffect(this.name, new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public abstract void draw(final Book p0, final CategoryAbstract p1, final int p2, final int p3, final int p4, final int p5, final int p6, final int p7, final GuiBase p8, final FontRenderer p9);
    
    @SideOnly(Side.CLIENT)
    public abstract void drawExtras(final Book p0, final CategoryAbstract p1, final int p2, final int p3, final int p4, final int p5, final int p6, final int p7, final GuiBase p8, final FontRenderer p9);
    
    public abstract boolean canSee(final EntityPlayer p0, final ItemStack p1);
    
    @SideOnly(Side.CLIENT)
    public abstract void onLeftClicked(final Book p0, final CategoryAbstract p1, final int p2, final int p3, final EntityPlayer p4, final GuiCategory p5);
    
    @SideOnly(Side.CLIENT)
    public abstract void onRightClicked(final Book p0, final CategoryAbstract p1, final int p2, final int p3, final EntityPlayer p4, final GuiCategory p5);
    
    @SideOnly(Side.CLIENT)
    public abstract void onInit(final Book p0, final CategoryAbstract p1, final GuiCategory p2, final EntityPlayer p3, final ItemStack p4);
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final EntryAbstract that = (EntryAbstract)o;
        Label_0064: {
            if (this.pageList != null) {
                if (this.pageList.equals(that.pageList)) {
                    break Label_0064;
                }
            }
            else if (that.pageList == null) {
                break Label_0064;
            }
            return false;
        }
        if (this.name != null) {
            if (this.name.equals(that.name)) {
                return true;
            }
        }
        else if (that.name == null) {
            return true;
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = (this.pageList != null) ? this.pageList.hashCode() : 0;
        result = 31 * result + ((this.name != null) ? this.name.hashCode() : 0);
        return result;
    }
}
