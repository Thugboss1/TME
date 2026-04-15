// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib.weupnp.impl;

import org.xml.sax.SAXException;
import org.xml.sax.Attributes;
import java.util.Map;
import org.xml.sax.helpers.DefaultHandler;

public class NameValueHandler extends DefaultHandler
{
    private Map nameValue;
    private String currentElement;
    
    public NameValueHandler(final Map nameValue) {
        this.nameValue = nameValue;
    }
    
    @Override
    public void startElement(final String uri, final String localName, final String qName, final Attributes attributes) throws SAXException {
        this.currentElement = localName;
    }
    
    @Override
    public void endElement(final String uri, final String localName, final String qName) throws SAXException {
        this.currentElement = null;
    }
    
    @Override
    public void characters(final char[] ch, final int start, final int length) throws SAXException {
        if (this.currentElement != null) {
            final String value = new String(ch, start, length);
            final String old = this.nameValue.put(this.currentElement, value);
            if (old != null) {
                this.nameValue.put(this.currentElement, old + value);
            }
        }
    }
}
