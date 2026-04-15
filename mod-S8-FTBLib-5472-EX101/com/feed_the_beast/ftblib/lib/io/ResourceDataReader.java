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
import net.minecraft.client.resources.IResource;

public class ResourceDataReader extends DataReader
{
    public final IResource resource;
    
    ResourceDataReader(final IResource r) {
        this.resource = r;
    }
    
    @Override
    public String toString() {
        return this.resource.func_177241_a().toString();
    }
    
    @Override
    public String string(final int bufferSize) throws Exception {
        return DataReader.readStringFromStream(this.resource.func_110527_b(), bufferSize);
    }
    
    @Override
    public List<String> stringList() throws Exception {
        return DataReader.readStringListFromStream(this.resource.func_110527_b());
    }
    
    @Override
    public JsonElement json() throws Exception {
        try (final Reader reader = new InputStreamReader(this.resource.func_110527_b(), StandardCharsets.UTF_8)) {
            return JsonUtils.parse(reader);
        }
    }
    
    @Override
    public BufferedImage image() throws Exception {
        return ImageIO.read(this.resource.func_110527_b());
    }
}
