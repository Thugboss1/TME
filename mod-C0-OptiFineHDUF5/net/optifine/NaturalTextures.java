// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.io.InputStream;
import java.io.FileNotFoundException;
import net.optifine.util.TextureUtils;
import java.util.ArrayList;

public class NaturalTextures
{
    private static NaturalProperties[] propertiesByIndex;
    
    public static void update() {
        NaturalTextures.propertiesByIndex = new NaturalProperties[0];
        if (!Config.isNaturalTextures()) {
            return;
        }
        final String fileName = "optifine/natural.properties";
        try {
            final nf loc = new nf(fileName);
            if (!Config.hasResource(loc)) {
                Config.dbg("NaturalTextures: configuration \"" + fileName + "\" not found");
                return;
            }
            final boolean defaultConfig = Config.isFromDefaultResourcePack(loc);
            final InputStream in = Config.getResourceStream(loc);
            final ArrayList list = new ArrayList(256);
            final String configStr = Config.readInputStream(in);
            in.close();
            final String[] configLines = Config.tokenize(configStr, "\n\r");
            if (defaultConfig) {
                Config.dbg("Natural Textures: Parsing default configuration \"" + fileName + "\"");
                Config.dbg("Natural Textures: Valid only for textures from default resource pack");
            }
            else {
                Config.dbg("Natural Textures: Parsing configuration \"" + fileName + "\"");
            }
            final cdp textureMapBlocks = TextureUtils.getTextureMapBlocks();
            for (int i = 0; i < configLines.length; ++i) {
                final String line = configLines[i].trim();
                if (!line.startsWith("#")) {
                    final String[] strs = Config.tokenize(line, "=");
                    if (strs.length != 2) {
                        Config.warn("Natural Textures: Invalid \"" + fileName + "\" line: " + line);
                    }
                    else {
                        final String key = strs[0].trim();
                        final String type = strs[1].trim();
                        final String texName = key;
                        final cdq ts = textureMapBlocks.getSpriteSafe("minecraft:blocks/" + texName);
                        if (ts == null) {
                            Config.warn("Natural Textures: Texture not found: \"" + fileName + "\" line: " + line);
                        }
                        else {
                            final int tileNum = ts.getIndexInMap();
                            if (tileNum < 0) {
                                Config.warn("Natural Textures: Invalid \"" + fileName + "\" line: " + line);
                            }
                            else {
                                if (defaultConfig && !Config.isFromDefaultResourcePack(new nf("textures/blocks/" + texName + ".png"))) {
                                    return;
                                }
                                final NaturalProperties props = new NaturalProperties(type);
                                if (props.isValid()) {
                                    while (list.size() <= tileNum) {
                                        list.add(null);
                                    }
                                    list.set(tileNum, props);
                                    Config.dbg("NaturalTextures: " + texName + " = " + type);
                                }
                            }
                        }
                    }
                }
            }
            NaturalTextures.propertiesByIndex = list.toArray(new NaturalProperties[list.size()]);
        }
        catch (final FileNotFoundException e) {
            Config.warn("NaturalTextures: configuration \"" + fileName + "\" not found");
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
    
    public static bvp getNaturalTexture(final et blockPosIn, final bvp quad) {
        final cdq sprite = quad.a();
        if (sprite == null) {
            return quad;
        }
        final NaturalProperties nps = getNaturalProperties(sprite);
        if (nps == null) {
            return quad;
        }
        final int side = ConnectedTextures.getSide(quad.e());
        final int rand = Config.getRandom(blockPosIn, side);
        int rotate = 0;
        boolean flipU = false;
        if (nps.rotation > 1) {
            rotate = (rand & 0x3);
        }
        if (nps.rotation == 2) {
            rotate = rotate / 2 * 2;
        }
        if (nps.flip) {
            flipU = ((rand & 0x4) != 0x0);
        }
        return nps.getQuad(quad, rotate, flipU);
    }
    
    public static NaturalProperties getNaturalProperties(final cdq icon) {
        if (!(icon instanceof cdq)) {
            return null;
        }
        final cdq ts = icon;
        final int tileNum = ts.getIndexInMap();
        if (tileNum < 0 || tileNum >= NaturalTextures.propertiesByIndex.length) {
            return null;
        }
        final NaturalProperties props = NaturalTextures.propertiesByIndex[tileNum];
        return props;
    }
    
    static {
        NaturalTextures.propertiesByIndex = new NaturalProperties[0];
    }
}
