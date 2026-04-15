// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.guideapi.book;

import java.util.List;
import amerifrance.guideapi.page.PageText;
import java.util.Collection;
import amerifrance.guideapi.api.IPage;
import java.util.ArrayList;
import arcaratus.bloodarsenal.compat.guideapi.BookUtils;
import java.util.LinkedHashMap;
import amerifrance.guideapi.api.impl.abstraction.EntryAbstract;
import net.minecraft.util.ResourceLocation;
import java.util.Map;

public class CategoryLifebringer
{
    public static Map<ResourceLocation, EntryAbstract> buildCategory() {
        final Map<ResourceLocation, EntryAbstract> entries = new LinkedHashMap<ResourceLocation, EntryAbstract>();
        final String keyBase = "guide.bloodarsenal.entry.lifebringer.";
        String heading = keyBase + "intro";
        List<IPage> pages = new ArrayList<IPage>(BookUtils.textPages(heading));
        BookUtils.putPagesToEntry(entries, heading, pages);
        heading = keyBase + "glassIsDangerous";
        pages = new ArrayList<IPage>(BookUtils.textPages(heading));
        BookUtils.putPagesToEntry(entries, heading, pages);
        entries.forEach((r, entry) -> entry.pageList.stream().filter(page -> page instanceof PageText).forEach(page -> ((PageText)page).setUnicodeFlag(true)));
        return entries;
    }
}
