// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data;

import net.minecraft.advancements.AdvancementProgress;
import javax.annotation.Nullable;
import slimeknights.mantle.client.gui.book.GuiBook;
import java.util.Collection;
import java.util.Arrays;
import slimeknights.mantle.client.book.BookLoader;
import java.util.Iterator;
import net.minecraft.client.resources.IResource;
import slimeknights.mantle.client.book.data.content.ContentError;
import com.google.common.collect.Sets;
import java.util.ArrayList;
import slimeknights.mantle.client.book.repository.BookRepository;
import java.util.Set;
import slimeknights.mantle.client.book.data.element.ImageData;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class SectionData implements IDataItem
{
    public String name;
    public ImageData icon;
    public Set<String> requirements;
    public boolean hideWhenLocked;
    public String data;
    public transient int unnamedPageCounter;
    public transient BookData parent;
    public transient BookRepository source;
    public transient ArrayList<PageData> pages;
    
    public SectionData() {
        this(false);
    }
    
    public SectionData(final boolean custom) {
        this.name = null;
        this.icon = new ImageData();
        this.requirements = Sets.newHashSet();
        this.hideWhenLocked = false;
        this.data = "";
        this.unnamedPageCounter = 0;
        this.pages = new ArrayList<PageData>();
        if (custom) {
            this.data = "no-load";
        }
    }
    
    public String translate(final String string) {
        return this.parent.translate(string);
    }
    
    @Override
    public void load() {
        if (this.name == null) {
            this.name = "section" + this.parent.unnamedSectionCounter++;
        }
        this.name = this.name.toLowerCase();
        if (!this.data.equals("no-load")) {
            final IResource pagesInfo = this.source.getResource(this.source.getResourceLocation(this.data));
            if (pagesInfo != null) {
                final String data = this.source.resourceToString(pagesInfo);
                if (!data.isEmpty()) {
                    try {
                        this.pages = this.getPages(data);
                    }
                    catch (final Exception e) {
                        this.pages = new ArrayList<PageData>();
                        final PageData pdError = new PageData(true);
                        pdError.name = "errorrenous";
                        pdError.content = new ContentError("Failed to load section " + this.name + ".", e);
                        this.pages.add(pdError);
                        e.printStackTrace();
                    }
                }
            }
        }
        for (final PageData page : this.pages) {
            page.parent = this;
            page.source = this.source;
            page.load();
        }
        this.icon.location = this.source.getResourceLocation(this.icon.file, true);
    }
    
    protected ArrayList<PageData> getPages(final String data) {
        return new ArrayList<PageData>((Collection<? extends PageData>)Arrays.asList((Object[])BookLoader.GSON.fromJson(data, (Class)PageData[].class)));
    }
    
    public void update(@Nullable final GuiBook.AdvancementCache advancementCache) {
    }
    
    public String getTitle() {
        final String title = this.parent.strings.get(this.name);
        return (title == null) ? this.name : title;
    }
    
    public int getPageCount() {
        return this.pages.size();
    }
    
    public boolean isUnlocked(final GuiBook.AdvancementCache advancementCache) {
        if (advancementCache == null || this.requirements == null || this.requirements.size() == 0) {
            return true;
        }
        for (final String achievement : this.requirements) {
            if (!requirementSatisfied(achievement, advancementCache)) {
                return false;
            }
        }
        return true;
    }
    
    public static boolean requirementSatisfied(final String requirement, final GuiBook.AdvancementCache advancementCache) {
        if (advancementCache == null) {
            return true;
        }
        final AdvancementProgress progress = advancementCache.getProgress(requirement);
        return progress != null && progress.func_192105_a();
    }
}
