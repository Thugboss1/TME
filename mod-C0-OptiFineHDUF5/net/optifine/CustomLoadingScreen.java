// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Properties;

public class CustomLoadingScreen
{
    private nf locationTexture;
    private int scaleMode;
    private int scale;
    private boolean center;
    private static final int SCALE_DEFAULT = 2;
    private static final int SCALE_MODE_FIXED = 0;
    private static final int SCALE_MODE_FULL = 1;
    private static final int SCALE_MODE_STRETCH = 2;
    
    public CustomLoadingScreen(final nf locationTexture, final int scaleMode, final int scale, final boolean center) {
        this.scaleMode = 0;
        this.scale = 2;
        this.locationTexture = locationTexture;
        this.scaleMode = scaleMode;
        this.scale = scale;
        this.center = center;
    }
    
    public static CustomLoadingScreen parseScreen(final String path, final int dimId, final Properties props) {
        final nf loc = new nf(path);
        final int scaleMode = parseScaleMode(getProperty("scaleMode", dimId, props));
        final int scaleDef = (scaleMode == 0) ? 2 : 1;
        final int scale = parseScale(getProperty("scale", dimId, props), scaleDef);
        final boolean center = Config.parseBoolean(getProperty("center", dimId, props), false);
        final CustomLoadingScreen scr = new CustomLoadingScreen(loc, scaleMode, scale, center);
        return scr;
    }
    
    private static String getProperty(final String key, final int dim, final Properties props) {
        if (props == null) {
            return null;
        }
        String val = props.getProperty("dim" + dim + "." + key);
        if (val != null) {
            return val;
        }
        val = props.getProperty(key);
        return val;
    }
    
    private static int parseScaleMode(String str) {
        if (str == null) {
            return 0;
        }
        str = str.toLowerCase().trim();
        if (str.equals("fixed")) {
            return 0;
        }
        if (str.equals("full")) {
            return 1;
        }
        if (str.equals("stretch")) {
            return 2;
        }
        CustomLoadingScreens.warn("Invalid scale mode: " + str);
        return 0;
    }
    
    private static int parseScale(String str, final int def) {
        if (str == null) {
            return def;
        }
        str = str.trim();
        final int val = Config.parseInt(str, -1);
        if (val < 1) {
            CustomLoadingScreens.warn("Invalid scale: " + str);
            return def;
        }
        return val;
    }
    
    public void drawBackground(final int width, final int height) {
        bus.g();
        bus.p();
        final bve tessellator = bve.a();
        final buk bufferbuilder = tessellator.c();
        Config.getTextureManager().a(this.locationTexture);
        bus.c(1.0f, 1.0f, 1.0f, 1.0f);
        double div = 16 * this.scale;
        double uMax = width / div;
        double vMax = height / div;
        double du = 0.0;
        double dv = 0.0;
        if (this.center) {
            du = (div - width) / (div * 2.0);
            dv = (div - height) / (div * 2.0);
        }
        switch (this.scaleMode) {
            case 1: {
                div = Math.max(width, height);
                uMax = this.scale * width / div;
                vMax = this.scale * height / div;
                if (this.center) {
                    du = this.scale * (div - width) / (div * 2.0);
                    dv = this.scale * (div - height) / (div * 2.0);
                    break;
                }
                break;
            }
            case 2: {
                uMax = this.scale;
                vMax = this.scale;
                du = 0.0;
                dv = 0.0;
                break;
            }
        }
        bufferbuilder.a(7, cdy.i);
        bufferbuilder.b(0.0, (double)height, 0.0).a(du, dv + vMax).b(255, 255, 255, 255).d();
        bufferbuilder.b((double)width, (double)height, 0.0).a(du + uMax, dv + vMax).b(255, 255, 255, 255).d();
        bufferbuilder.b((double)width, 0.0, 0.0).a(du + uMax, dv).b(255, 255, 255, 255).d();
        bufferbuilder.b(0.0, 0.0, 0.0).a(du, dv).b(255, 255, 255, 255).d();
        tessellator.b();
    }
}
