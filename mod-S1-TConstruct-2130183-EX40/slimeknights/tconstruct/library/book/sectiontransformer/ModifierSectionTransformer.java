// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.tconstruct.library.modifiers.IModifier;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.book.content.ContentModifier;
import slimeknights.mantle.client.book.data.PageData;
import slimeknights.tconstruct.library.book.content.ContentListing;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ModifierSectionTransformer extends ContentListingSectionTransformer
{
    public ModifierSectionTransformer() {
        super("modifiers");
    }
    
    @Override
    protected void processPage(final BookData book, final ContentListing listing, final PageData page) {
        if (page.content instanceof ContentModifier) {
            final IModifier modifier = TinkerRegistry.getModifier(((ContentModifier)page.content).modifierName);
            if (modifier != null) {
                listing.addEntry(modifier.getLocalizedName(), page);
            }
        }
    }
}
