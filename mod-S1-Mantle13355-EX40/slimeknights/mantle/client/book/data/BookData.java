// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import slimeknights.mantle.client.gui.book.GuiBook;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.client.book.data.content.ContentError;
import slimeknights.mantle.Mantle;
import java.util.Collection;
import java.util.Arrays;
import slimeknights.mantle.client.book.repository.BookRepository;
import slimeknights.mantle.client.book.BookTransformer;
import net.minecraft.client.gui.FontRenderer;
import java.util.HashMap;
import slimeknights.mantle.client.book.data.element.ItemStackData;
import java.util.ArrayList;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class BookData implements IDataItem
{
    public transient int unnamedSectionCounter;
    public transient ArrayList<SectionData> sections;
    public transient AppearanceData appearance;
    public transient ArrayList<ItemStackData.ItemLink> itemLinks;
    public transient HashMap<String, String> strings;
    public transient FontRenderer fontRenderer;
    private transient boolean initialized;
    protected final transient ArrayList<BookTransformer> transformers;
    private ArrayList<BookRepository> repositories;
    
    public BookData(final BookRepository... repositories) {
        this.unnamedSectionCounter = 0;
        this.sections = new ArrayList<SectionData>();
        this.appearance = new AppearanceData();
        this.itemLinks = new ArrayList<ItemStackData.ItemLink>();
        this.strings = new HashMap<String, String>();
        this.initialized = false;
        this.transformers = new ArrayList<BookTransformer>();
        this.repositories = new ArrayList<BookRepository>(Arrays.asList(repositories));
    }
    
    public void reset() {
        this.initialized = false;
    }
    
    @Override
    public void load() {
        if (this.initialized) {
            return;
        }
        Mantle.logger.info("Started loading book...");
        try {
            this.initialized = true;
            this.sections.clear();
            this.appearance = new AppearanceData();
            this.itemLinks.clear();
            SectionData section = null;
            for (final BookRepository repo : this.repositories) {
                try {
                    final List<SectionData> repoContents = repo.getSections();
                    this.sections.addAll(repoContents);
                    final Iterator<SectionData> iterator2 = repoContents.iterator();
                    while (iterator2.hasNext()) {
                        section = iterator2.next();
                        section.source = repo;
                    }
                }
                catch (final Exception e) {
                    final SectionData error = new SectionData();
                    error.name = "errorenous";
                    final PageData page = new PageData(true);
                    page.name = "errorenous";
                    page.content = new ContentError("Failed to load repository " + repo.toString() + ".", e);
                    error.pages.add(page);
                    this.sections.add(error);
                    e.printStackTrace();
                }
                final ResourceLocation appearanceLocation = repo.getResourceLocation("appearance.json");
                if (repo.resourceExists(appearanceLocation)) {
                    try {
                        this.appearance = (AppearanceData)BookLoader.GSON.fromJson(repo.resourceToString(repo.getResource(appearanceLocation)), (Class)AppearanceData.class);
                    }
                    catch (final Exception e2) {
                        e2.printStackTrace();
                    }
                }
                this.appearance.load();
                final ResourceLocation itemLinkLocation = repo.getResourceLocation("items.json");
                if (repo.resourceExists(itemLinkLocation)) {
                    try {
                        this.itemLinks = new ArrayList<ItemStackData.ItemLink>((Collection<? extends ItemStackData.ItemLink>)Arrays.asList((Object[])BookLoader.GSON.fromJson(repo.resourceToString(repo.getResource(itemLinkLocation)), (Class)ItemStackData.ItemLink[].class)));
                    }
                    catch (final Exception e3) {
                        e3.printStackTrace();
                    }
                }
                final ResourceLocation languageLocation = repo.getResourceLocation("language.lang");
                if (repo.resourceExists(languageLocation)) {
                    try {
                        final BufferedReader br = new BufferedReader(new InputStreamReader(repo.getResource(languageLocation).func_110527_b(), "UTF-8"));
                        for (String next = br.readLine(); next != null; next = br.readLine()) {
                            if (!next.startsWith("//") && next.contains("=")) {
                                final String key = next.substring(0, next.indexOf(61));
                                final String value = next.substring(next.indexOf(61) + 1);
                                this.strings.put(key, value);
                            }
                        }
                    }
                    catch (final Exception ex) {}
                }
            }
            for (int i = 0; i < this.sections.size(); ++i) {
                final SectionData section2 = this.sections.get(i);
                if (section2.name != null) {
                    final List<SectionData> matchingSections = this.sections.stream().filter(sect -> section.name.equalsIgnoreCase(sect.name)).collect((Collector<? super Object, ?, List<SectionData>>)Collectors.toList());
                    if (matchingSections.size() >= 2) {
                        final LinkedSectionData linkedSection = new LinkedSectionData();
                        for (final SectionData match : matchingSections) {
                            linkedSection.addSection(match);
                            if (match != section2) {
                                this.sections.remove(match);
                            }
                        }
                        this.sections.set(i, linkedSection);
                    }
                }
            }
            final Iterator<SectionData> iterator4 = this.sections.iterator();
            while (iterator4.hasNext()) {
                final SectionData section2 = iterator4.next();
                if (section2.source == null) {
                    section2.source = BookRepository.DUMMY;
                }
                section2.parent = this;
                section2.load();
            }
            for (final BookTransformer transformer : this.transformers) {
                transformer.transform(this);
            }
            final Iterator<SectionData> iterator6 = this.sections.iterator();
            while (iterator6.hasNext()) {
                final SectionData section2 = iterator6.next();
                if (section2.source == null) {
                    section2.source = BookRepository.DUMMY;
                }
                if (section2.parent == null) {
                    section2.parent = this;
                    section2.load();
                }
            }
        }
        catch (final Exception e4) {
            this.sections.clear();
            final SectionData section2 = new SectionData(true);
            section2.name = "errorenous";
            final PageData page2 = new PageData(true);
            page2.name = "errorenous";
            page2.content = new ContentError("Failed to load the book due to an unexpected error.", e4);
            section2.pages.add(page2);
            this.sections.add(section2);
            e4.printStackTrace();
        }
        Mantle.logger.info("Finished loading book");
    }
    
    public SectionData findSection(final String name) {
        return this.findSection(name, null);
    }
    
    public SectionData findSection(final String name, final GuiBook.AdvancementCache advancementCache) {
        for (final SectionData section : this.sections) {
            section.update(advancementCache);
            if (section.name.equals(name.toLowerCase())) {
                return section.isUnlocked(advancementCache) ? section : null;
            }
        }
        return null;
    }
    
    public int getFirstPageNumber(final SectionData section) {
        return this.getFirstPageNumber(section, null);
    }
    
    public int getFirstPageNumber(final SectionData section, @Nullable final GuiBook.AdvancementCache advancementCache) {
        int pages = 0;
        for (final SectionData sect : this.sections) {
            sect.update(advancementCache);
            if (section == sect) {
                return section.isUnlocked(advancementCache) ? (pages + 1) : -1;
            }
            if (!sect.isUnlocked(advancementCache)) {
                continue;
            }
            pages += sect.getPageCount();
        }
        return -1;
    }
    
    public PageData findPage(final int number) {
        return this.findPage(number, null);
    }
    
    public PageData findPage(final int number, @Nullable final GuiBook.AdvancementCache advancementCache) {
        if (number < 0) {
            return null;
        }
        int pages = 0;
        for (final SectionData section : this.sections) {
            section.update(advancementCache);
            if (!section.isUnlocked(advancementCache)) {
                continue;
            }
            if (pages + section.getPageCount() > number) {
                return section.pages.get(number - pages);
            }
            pages += section.getPageCount();
        }
        return null;
    }
    
    public PageData findPage(final String location) {
        return this.findPage(location, null);
    }
    
    public PageData findPage(final String location, @Nullable final GuiBook.AdvancementCache advancementCache) {
        return this.findPage(this.findPageNumber(location, advancementCache));
    }
    
    public int findPageNumber(final String location) {
        return this.findPageNumber(location, null);
    }
    
    public int findPageNumber(String location, @Nullable final GuiBook.AdvancementCache advancementCache) {
        location = location.toLowerCase();
        int pages = 0;
        if (!location.contains(".")) {
            return -1;
        }
        final String sectionName = location.substring(0, location.indexOf(46));
        final String pageName = location.substring(location.indexOf(46) + 1);
        for (final SectionData section : this.sections) {
            section.update(advancementCache);
            if (!section.isUnlocked(advancementCache)) {
                continue;
            }
            if (!sectionName.equals(section.name)) {
                pages += section.getPageCount();
            }
            else {
                for (final PageData page : section.pages) {
                    if (pageName.equals(page.name)) {
                        return pages + 1;
                    }
                    ++pages;
                }
            }
        }
        return -1;
    }
    
    public int getPageCount() {
        return this.getPageCount(null);
    }
    
    public int getPageCount(@Nullable final GuiBook.AdvancementCache advancementCache) {
        int pages = 0;
        for (final SectionData section : this.sections) {
            section.update(advancementCache);
            pages += (section.isUnlocked(advancementCache) ? section.getPageCount() : 0);
        }
        return pages;
    }
    
    public int getFullPageCount() {
        return this.getFullPageCount(null);
    }
    
    public int getFullPageCount(@Nullable final GuiBook.AdvancementCache advancementCache) {
        return (int)Math.ceil((this.getPageCount(advancementCache) - 1) / 2.0f) + 1;
    }
    
    public String getItemAction(final ItemStackData item) {
        for (final ItemStackData.ItemLink link : this.itemLinks) {
            if (item.id.equals(link.item.id) && (!link.damageSensitive || item.damage == link.item.damage)) {
                return link.action;
            }
        }
        return "";
    }
    
    public List<SectionData> getVisibleSections(final GuiBook.AdvancementCache advancementCache) {
        final List<SectionData> visible = new ArrayList<SectionData>();
        for (final SectionData section : this.sections) {
            if (section.isUnlocked(advancementCache) || !section.hideWhenLocked) {
                visible.add(section);
            }
        }
        return visible;
    }
    
    public String translate(final String string) {
        final String out = this.strings.get(string);
        return (out != null) ? out : string;
    }
    
    public void openGui(@Nullable final ItemStack item) {
        if (!this.initialized) {
            this.load();
        }
        if (Minecraft.func_71410_x().field_71439_g != null) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiBook(this, item));
        }
    }
    
    public void addRepository(final BookRepository repository) {
        if (repository != null && !this.repositories.contains(repository)) {
            this.repositories.add(repository);
        }
    }
    
    public void addTransformer(final BookTransformer transformer) {
        if (transformer != null && !this.transformers.contains(transformer)) {
            this.transformers.add(transformer);
        }
    }
}
