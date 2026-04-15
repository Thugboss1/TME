// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.mantle.client.book.data.PageData;
import slimeknights.tconstruct.library.book.content.ContentListing;
import slimeknights.mantle.client.book.data.SectionData;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ContentListingSectionTransformer extends SectionTransformer
{
    public ContentListingSectionTransformer(final String sectionName) {
        super(sectionName);
    }
    
    @Override
    public void transform(final BookData book, final SectionData data) {
        final ContentListing listing = new ContentListing();
        listing.title = book.translate(this.sectionName);
        final PageData listingPage = new PageData(true);
        listingPage.name = this.sectionName;
        listingPage.source = data.source;
        listingPage.parent = data;
        listingPage.content = listing;
        data.pages.forEach(sectionPage -> this.processPage(book, listing, sectionPage));
        if (listing.hasEntries()) {
            listingPage.load();
            data.pages.add(0, listingPage);
        }
    }
    
    protected void processPage(final BookData book, final ContentListing listing, final PageData page) {
        if (!page.getTitle().equals("hidden")) {
            listing.addEntry(book.translate(page.getTitle()), page);
        }
    }
}
