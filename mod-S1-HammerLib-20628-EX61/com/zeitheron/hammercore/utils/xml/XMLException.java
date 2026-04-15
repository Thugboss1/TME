// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.xml;

import org.xml.sax.SAXException;

public class XMLException extends RuntimeException
{
    private static final long serialVersionUID = -3291413568729345580L;
    
    public XMLException(final SAXException err) {
        super(err);
    }
}
