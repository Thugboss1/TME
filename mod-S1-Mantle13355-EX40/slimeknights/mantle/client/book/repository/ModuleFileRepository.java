// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.repository;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import slimeknights.mantle.client.book.data.SectionDataModule;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.client.book.data.SectionData;
import java.util.List;
import slimeknights.mantle.pulsar.control.PulseManager;
import java.util.function.Predicate;

public class ModuleFileRepository extends FileRepository
{
    private Predicate<String> manager;
    
    public ModuleFileRepository(final PulseManager manager, final String location) {
        super(location);
        this.manager = manager::isPulseLoaded;
    }
    
    public ModuleFileRepository(final String location) {
        super(location);
        this.manager = PulseManager::isPulseLoadedGlobal;
    }
    
    @Override
    public List<SectionData> getSections() {
        return Arrays.stream((Object[])BookLoader.GSON.fromJson(this.resourceToString(this.getResource(this.getResourceLocation("index.json"))), (Class)SectionDataModule[].class)).filter(section -> section.module.isEmpty() || this.manager.test(section.module)).collect((Collector<? super Object, ?, List<SectionData>>)Collectors.toList());
    }
    
    public Predicate<String> getManager() {
        return this.manager;
    }
}
