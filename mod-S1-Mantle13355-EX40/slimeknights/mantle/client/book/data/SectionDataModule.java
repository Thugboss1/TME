// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data;

import java.util.function.Predicate;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import slimeknights.mantle.client.book.BookLoader;
import java.util.Collection;
import slimeknights.mantle.client.book.repository.ModuleFileRepository;
import java.util.ArrayList;

public class SectionDataModule extends SectionData
{
    public String module;
    
    public SectionDataModule() {
        this.module = "";
    }
    
    @Override
    protected ArrayList<PageData> getPages(final String data) {
        if (this.source instanceof ModuleFileRepository) {
            final Predicate<String> manager = ((ModuleFileRepository)this.source).getManager();
            return new ArrayList<PageData>((Collection<? extends PageData>)Arrays.stream((Object[])BookLoader.GSON.fromJson(data, (Class)PageDataModule[].class)).filter(page -> page.module.isEmpty() || manager.test(page.module)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        return super.getPages(data);
    }
}
