// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import java.awt.image.BufferedImage;
import com.google.gson.JsonObject;
import com.google.gson.JsonArray;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import com.google.gson.JsonNull;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.StringReader;
import java.util.List;
import com.feed_the_beast.ftblib.lib.util.StringUtils;
import javax.annotation.Nullable;

public class StringDataReader extends DataReader
{
    public final String string;
    
    StringDataReader(@Nullable final String s) {
        this.string = StringUtils.emptyIfNull(s);
    }
    
    @Override
    public String toString() {
        return this.string;
    }
    
    @Override
    public boolean canRead() {
        return !this.string.isEmpty();
    }
    
    @Override
    public String string() {
        return this.string;
    }
    
    @Override
    public String string(final int bufferSize) {
        return this.string;
    }
    
    @Override
    public List<String> stringList() throws Exception {
        final BufferedReader reader = new BufferedReader(new StringReader(this.string));
        final List<String> l = new ArrayList<String>();
        String s;
        while ((s = reader.readLine()) != null) {
            l.add(s);
        }
        return l;
    }
    
    @Override
    public JsonElement json() throws Exception {
        if (this.string.equals("null")) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        if (this.string.equals("true")) {
            return (JsonElement)JsonUtils.JSON_TRUE;
        }
        if (this.string.equals("false")) {
            return (JsonElement)JsonUtils.JSON_FALSE;
        }
        if (this.string.length() == 2) {
            final char c0 = this.string.charAt(0);
            final char c2 = this.string.charAt(1);
            if (c0 == '[' && c2 == ']') {
                return (JsonElement)new JsonArray();
            }
            if (c0 == '{' && c2 == '}') {
                return (JsonElement)new JsonObject();
            }
            if (c0 == '\"' && c2 == '\"') {
                return (JsonElement)JsonUtils.JSON_EMPTY_STRING;
            }
        }
        try (final Reader reader = new StringReader(this.string)) {
            return JsonUtils.parse(reader);
        }
    }
    
    @Override
    public BufferedImage image() {
        throw new IllegalStateException("Can't parse string as image!");
    }
}
