// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import net.optifine.render.Blender;
import java.util.Properties;
import java.io.InputStream;
import java.util.List;
import java.io.IOException;
import java.io.FileNotFoundException;
import net.optifine.util.TextureUtils;
import net.optifine.util.PropertiesOrdered;
import java.util.ArrayList;

public class CustomSky
{
    private static CustomSkyLayer[][] worldSkyLayers;
    
    public static void reset() {
        CustomSky.worldSkyLayers = null;
    }
    
    public static void update() {
        reset();
        if (!Config.isCustomSky()) {
            return;
        }
        CustomSky.worldSkyLayers = readCustomSkies();
    }
    
    private static CustomSkyLayer[][] readCustomSkies() {
        final CustomSkyLayer[][] wsls = new CustomSkyLayer[10][0];
        final String prefix = "mcpatcher/sky/world";
        int lastWorldId = -1;
        for (int w = 0; w < wsls.length; ++w) {
            final String worldPrefix = prefix + w + "/sky";
            final List listSkyLayers = new ArrayList();
            for (int i = 1; i < 1000; ++i) {
                final String path = worldPrefix + i + ".properties";
                try {
                    final nf locPath = new nf(path);
                    final InputStream in = Config.getResourceStream(locPath);
                    if (in == null) {
                        break;
                    }
                    final Properties props = new PropertiesOrdered();
                    props.load(in);
                    in.close();
                    Config.dbg("CustomSky properties: " + path);
                    final String defSource = worldPrefix + i + ".png";
                    final CustomSkyLayer sl = new CustomSkyLayer(props, defSource);
                    if (sl.isValid(path)) {
                        final nf locSource = new nf(sl.source);
                        final cds tex = TextureUtils.getTexture(locSource);
                        if (tex == null) {
                            Config.log("CustomSky: Texture not found: " + locSource);
                        }
                        else {
                            sl.textureId = tex.b();
                            listSkyLayers.add(sl);
                            in.close();
                        }
                    }
                }
                catch (final FileNotFoundException e) {
                    break;
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
            if (listSkyLayers.size() > 0) {
                final CustomSkyLayer[] sls = listSkyLayers.toArray(new CustomSkyLayer[listSkyLayers.size()]);
                wsls[w] = sls;
                lastWorldId = w;
            }
        }
        if (lastWorldId < 0) {
            return null;
        }
        final int worldCount = lastWorldId + 1;
        final CustomSkyLayer[][] wslsTrim = new CustomSkyLayer[worldCount][0];
        for (int j = 0; j < wslsTrim.length; ++j) {
            wslsTrim[j] = wsls[j];
        }
        return wslsTrim;
    }
    
    public static void renderSky(final amu world, final cdr re, final float partialTicks) {
        if (CustomSky.worldSkyLayers == null) {
            return;
        }
        final int dimId = world.s.q().a();
        if (dimId < 0 || dimId >= CustomSky.worldSkyLayers.length) {
            return;
        }
        final CustomSkyLayer[] sls = CustomSky.worldSkyLayers[dimId];
        if (sls == null) {
            return;
        }
        final long time = world.S();
        final int timeOfDay = (int)(time % 24000L);
        final float celestialAngle = world.c(partialTicks);
        final float rainStrength = world.j(partialTicks);
        float thunderStrength = world.h(partialTicks);
        if (rainStrength > 0.0f) {
            thunderStrength /= rainStrength;
        }
        for (int i = 0; i < sls.length; ++i) {
            final CustomSkyLayer sl = sls[i];
            if (sl.isActive(world, timeOfDay)) {
                sl.render(world, timeOfDay, celestialAngle, rainStrength, thunderStrength);
            }
        }
        final float rainBrightness = 1.0f - rainStrength;
        Blender.clearBlend(rainBrightness);
    }
    
    public static boolean hasSkyLayers(final amu world) {
        if (CustomSky.worldSkyLayers == null) {
            return false;
        }
        final int dimId = world.s.q().a();
        if (dimId < 0 || dimId >= CustomSky.worldSkyLayers.length) {
            return false;
        }
        final CustomSkyLayer[] sls = CustomSky.worldSkyLayers[dimId];
        return sls != null && sls.length > 0;
    }
    
    static {
        CustomSky.worldSkyLayers = null;
    }
}
