// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.config;

import java.lang.reflect.Type;
import com.google.gson.GsonBuilder;
import java.util.Locale;
import java.awt.Color;
import mcp.mobius.waila.api.impl.ConfigHandler;
import com.google.gson.Gson;

public class OverlayConfig
{
    public static final Gson GSON;
    public static int posX;
    public static int posY;
    public static int alpha;
    public static int bgcolor;
    public static int gradient1;
    public static int gradient2;
    public static int fontcolor;
    public static float scale;
    
    public static void updateColors() {
        final int alphaC = ConfigHandler.instance().getConfig("general", "waila.cfg.alpha", 80);
        if (alphaC == 100) {
            OverlayConfig.alpha = 255;
        }
        else if (alphaC == 0) {
            OverlayConfig.alpha = 16777216;
        }
        else {
            OverlayConfig.alpha = (int)(alphaC / 100.0f * 256.0f) << 24;
        }
        OverlayConfig.bgcolor = OverlayConfig.alpha + ConfigHandler.instance().getConfig("general", "waila.cfg.bgcolor", 1048592);
        OverlayConfig.gradient1 = OverlayConfig.alpha + ConfigHandler.instance().getConfig("general", "waila.cfg.gradient1", 5243135);
        OverlayConfig.gradient2 = OverlayConfig.alpha + ConfigHandler.instance().getConfig("general", "waila.cfg.gradient2", 2621567);
        OverlayConfig.fontcolor = ConfigHandler.instance().getConfig("general", "waila.cfg.fontcolor", 10526880);
    }
    
    public static String toHex(final Color color) {
        return "#" + Integer.toHexString(color.getRGB()).substring(2).toUpperCase(Locale.ENGLISH);
    }
    
    public static Color fromHex(final String hex) {
        try {
            return Color.decode(hex);
        }
        catch (final NumberFormatException e) {
            System.out.println(hex + " - no");
            return Color.BLACK;
        }
    }
    
    static {
        GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().disableHtmlEscaping().registerTypeAdapter((Type)ColorConfig.class, (Object)new ColorConfig.Serializer()).create();
    }
}
