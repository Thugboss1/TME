// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.book.sectiontransformers;

import slimeknights.tconstruct.library.modifiers.IModifier;
import c4.conarm.lib.ArmoryRegistry;
import c4.conarm.lib.book.content.ContentArmorModifier;
import slimeknights.mantle.client.book.data.PageData;
import slimeknights.tconstruct.library.book.content.ContentListing;
import slimeknights.mantle.client.book.data.BookData;
import slimeknights.tconstruct.library.book.sectiontransformer.ContentListingSectionTransformer;

public class ArmorAccessorySectionTransformer extends ContentListingSectionTransformer
{
    public ArmorAccessorySectionTransformer() {
        super("accessories");
    }
    
    protected void processPage(final BookData book, final ContentListing listing, final PageData page) {
        if (page.content instanceof ContentArmorModifier) {
            final IModifier modifier = ArmoryRegistry.getArmorModifier(((ContentArmorModifier)page.content).modifierName);
            if (modifier != null) {
                listing.addEntry(modifier.getLocalizedName(), page);
            }
        }
    }
}
