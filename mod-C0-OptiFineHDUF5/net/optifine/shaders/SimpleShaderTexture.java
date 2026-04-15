// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.io.FileNotFoundException;

public class SimpleShaderTexture extends cdf
{
    private String texturePath;
    private static final cfg METADATA_SERIALIZER;
    
    public SimpleShaderTexture(final String texturePath) {
        this.texturePath = texturePath;
    }
    
    public void a(final cep resourceManager) throws IOException {
        this.c();
        final InputStream inputStream = Shaders.getShaderPackResourceStream(this.texturePath);
        if (inputStream == null) {
            throw new FileNotFoundException("Shader texture not found: " + this.texturePath);
        }
        try {
            final BufferedImage bufferedimage = cdt.a(inputStream);
            final cfv tms = this.loadTextureMetadataSection();
            cdt.a(this.b(), bufferedimage, tms.a(), tms.b());
        }
        finally {
            IOUtils.closeQuietly(inputStream);
        }
    }
    
    private cfv loadTextureMetadataSection() {
        final String pathMeta = this.texturePath + ".mcmeta";
        final String sectionName = "texture";
        final InputStream inMeta = Shaders.getShaderPackResourceStream(pathMeta);
        if (inMeta != null) {
            final cfg ms = SimpleShaderTexture.METADATA_SERIALIZER;
            final BufferedReader brMeta = new BufferedReader(new InputStreamReader(inMeta));
            try {
                final JsonObject jsonMeta = new JsonParser().parse((Reader)brMeta).getAsJsonObject();
                final cfv meta = (cfv)ms.a(sectionName, jsonMeta);
                if (meta != null) {
                    return meta;
                }
            }
            catch (final RuntimeException re) {
                SMCLog.warning("Error reading metadata: " + pathMeta);
                SMCLog.warning("" + re.getClass().getName() + ": " + re.getMessage());
            }
            finally {
                IOUtils.closeQuietly((Reader)brMeta);
                IOUtils.closeQuietly(inMeta);
            }
        }
        return new cfv(false, false);
    }
    
    private static cfg makeMetadataSerializer() {
        final cfg ms = new cfg();
        ms.a((cff)new cfw(), (Class)cfv.class);
        ms.a((cff)new cfm(), (Class)cfl.class);
        ms.a((cff)new cfj(), (Class)cfi.class);
        ms.a((cff)new cfs(), (Class)cfr.class);
        ms.a((cff)new cfp(), (Class)cfo.class);
        return ms;
    }
    
    static {
        METADATA_SERIALIZER = makeMetadataSerializer();
    }
}
