// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.Reader;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonElement;
import java.util.List;
import java.io.InputStream;

public class StreamDataReader extends DataReader
{
    public final InputStream stream;
    
    StreamDataReader(final InputStream s) {
        this.stream = s;
    }
    
    @Override
    public String toString() {
        return this.stream.toString();
    }
    
    @Override
    public String string(final int bufferSize) throws Exception {
        try {
            return DataReader.readStringFromStream(this.stream, bufferSize);
        }
        finally {
            this.stream.close();
        }
    }
    
    @Override
    public List<String> stringList() throws Exception {
        try {
            return DataReader.readStringListFromStream(this.stream);
        }
        finally {
            this.stream.close();
        }
    }
    
    @Override
    public JsonElement json() throws Exception {
        try {
            return JsonUtils.parse(new InputStreamReader(this.stream, StandardCharsets.UTF_8));
        }
        finally {
            this.stream.close();
        }
    }
    
    @Override
    public BufferedImage image() throws Exception {
        try {
            return ImageIO.read(this.stream);
        }
        finally {
            this.stream.close();
        }
    }
}
