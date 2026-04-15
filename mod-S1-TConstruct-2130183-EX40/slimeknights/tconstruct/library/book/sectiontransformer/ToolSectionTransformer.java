// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.book.sectiontransformer;

import slimeknights.tconstruct.library.tools.ToolCore;
import java.util.Optional;
import slimeknights.tconstruct.library.TinkerRegistry;
import slimeknights.tconstruct.library.book.content.ContentTool;
import slimeknights.mantle.client.book.data.PageData;
import slimeknights.tconstruct.library.book.content.ContentListing;
import slimeknights.mantle.client.book.data.BookData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ToolSectionTransformer extends ContentListingSectionTransformer
{
    public ToolSectionTransformer() {
        super("tools");
    }
    
    @Override
    protected void processPage(final BookData book, final ContentListing listing, final PageData page) {
        if (page.content instanceof ContentTool) {
            final String toolName = ((ContentTool)page.content).toolName;
            final Optional<ToolCore> tool = TinkerRegistry.getTools().stream().filter(toolCore -> toolName.equals(toolCore.getIdentifier())).findFirst();
            tool.ifPresent(toolCore -> listing.addEntry(toolCore.getLocalizedName(), page));
        }
        else {
            super.processPage(book, listing, page);
        }
    }
}
