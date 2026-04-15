// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.moddata;

import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.HashMap;
import org.w3c.dom.Element;
import java.util.Map;

public class ModDocContainer
{
    public static final int VERSION_STAT_OK = 0;
    public static final int VERSION_STAT_OLD = 1;
    public static final int VERSION_STAT_ERROR = 2;
    public final String modid;
    public final Map<String, Element> langToElement;
    public final Map<String, Integer> langToVersion;
    public final Map<String, Integer> langToVerState;
    public String langStatus;
    public String langOverride;
    
    public ModDocContainer(final String modid, final Element initialElement, final String lang) {
        this.langToElement = new HashMap<String, Element>();
        this.langToVersion = new HashMap<String, Integer>();
        this.langToVerState = new HashMap<String, Integer>();
        this.langStatus = null;
        this.langOverride = null;
        this.modid = modid;
        this.addModDocForLang(lang, initialElement);
    }
    
    public Element getElement(final String lang) {
        if (this.langOverride != null) {
            if (this.langToElement.containsKey(this.langOverride)) {
                return this.langToElement.get(this.langOverride);
            }
            this.langStatus = "guiwiki.langStatus.OverrideFailed";
        }
        if (this.langToElement.containsKey(lang)) {
            return this.langToElement.get(lang);
        }
        if (this.langToElement.containsKey("en_US")) {
            this.langStatus = "guiwiki.langStatus.NADefaultLoaded";
            return this.langToElement.get("en_US");
        }
        final List<String> entries = new ArrayList<String>(this.langToElement.keySet());
        if (entries.size() > 0) {
            this.langStatus = "guiwiki.langStatus.ErrorFirstLoaded";
            return this.langToElement.get(entries.get(0));
        }
        this.langStatus = "guiwiki.langStatus.Error";
        return null;
    }
    
    public void addModDocForLang(final String lang, final Element modElement) {
        this.langToElement.put(lang, modElement);
        final int version = this.getVersion(modElement);
        this.langToVersion.put(lang, version);
        if (version == -1) {
            this.langToVerState.put(lang, 2);
        }
        else {
            this.langToVerState.put(lang, 0);
        }
    }
    
    public int getVersion(final Element modElement) {
        try {
            return Integer.parseInt(modElement.getAttribute("docRevision"));
        }
        catch (final Exception e) {
            return -1;
        }
    }
}
