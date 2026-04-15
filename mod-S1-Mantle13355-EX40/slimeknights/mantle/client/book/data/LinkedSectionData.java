// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client.book.data;

import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;

public class LinkedSectionData extends SectionData
{
    private transient ArrayList<SectionData> sections;
    
    public LinkedSectionData() {
        super(true);
        this.sections = new ArrayList<SectionData>();
    }
    
    @Override
    public void load() {
        this.pages.clear();
        this.name = this.name.toLowerCase();
        for (final SectionData section : this.sections) {
            section.parent = this.parent;
            section.unnamedPageCounter = this.unnamedPageCounter;
            section.load();
            this.unnamedPageCounter = section.unnamedPageCounter;
            this.pages.addAll(section.pages);
        }
        this.icon.location = this.source.getResourceLocation(this.icon.file, true);
    }
    
    public void addSection(final SectionData data) {
        if (!data.name.equalsIgnoreCase(this.name) && !this.sections.isEmpty()) {
            throw new IllegalArgumentException("Linked sections must contain all sections of the same name.");
        }
        if (this.sections.isEmpty()) {
            this.name = data.name;
            this.icon = data.icon;
            this.hideWhenLocked = data.hideWhenLocked;
        }
        this.requirements.addAll(data.requirements);
        this.sections.add(data);
    }
}
