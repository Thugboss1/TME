// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata;

import org.w3c.dom.Element;

@Deprecated
public class ModContentPage
{
    public String entryID;
    public String readableName;
    public String category;
    
    public void loadData(final Element entry) {
        this.entryID = entry.getAttribute("entryid");
        this.readableName = entry.getAttribute("name");
        this.category = entry.getAttribute("category");
        for (int i = 0; i < entry.getChildNodes().getLength(); ++i) {}
    }
    
    public void saveData(final Element entry) {
    }
    
    @Override
    public String toString() {
        return String.format("ModDataEntry: [id: %s, name: %s, category: %s", this.entryID, this.readableName, this.category);
    }
}
