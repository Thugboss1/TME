// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.xml;

import java.util.List;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;
import java.util.Map;
import org.w3c.dom.Document;

public class XMLDocument
{
    final Document doc;
    final Map<String, XMLElement> elementsById;
    final Map<String, XMLElement[]> elementsByTagName;
    final Function<String, XMLElement> elementByIdNew;
    final Function<String, XMLElement[]> elementByTagNameNew;
    
    public XMLDocument(final Document doc) {
        this.elementsById = new HashMap<String, XMLElement>();
        this.elementsByTagName = new HashMap<String, XMLElement[]>();
        this.doc = doc;
        this.elementByIdNew = (Function<String, XMLElement>)(name -> new XMLElement(doc.getElementById(name)));
        this.elementByTagNameNew = (Function<String, XMLElement[]>)(name -> {
            final ArrayList elems = new ArrayList();
            final NodeList nl = doc.getElementsByTagName(name);
            for (int i = 0; i < nl.getLength(); ++i) {
                elems.add(new XMLElement((Element)nl.item(i)));
            }
            return (XMLElement[])elems.toArray(new XMLElement[elems.size()]);
        });
    }
    
    public XMLElement getElementById(final String name) {
        return this.elementsById.computeIfAbsent(name, this.elementByIdNew);
    }
    
    public XMLElement[] getElementsByTagName(final String name) {
        return this.elementsByTagName.computeIfAbsent(name, this.elementByTagNameNew);
    }
    
    public String getTextContent() {
        return this.doc.getTextContent();
    }
}
