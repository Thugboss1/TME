// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.xml;

import java.util.List;
import org.w3c.dom.NodeList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Map;
import org.w3c.dom.Element;

public class XMLElement
{
    final Element elem;
    final Map<String, XMLElement[]> elementsByTagName;
    final Function<String, XMLElement[]> elementByTagNameNew;
    
    public XMLElement(final Element elem) {
        this.elementsByTagName = new HashMap<String, XMLElement[]>();
        this.elem = elem;
        this.elementByTagNameNew = (Function<String, XMLElement[]>)(name -> {
            final ArrayList elems = new ArrayList();
            final NodeList nl = elem.getElementsByTagName(name);
            for (int i = 0; i < nl.getLength(); ++i) {
                elems.add(new XMLElement((Element)nl.item(i)));
            }
            return (XMLElement[])elems.toArray(new XMLElement[elems.size()]);
        });
    }
    
    public String getAttribute(final String name) {
        return this.elem.getAttribute(name);
    }
    
    public String getTextContent() {
        return this.elem.getTextContent();
    }
    
    public XMLElement[] getElementsByTagName(final String name) {
        return this.elementsByTagName.computeIfAbsent(name, this.elementByTagNameNew);
    }
}
