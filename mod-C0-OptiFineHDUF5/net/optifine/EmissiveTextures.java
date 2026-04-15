// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import net.optifine.util.PropertiesOrdered;
import java.util.Map;

public class EmissiveTextures
{
    private static String suffixEmissive;
    private static String suffixEmissivePng;
    private static boolean active;
    private static boolean render;
    private static boolean hasEmissive;
    private static boolean renderEmissive;
    private static float lightMapX;
    private static float lightMapY;
    private static final String SUFFIX_PNG = ".png";
    private static final nf LOCATION_EMPTY;
    
    public static boolean isActive() {
        return EmissiveTextures.active;
    }
    
    public static String getSuffixEmissive() {
        return EmissiveTextures.suffixEmissive;
    }
    
    public static void beginRender() {
        EmissiveTextures.render = true;
        EmissiveTextures.hasEmissive = false;
    }
    
    public static cds getEmissiveTexture(final cds texture, final Map<nf, cds> mapTextures) {
        if (!EmissiveTextures.render) {
            return texture;
        }
        if (!(texture instanceof cdm)) {
            return texture;
        }
        final cdm simpleTexture = (cdm)texture;
        nf locationEmissive = simpleTexture.locationEmissive;
        if (!EmissiveTextures.renderEmissive) {
            if (locationEmissive != null) {
                EmissiveTextures.hasEmissive = true;
            }
            return texture;
        }
        if (locationEmissive == null) {
            locationEmissive = EmissiveTextures.LOCATION_EMPTY;
        }
        cds textureEmissive = mapTextures.get(locationEmissive);
        if (textureEmissive == null) {
            textureEmissive = (cds)new cdm(locationEmissive);
            final cdr textureManager = Config.getTextureManager();
            textureManager.a(locationEmissive, textureEmissive);
        }
        return textureEmissive;
    }
    
    public static boolean hasEmissive() {
        return EmissiveTextures.hasEmissive;
    }
    
    public static void beginRenderEmissive() {
        EmissiveTextures.lightMapX = cii.lastBrightnessX;
        EmissiveTextures.lightMapY = cii.lastBrightnessY;
        cii.a(cii.r, 240.0f, EmissiveTextures.lightMapY);
        EmissiveTextures.renderEmissive = true;
    }
    
    public static void endRenderEmissive() {
        EmissiveTextures.renderEmissive = false;
        cii.a(cii.r, EmissiveTextures.lightMapX, EmissiveTextures.lightMapY);
    }
    
    public static void endRender() {
        EmissiveTextures.render = false;
        EmissiveTextures.hasEmissive = false;
    }
    
    public static void update() {
        EmissiveTextures.active = false;
        EmissiveTextures.suffixEmissive = null;
        EmissiveTextures.suffixEmissivePng = null;
        if (!Config.isEmissiveTextures()) {
            return;
        }
        try {
            final String fileName = "optifine/emissive.properties";
            final nf loc = new nf(fileName);
            final InputStream in = Config.getResourceStream(loc);
            if (in == null) {
                return;
            }
            dbg("Loading " + fileName);
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            EmissiveTextures.suffixEmissive = props.getProperty("suffix.emissive");
            if (EmissiveTextures.suffixEmissive != null) {
                EmissiveTextures.suffixEmissivePng = EmissiveTextures.suffixEmissive + ".png";
            }
            EmissiveTextures.active = (EmissiveTextures.suffixEmissive != null);
        }
        catch (final FileNotFoundException e) {}
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    private static void dbg(final String str) {
        Config.dbg("EmissiveTextures: " + str);
    }
    
    private static void warn(final String str) {
        Config.warn("EmissiveTextures: " + str);
    }
    
    public static boolean isEmissive(final nf loc) {
        return EmissiveTextures.suffixEmissivePng != null && loc.a().endsWith(EmissiveTextures.suffixEmissivePng);
    }
    
    public static void loadTexture(final nf loc, final cdm tex) {
        if (loc == null || tex == null) {
            return;
        }
        tex.isEmissive = false;
        tex.locationEmissive = null;
        if (EmissiveTextures.suffixEmissivePng == null) {
            return;
        }
        final String path = loc.a();
        if (!path.endsWith(".png")) {
            return;
        }
        if (path.endsWith(EmissiveTextures.suffixEmissivePng)) {
            tex.isEmissive = true;
            return;
        }
        final String pathEmPng = path.substring(0, path.length() - ".png".length()) + EmissiveTextures.suffixEmissivePng;
        final nf locEmPng = new nf(loc.b(), pathEmPng);
        if (!Config.hasResource(locEmPng)) {
            return;
        }
        tex.locationEmissive = locEmPng;
    }
    
    static {
        EmissiveTextures.suffixEmissive = null;
        EmissiveTextures.suffixEmissivePng = null;
        EmissiveTextures.active = false;
        EmissiveTextures.render = false;
        EmissiveTextures.hasEmissive = false;
        EmissiveTextures.renderEmissive = false;
        LOCATION_EMPTY = new nf("mcpatcher/ctm/default/empty.png");
    }
}
