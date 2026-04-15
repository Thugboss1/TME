// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import java.util.Iterator;
import java.util.Set;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Properties;

public class FontUtils
{
    public static Properties readFontProperties(final nf locationFontTexture) {
        final String fontFileName = locationFontTexture.a();
        final Properties props = new PropertiesOrdered();
        final String suffix = ".png";
        if (!fontFileName.endsWith(suffix)) {
            return props;
        }
        final String fileName = fontFileName.substring(0, fontFileName.length() - suffix.length()) + ".properties";
        try {
            final nf locProp = new nf(locationFontTexture.b(), fileName);
            final InputStream in = Config.getResourceStream(Config.getResourceManager(), locProp);
            if (in == null) {
                return props;
            }
            Config.log("Loading " + fileName);
            props.load(in);
        }
        catch (final FileNotFoundException ex) {}
        catch (final IOException e) {
            e.printStackTrace();
        }
        return props;
    }
    
    public static void readCustomCharWidths(final Properties props, final float[] charWidth) {
        final Set keySet = props.keySet();
        for (final String key : keySet) {
            final String prefix = "width.";
            if (key.startsWith(prefix)) {
                final String numStr = key.substring(prefix.length());
                final int num = Config.parseInt(numStr, -1);
                if (num < 0 || num >= charWidth.length) {
                    continue;
                }
                final String value = props.getProperty(key);
                final float width = Config.parseFloat(value, -1.0f);
                if (width < 0.0f) {
                    continue;
                }
                charWidth[num] = width;
            }
        }
    }
    
    public static float readFloat(final Properties props, final String key, final float defOffset) {
        final String str = props.getProperty(key);
        if (str == null) {
            return defOffset;
        }
        final float offset = Config.parseFloat(str, Float.MIN_VALUE);
        if (offset == Float.MIN_VALUE) {
            Config.warn("Invalid value for " + key + ": " + str);
            return defOffset;
        }
        return offset;
    }
    
    public static boolean readBoolean(final Properties props, final String key, final boolean defVal) {
        final String str = props.getProperty(key);
        if (str == null) {
            return defVal;
        }
        final String strLow = str.toLowerCase().trim();
        if (strLow.equals("true") || strLow.equals("on")) {
            return true;
        }
        if (strLow.equals("false") || strLow.equals("off")) {
            return false;
        }
        Config.warn("Invalid value for " + key + ": " + str);
        return defVal;
    }
    
    public static nf getHdFontLocation(final nf fontLoc) {
        if (!Config.isCustomFonts()) {
            return fontLoc;
        }
        if (fontLoc == null) {
            return fontLoc;
        }
        if (!Config.isMinecraftThread()) {
            return fontLoc;
        }
        String fontName = fontLoc.a();
        final String texturesStr = "textures/";
        final String mcpatcherStr = "mcpatcher/";
        if (!fontName.startsWith(texturesStr)) {
            return fontLoc;
        }
        fontName = fontName.substring(texturesStr.length());
        fontName = mcpatcherStr + fontName;
        final nf fontLocHD = new nf(fontLoc.b(), fontName);
        if (Config.hasResource(Config.getResourceManager(), fontLocHD)) {
            return fontLocHD;
        }
        return fontLoc;
    }
}
