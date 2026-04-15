// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book;

import java.util.Iterator;
import slimeknights.mantle.client.book.data.content.ContentTableOfContents;
import slimeknights.mantle.client.book.data.element.TextData;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import slimeknights.mantle.client.book.data.content.ContentSectionList;
import slimeknights.mantle.client.book.data.PageData;
import slimeknights.mantle.client.gui.book.GuiBook;
import slimeknights.mantle.client.book.data.SectionData;
import slimeknights.mantle.client.book.data.BookData;

public abstract class BookTransformer
{
    public static BookTransformer IndexTranformer() {
        return IndexTranformer.INSTANCE;
    }
    
    public static BookTransformer contentTableTransformer() {
        return ContentTableTransformer.INSTANCE;
    }
    
    public static BookTransformer contentTableTransformerForSection(final String sectionName) {
        return new ContentTableTransformer(sectionName);
    }
    
    public abstract void transform(final BookData p0);
    
    protected static class IndexTranformer extends BookTransformer
    {
        public static final IndexTranformer INSTANCE;
        
        @Override
        public void transform(final BookData book) {
            final SectionData index = new SectionData(true) {
                @Override
                public void update(final GuiBook.AdvancementCache advancementCache) {
                    this.pages.clear();
                    final List<SectionData> visibleSections = this.parent.getVisibleSections(advancementCache);
                    if (visibleSections.isEmpty()) {
                        return;
                    }
                    visibleSections.remove(0);
                    final PageData[] pages = new PageData[(int)Math.ceil(visibleSections.size() / 9.0f)];
                    for (int i = 0; i < pages.length; ++i) {
                        pages[i] = new PageData(true);
                        pages[i].name = "page" + (i + 1);
                        final ContentSectionList content = new ContentSectionList();
                        pages[i].content = content;
                        for (int j = i * 9; j - i * 9 < 9 && j < visibleSections.size(); ++j) {
                            content.addSection(visibleSections.get(j));
                        }
                    }
                    this.pages = new ArrayList<PageData>(Arrays.asList(pages));
                }
            };
            index.name = "index";
            book.sections.add(0, index);
        }
        
        static {
            INSTANCE = new IndexTranformer();
        }
    }
    
    protected static class ContentTableTransformer extends BookTransformer
    {
        public static final ContentTableTransformer INSTANCE;
        private final String sectionToTransform;
        
        public ContentTableTransformer(final String sectionToTransform) {
            this.sectionToTransform = sectionToTransform;
        }
        
        public ContentTableTransformer() {
            this.sectionToTransform = null;
        }
        
        @Override
        public void transform(final BookData book) {
            final int ENTRIES_PER_PAGE = 24;
            for (final SectionData section : book.sections) {
                if (section.name.equals("index")) {
                    continue;
                }
                if (this.sectionToTransform != null && !section.name.equals(this.sectionToTransform)) {
                    continue;
                }
                final int genPages = (int)Math.ceil(section.getPageCount() * 1.0f / 24.0f);
                if (genPages == 0) {
                    continue;
                }
                final PageData[] pages = new PageData[genPages];
                for (int i = 0; i < pages.length; ++i) {
                    pages[i] = new PageData(true);
                    pages[i].name = "tableofcontents" + i;
                    final TextData[] text = new TextData[(i > pages.length - 1) ? 24 : (section.getPageCount() - (genPages - 1) * 24)];
                    for (int j = 0; j < text.length; ++j) {
                        text[j] = new TextData(i * 24 + j + 1 + ". " + section.pages.get(i * 24 + j).getTitle());
                        text[j].action = "go-to-page-rtn:" + section.name + "." + section.pages.get(i * 24 + j).name;
                    }
                    pages[i].content = new ContentTableOfContents((i == 0) ? section.getTitle() : "", text);
                }
                for (int i = pages.length - 1; i >= 0; --i) {
                    section.pages.add(0, pages[i]);
                }
            }
        }
        
        static {
            INSTANCE = new ContentTableTransformer();
        }
    }
}
