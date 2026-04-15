// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.xml;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.function.Consumer;
import java.net.URL;
import java.io.IOException;
import org.xml.sax.SAXException;
import java.io.File;
import javax.xml.parsers.DocumentBuilder;

public class XMLReader
{
    private static final DocumentBuilder XML_READER;
    
    public static XMLDocument parse(final File in) throws IOException, XMLException {
        if (in.isFile()) {
            try {
                return new XMLDocument(XMLReader.XML_READER.parse(in));
            }
            catch (final SAXException e) {
                throw new XMLException(e);
            }
        }
        return new XMLDocument(XMLReader.XML_READER.newDocument());
    }
    
    public static XMLDocument parse(final URL url) throws IOException, XMLException {
        return parse(url, null);
    }
    
    public static XMLDocument parse(final URL url, final Consumer<HttpURLConnection> connector) throws IOException, XMLException {
        final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
        if (connector != null) {
            connector.accept(connection);
        }
        if (connection.getResponseCode() != 200) {
            throw new IOException("Unable to parse given url: CODE " + connection.getResponseCode() + " @ " + url.toString());
        }
        try (final InputStream in = connection.getInputStream()) {
            return new XMLDocument(XMLReader.XML_READER.parse(in));
        }
        catch (final SAXException e) {
            throw new XMLException(e);
        }
    }
    
    public static XMLDocument parse(final String text) throws XMLException {
        try {
            return new XMLDocument(XMLReader.XML_READER.parse(new ByteArrayInputStream(text.getBytes())));
        }
        catch (final SAXException e) {
            throw new XMLException(e);
        }
        catch (final IOException ioe) {
            throw new XMLException(new SAXException("Unable to read from string... wtf?"));
        }
    }
    
    public static XMLDocument parse(final InputStream in) throws IOException, XMLException {
        try {
            return new XMLDocument(XMLReader.XML_READER.parse(in));
        }
        catch (final SAXException e) {
            throw new XMLException(e);
        }
    }
    
    static {
        DocumentBuilder builder = null;
        final DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        try {
            builder = factory.newDocumentBuilder();
        }
        catch (final Throwable t) {}
        XML_READER = builder;
    }
}
