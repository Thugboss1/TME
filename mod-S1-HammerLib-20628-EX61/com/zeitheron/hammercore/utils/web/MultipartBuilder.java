// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.web;

import java.io.IOException;
import java.util.Iterator;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ThreadLocalRandom;
import java.util.ArrayList;
import java.util.List;

public class MultipartBuilder
{
    public final String bound;
    public final List<MultipartEntity> parts;
    
    public MultipartBuilder() {
        this.parts = new ArrayList<MultipartEntity>();
        final char[] available = "0123456789abcdefghijABCDEFGHIJ".toCharArray();
        String bound = "----HammerCoreFormBoundary-";
        for (int i = 0; i < available.length; ++i) {
            bound += available[ThreadLocalRandom.current().nextInt(available.length)];
        }
        this.bound = bound;
    }
    
    public MultipartBuilder addPart(final MultipartEntity entity) {
        this.parts.add(entity);
        return this;
    }
    
    public MultipartBuilder addPart(final String name, final String text) {
        return this.addPart(new MultipartEntity(name, null, "text/txt", text.getBytes(StandardCharsets.UTF_8)));
    }
    
    public void writeMultipart(final OutputStream target) throws IOException {
        for (final MultipartEntity entity : this.parts) {
            entity.write(this, target);
        }
        target.write(("\r\n--" + this.bound + "--").getBytes());
    }
    
    public static class MultipartEntity
    {
        public final String name;
        public final String filename;
        public final String contentType;
        public final byte[] data;
        
        public MultipartEntity(final String name, final String filename, final String contentType, final byte[] data) {
            this.name = name;
            this.filename = filename;
            this.contentType = ((contentType == null || contentType.isEmpty()) ? "*/*" : contentType);
            this.data = data;
        }
        
        public void write(final MultipartBuilder builder, final OutputStream output) throws IOException {
            final String info = "--" + builder.bound + "\r\nContent-Disposition: form-data; name=\"" + this.name + "\";" + ((this.filename != null) ? (" filename=\"" + this.filename + "\"") : "") + "\r\nContent-Type: " + this.contentType + "\r\n\r\n";
            output.write(info.getBytes());
            output.write(this.data);
        }
    }
}
