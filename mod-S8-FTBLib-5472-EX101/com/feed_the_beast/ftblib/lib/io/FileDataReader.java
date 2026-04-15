// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.io;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import com.feed_the_beast.ftblib.lib.util.JsonUtils;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonElement;
import java.util.List;
import java.io.InputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.File;

public class FileDataReader extends DataReader
{
    public final File file;
    
    FileDataReader(final File f) {
        this.file = f;
    }
    
    @Override
    public String toString() {
        return this.file.getAbsolutePath();
    }
    
    @Override
    public boolean canRead() {
        return this.file.exists() && this.file.isFile() && this.file.canRead();
    }
    
    private void checkFile() throws Exception {
        if (!this.canRead()) {
            throw new FileNotFoundException("File is not found/readable!");
        }
    }
    
    @Override
    public String string() throws Exception {
        return this.string(1024);
    }
    
    @Override
    public String string(final int bufferSize) throws Exception {
        this.checkFile();
        try (final FileInputStream stream = new FileInputStream(this.file)) {
            return DataReader.readStringFromStream(stream, bufferSize);
        }
    }
    
    @Override
    public List<String> stringList() throws Exception {
        this.checkFile();
        try (final FileInputStream stream = new FileInputStream(this.file)) {
            return DataReader.readStringListFromStream(stream);
        }
    }
    
    @Override
    public JsonElement json() throws Exception {
        this.checkFile();
        try (final BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(this.file), StandardCharsets.UTF_8))) {
            return JsonUtils.parse(reader);
        }
    }
    
    @Override
    public BufferedImage image() throws Exception {
        this.checkFile();
        return ImageIO.read(this.file);
    }
}
