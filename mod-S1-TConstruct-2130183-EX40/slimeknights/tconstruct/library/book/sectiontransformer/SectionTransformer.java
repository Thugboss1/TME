// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.mantle.client.book.data.PageData;
import slimeknights.mantle.client.book.data.content.PageContent;
import java.util.Iterator;
import slimeknights.mantle.client.book.data.SectionData;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import slimeknights.mantle.client.book.BookTransformer;

@SideOnly(Side.CLIENT)
public abstract class SectionTransformer extends BookTransformer
{
    protected final String sectionName;
    
    public SectionTransformer(final String sectionName) {
        this.sectionName = sectionName;
    }
    
    public final void transform(final BookData book) {
        SectionData data = null;
        for (final SectionData section : book.sections) {
            if (this.sectionName.equals(section.name)) {
                data = section;
                break;
            }
        }
        if (data != null) {
            this.transform(book, data);
        }
    }
    
    public abstract void transform(final BookData p0, final SectionData p1);
    
    protected PageData addPage(final SectionData data, final String name, final String type, final PageContent content) {
        final PageData page = new PageData(true);
        page.source = data.source;
        page.parent = data;
        page.name = name;
        page.type = type;
        page.content = content;
        page.load();
        data.pages.add(page);
        return page;
    }
}
