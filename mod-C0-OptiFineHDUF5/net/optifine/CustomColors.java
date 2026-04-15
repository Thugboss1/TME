// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import java.util.Hashtable;
import net.optifine.reflect.Reflector;
import net.optifine.util.EntityUtils;
import net.optifine.render.RenderEnv;
import net.optifine.config.MatchBlock;
import java.util.Iterator;
import net.optifine.config.ConnectedParser;
import net.optifine.util.TextureUtils;
import java.util.ArrayList;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.util.Set;
import java.util.Map;
import org.apache.commons.lang3.tuple.ImmutablePair;
import net.optifine.util.StrUtils;
import java.util.HashMap;
import net.optifine.util.ResUtils;
import java.util.List;
import java.util.Properties;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.util.Arrays;
import net.optifine.util.PropertiesOrdered;
import org.apache.commons.lang3.tuple.Pair;
import java.util.Random;

public class CustomColors
{
    private static String paletteFormatDefault;
    private static CustomColormap waterColors;
    private static CustomColormap foliagePineColors;
    private static CustomColormap foliageBirchColors;
    private static CustomColormap swampFoliageColors;
    private static CustomColormap swampGrassColors;
    private static CustomColormap[] colorsBlockColormaps;
    private static CustomColormap[][] blockColormaps;
    private static CustomColormap skyColors;
    private static CustomColorFader skyColorFader;
    private static CustomColormap fogColors;
    private static CustomColorFader fogColorFader;
    private static CustomColormap underwaterColors;
    private static CustomColorFader underwaterColorFader;
    private static CustomColormap underlavaColors;
    private static CustomColorFader underlavaColorFader;
    private static LightMapPack[] lightMapPacks;
    private static int lightmapMinDimensionId;
    private static CustomColormap redstoneColors;
    private static CustomColormap xpOrbColors;
    private static int xpOrbTime;
    private static CustomColormap durabilityColors;
    private static CustomColormap stemColors;
    private static CustomColormap stemMelonColors;
    private static CustomColormap stemPumpkinColors;
    private static CustomColormap myceliumParticleColors;
    private static boolean useDefaultGrassFoliageColors;
    private static int particleWaterColor;
    private static int particlePortalColor;
    private static int lilyPadColor;
    private static int expBarTextColor;
    private static int bossTextColor;
    private static int signTextColor;
    private static bhe fogColorNether;
    private static bhe fogColorEnd;
    private static bhe skyColorEnd;
    private static int[] spawnEggPrimaryColors;
    private static int[] spawnEggSecondaryColors;
    private static float[][] wolfCollarColors;
    private static float[][] sheepColors;
    private static int[] textColors;
    private static int[] mapColorsOriginal;
    private static int[] potionColors;
    private static final awt BLOCK_STATE_DIRT;
    private static final awt BLOCK_STATE_WATER;
    public static Random random;
    private static final IColorizer COLORIZER_GRASS;
    private static final IColorizer COLORIZER_FOLIAGE;
    private static final IColorizer COLORIZER_FOLIAGE_PINE;
    private static final IColorizer COLORIZER_FOLIAGE_BIRCH;
    private static final IColorizer COLORIZER_WATER;
    
    public static void update() {
        CustomColors.paletteFormatDefault = "vanilla";
        CustomColors.waterColors = null;
        CustomColors.foliageBirchColors = null;
        CustomColors.foliagePineColors = null;
        CustomColors.swampGrassColors = null;
        CustomColors.swampFoliageColors = null;
        CustomColors.skyColors = null;
        CustomColors.fogColors = null;
        CustomColors.underwaterColors = null;
        CustomColors.underlavaColors = null;
        CustomColors.redstoneColors = null;
        CustomColors.xpOrbColors = null;
        CustomColors.xpOrbTime = -1;
        CustomColors.durabilityColors = null;
        CustomColors.stemColors = null;
        CustomColors.myceliumParticleColors = null;
        CustomColors.lightMapPacks = null;
        CustomColors.particleWaterColor = -1;
        CustomColors.particlePortalColor = -1;
        CustomColors.lilyPadColor = -1;
        CustomColors.expBarTextColor = -1;
        CustomColors.bossTextColor = -1;
        CustomColors.signTextColor = -1;
        CustomColors.fogColorNether = null;
        CustomColors.fogColorEnd = null;
        CustomColors.skyColorEnd = null;
        CustomColors.colorsBlockColormaps = null;
        CustomColors.blockColormaps = null;
        CustomColors.useDefaultGrassFoliageColors = true;
        CustomColors.spawnEggPrimaryColors = null;
        CustomColors.spawnEggSecondaryColors = null;
        CustomColors.wolfCollarColors = null;
        CustomColors.sheepColors = null;
        CustomColors.textColors = null;
        setMapColors(CustomColors.mapColorsOriginal);
        CustomColors.potionColors = null;
        CustomColors.paletteFormatDefault = getValidProperty("mcpatcher/color.properties", "palette.format", CustomColormap.FORMAT_STRINGS, "vanilla");
        final String mcpColormap = "mcpatcher/colormap/";
        final String[] waterPaths = { "water.png", "watercolorX.png" };
        CustomColors.waterColors = getCustomColors(mcpColormap, waterPaths, 256, 256);
        updateUseDefaultGrassFoliageColors();
        if (!Config.isCustomColors()) {
            return;
        }
        final String[] pinePaths = { "pine.png", "pinecolor.png" };
        CustomColors.foliagePineColors = getCustomColors(mcpColormap, pinePaths, 256, 256);
        final String[] birchPaths = { "birch.png", "birchcolor.png" };
        CustomColors.foliageBirchColors = getCustomColors(mcpColormap, birchPaths, 256, 256);
        final String[] swampGrassPaths = { "swampgrass.png", "swampgrasscolor.png" };
        CustomColors.swampGrassColors = getCustomColors(mcpColormap, swampGrassPaths, 256, 256);
        final String[] swampFoliagePaths = { "swampfoliage.png", "swampfoliagecolor.png" };
        CustomColors.swampFoliageColors = getCustomColors(mcpColormap, swampFoliagePaths, 256, 256);
        final String[] sky0Paths = { "sky0.png", "skycolor0.png" };
        CustomColors.skyColors = getCustomColors(mcpColormap, sky0Paths, 256, 256);
        final String[] fog0Paths = { "fog0.png", "fogcolor0.png" };
        CustomColors.fogColors = getCustomColors(mcpColormap, fog0Paths, 256, 256);
        final String[] underwaterPaths = { "underwater.png", "underwatercolor.png" };
        CustomColors.underwaterColors = getCustomColors(mcpColormap, underwaterPaths, 256, 256);
        final String[] underlavaPaths = { "underlava.png", "underlavacolor.png" };
        CustomColors.underlavaColors = getCustomColors(mcpColormap, underlavaPaths, 256, 256);
        final String[] redstonePaths = { "redstone.png", "redstonecolor.png" };
        CustomColors.redstoneColors = getCustomColors(mcpColormap, redstonePaths, 16, 1);
        CustomColors.xpOrbColors = getCustomColors(mcpColormap + "xporb.png", -1, -1);
        CustomColors.durabilityColors = getCustomColors(mcpColormap + "durability.png", -1, -1);
        final String[] stemPaths = { "stem.png", "stemcolor.png" };
        CustomColors.stemColors = getCustomColors(mcpColormap, stemPaths, 8, 1);
        CustomColors.stemPumpkinColors = getCustomColors(mcpColormap + "pumpkinstem.png", 8, 1);
        CustomColors.stemMelonColors = getCustomColors(mcpColormap + "melonstem.png", 8, 1);
        final String[] myceliumPaths = { "myceliumparticle.png", "myceliumparticlecolor.png" };
        CustomColors.myceliumParticleColors = getCustomColors(mcpColormap, myceliumPaths, -1, -1);
        final Pair<LightMapPack[], Integer> lightMaps = parseLightMapPacks();
        CustomColors.lightMapPacks = (LightMapPack[])lightMaps.getLeft();
        CustomColors.lightmapMinDimensionId = (int)lightMaps.getRight();
        readColorProperties("mcpatcher/color.properties");
        CustomColors.blockColormaps = readBlockColormaps(new String[] { mcpColormap + "custom/", mcpColormap + "blocks/" }, CustomColors.colorsBlockColormaps, 256, 256);
        updateUseDefaultGrassFoliageColors();
    }
    
    private static String getValidProperty(final String fileName, final String key, final String[] validValues, final String valDef) {
        try {
            final nf loc = new nf(fileName);
            final InputStream in = Config.getResourceStream(loc);
            if (in == null) {
                return valDef;
            }
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            final String val = props.getProperty(key);
            if (val == null) {
                return valDef;
            }
            final List<String> listValidValues = Arrays.asList(validValues);
            if (!listValidValues.contains(val)) {
                warn("Invalid value: " + key + "=" + val);
                warn("Expected values: " + Config.arrayToString(validValues));
                return valDef;
            }
            dbg("" + key + "=" + val);
            return val;
        }
        catch (final FileNotFoundException e) {
            return valDef;
        }
        catch (final IOException e2) {
            e2.printStackTrace();
            return valDef;
        }
    }
    
    private static Pair<LightMapPack[], Integer> parseLightMapPacks() {
        final String lightmapPrefix = "mcpatcher/lightmap/world";
        final String lightmapSuffix = ".png";
        final String[] pathsLightmap = ResUtils.collectFiles(lightmapPrefix, lightmapSuffix);
        final Map<Integer, String> mapLightmaps = new HashMap<Integer, String>();
        for (int i = 0; i < pathsLightmap.length; ++i) {
            final String path = pathsLightmap[i];
            final String dimIdStr = StrUtils.removePrefixSuffix(path, lightmapPrefix, lightmapSuffix);
            final int dimId = Config.parseInt(dimIdStr, Integer.MIN_VALUE);
            if (dimId == Integer.MIN_VALUE) {
                warn("Invalid dimension ID: " + dimIdStr + ", path: " + path);
            }
            else {
                mapLightmaps.put(dimId, path);
            }
        }
        final Set<Integer> setDimIds = mapLightmaps.keySet();
        final Integer[] dimIds = setDimIds.toArray(new Integer[setDimIds.size()]);
        Arrays.sort(dimIds);
        if (dimIds.length <= 0) {
            return (Pair<LightMapPack[], Integer>)new ImmutablePair((Object)null, (Object)0);
        }
        final int minDimId = dimIds[0];
        final int maxDimId = dimIds[dimIds.length - 1];
        final int countDim = maxDimId - minDimId + 1;
        final CustomColormap[] colormaps = new CustomColormap[countDim];
        for (int j = 0; j < dimIds.length; ++j) {
            final Integer dimId2 = dimIds[j];
            final String path2 = mapLightmaps.get(dimId2);
            final CustomColormap colors = getCustomColors(path2, -1, -1);
            if (colors != null) {
                if (colors.getWidth() < 16) {
                    warn("Invalid lightmap width: " + colors.getWidth() + ", path: " + path2);
                }
                else {
                    final int lightmapIndex = dimId2 - minDimId;
                    colormaps[lightmapIndex] = colors;
                }
            }
        }
        final LightMapPack[] lmps = new LightMapPack[colormaps.length];
        for (int k = 0; k < colormaps.length; ++k) {
            final CustomColormap cm = colormaps[k];
            if (cm != null) {
                final String name = cm.name;
                final String basePath = cm.basePath;
                final CustomColormap cmRain = getCustomColors(basePath + "/" + name + "_rain.png", -1, -1);
                final CustomColormap cmThunder = getCustomColors(basePath + "/" + name + "_thunder.png", -1, -1);
                final LightMap lm = new LightMap(cm);
                final LightMap lmRain = (cmRain != null) ? new LightMap(cmRain) : null;
                final LightMap lmThunder = (cmThunder != null) ? new LightMap(cmThunder) : null;
                final LightMapPack lmp = new LightMapPack(lm, lmRain, lmThunder);
                lmps[k] = lmp;
            }
        }
        return (Pair<LightMapPack[], Integer>)new ImmutablePair((Object)lmps, (Object)minDimId);
    }
    
    private static int getTextureHeight(final String path, final int defHeight) {
        try {
            final InputStream in = Config.getResourceStream(new nf(path));
            if (in == null) {
                return defHeight;
            }
            final BufferedImage bi = ImageIO.read(in);
            in.close();
            if (bi == null) {
                return defHeight;
            }
            return bi.getHeight();
        }
        catch (final IOException e) {
            return defHeight;
        }
    }
    
    private static void readColorProperties(final String fileName) {
        try {
            final nf loc = new nf(fileName);
            final InputStream in = Config.getResourceStream(loc);
            if (in == null) {
                return;
            }
            dbg("Loading " + fileName);
            final Properties props = new PropertiesOrdered();
            props.load(in);
            in.close();
            CustomColors.particleWaterColor = readColor(props, new String[] { "particle.water", "drop.water" });
            CustomColors.particlePortalColor = readColor(props, "particle.portal");
            CustomColors.lilyPadColor = readColor(props, "lilypad");
            CustomColors.expBarTextColor = readColor(props, "text.xpbar");
            CustomColors.bossTextColor = readColor(props, "text.boss");
            CustomColors.signTextColor = readColor(props, "text.sign");
            CustomColors.fogColorNether = readColorVec3(props, "fog.nether");
            CustomColors.fogColorEnd = readColorVec3(props, "fog.end");
            CustomColors.skyColorEnd = readColorVec3(props, "sky.end");
            CustomColors.colorsBlockColormaps = readCustomColormaps(props, fileName);
            CustomColors.spawnEggPrimaryColors = readSpawnEggColors(props, fileName, "egg.shell.", "Spawn egg shell");
            CustomColors.spawnEggSecondaryColors = readSpawnEggColors(props, fileName, "egg.spots.", "Spawn egg spot");
            CustomColors.wolfCollarColors = readDyeColors(props, fileName, "collar.", "Wolf collar");
            CustomColors.sheepColors = readDyeColors(props, fileName, "sheep.", "Sheep");
            CustomColors.textColors = readTextColors(props, fileName, "text.code.", "Text");
            final int[] mapColors = readMapColors(props, fileName, "map.", "Map");
            if (mapColors != null) {
                if (CustomColors.mapColorsOriginal == null) {
                    CustomColors.mapColorsOriginal = getMapColors();
                }
                setMapColors(mapColors);
            }
            CustomColors.potionColors = readPotionColors(props, fileName, "potion.", "Potion");
            CustomColors.xpOrbTime = Config.parseInt(props.getProperty("xporb.time"), -1);
        }
        catch (final FileNotFoundException e) {}
        catch (final IOException e2) {
            e2.printStackTrace();
        }
    }
    
    private static CustomColormap[] readCustomColormaps(final Properties props, final String fileName) {
        final List list = new ArrayList();
        final String palettePrefix = "palette.block.";
        final Map map = new HashMap();
        final Set keys = props.keySet();
        for (final String key : keys) {
            final String value = props.getProperty(key);
            if (!key.startsWith(palettePrefix)) {
                continue;
            }
            map.put(key, value);
        }
        final String[] propNames = (String[])map.keySet().toArray(new String[map.size()]);
        for (int i = 0; i < propNames.length; ++i) {
            final String name = propNames[i];
            final String value2 = props.getProperty(name);
            dbg("Block palette: " + name + " = " + value2);
            String path = name.substring(palettePrefix.length());
            final String basePath = TextureUtils.getBasePath(fileName);
            path = TextureUtils.fixResourcePath(path, basePath);
            final CustomColormap colors = getCustomColors(path, 256, 256);
            if (colors == null) {
                warn("Colormap not found: " + path);
            }
            else {
                final ConnectedParser cp = new ConnectedParser("CustomColors");
                final MatchBlock[] mbs = cp.parseMatchBlocks(value2);
                if (mbs == null || mbs.length <= 0) {
                    warn("Invalid match blocks: " + value2);
                }
                else {
                    for (int m = 0; m < mbs.length; ++m) {
                        final MatchBlock mb = mbs[m];
                        colors.addMatchBlock(mb);
                    }
                    list.add(colors);
                }
            }
        }
        if (list.size() <= 0) {
            return null;
        }
        final CustomColormap[] cms = list.toArray(new CustomColormap[list.size()]);
        return cms;
    }
    
    private static CustomColormap[][] readBlockColormaps(final String[] basePaths, final CustomColormap[] basePalettes, final int width, final int height) {
        final String[] paths = ResUtils.collectFiles(basePaths, new String[] { ".properties" });
        Arrays.sort(paths);
        final List blockList = new ArrayList();
        for (int i = 0; i < paths.length; ++i) {
            final String path = paths[i];
            dbg("Block colormap: " + path);
            try {
                final nf locFile = new nf("minecraft", path);
                final InputStream in = Config.getResourceStream(locFile);
                if (in == null) {
                    warn("File not found: " + path);
                }
                else {
                    final Properties props = new PropertiesOrdered();
                    props.load(in);
                    final CustomColormap cm = new CustomColormap(props, path, width, height, CustomColors.paletteFormatDefault);
                    if (cm.isValid(path)) {
                        if (cm.isValidMatchBlocks(path)) {
                            addToBlockList(cm, blockList);
                        }
                    }
                }
            }
            catch (final FileNotFoundException e) {
                warn("File not found: " + path);
            }
            catch (final Exception e2) {
                e2.printStackTrace();
            }
        }
        if (basePalettes != null) {
            for (int i = 0; i < basePalettes.length; ++i) {
                final CustomColormap cm2 = basePalettes[i];
                addToBlockList(cm2, blockList);
            }
        }
        if (blockList.size() <= 0) {
            return null;
        }
        final CustomColormap[][] cmArr = blockListToArray(blockList);
        return cmArr;
    }
    
    private static void addToBlockList(final CustomColormap cm, final List blockList) {
        final int[] ids = cm.getMatchBlockIds();
        if (ids == null || ids.length <= 0) {
            warn("No match blocks: " + Config.arrayToString(ids));
            return;
        }
        for (int i = 0; i < ids.length; ++i) {
            final int blockId = ids[i];
            if (blockId < 0) {
                warn("Invalid block ID: " + blockId);
            }
            else {
                addToList(cm, blockList, blockId);
            }
        }
    }
    
    private static void addToList(final CustomColormap cm, final List list, final int id) {
        while (id >= list.size()) {
            list.add(null);
        }
        List subList = list.get(id);
        if (subList == null) {
            subList = new ArrayList();
            list.set(id, subList);
        }
        subList.add(cm);
    }
    
    private static CustomColormap[][] blockListToArray(final List list) {
        final CustomColormap[][] colArr = new CustomColormap[list.size()][];
        for (int i = 0; i < list.size(); ++i) {
            final List subList = list.get(i);
            if (subList != null) {
                final CustomColormap[] subArr = subList.toArray(new CustomColormap[subList.size()]);
                colArr[i] = subArr;
            }
        }
        return colArr;
    }
    
    private static int readColor(final Properties props, final String[] names) {
        for (int i = 0; i < names.length; ++i) {
            final String name = names[i];
            final int col = readColor(props, name);
            if (col >= 0) {
                return col;
            }
        }
        return -1;
    }
    
    private static int readColor(final Properties props, final String name) {
        String str = props.getProperty(name);
        if (str == null) {
            return -1;
        }
        str = str.trim();
        final int color = parseColor(str);
        if (color < 0) {
            warn("Invalid color: " + name + " = " + str);
            return color;
        }
        dbg(name + " = " + str);
        return color;
    }
    
    private static int parseColor(String str) {
        if (str == null) {
            return -1;
        }
        str = str.trim();
        try {
            final int val = Integer.parseInt(str, 16) & 0xFFFFFF;
            return val;
        }
        catch (final NumberFormatException e) {
            return -1;
        }
    }
    
    private static bhe readColorVec3(final Properties props, final String name) {
        final int col = readColor(props, name);
        if (col < 0) {
            return null;
        }
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        final float redF = red / 255.0f;
        final float greenF = green / 255.0f;
        final float blueF = blue / 255.0f;
        return new bhe((double)redF, (double)greenF, (double)blueF);
    }
    
    private static CustomColormap getCustomColors(final String basePath, final String[] paths, final int width, final int height) {
        for (int i = 0; i < paths.length; ++i) {
            String path = paths[i];
            path = basePath + path;
            final CustomColormap cols = getCustomColors(path, width, height);
            if (cols != null) {
                return cols;
            }
        }
        return null;
    }
    
    public static CustomColormap getCustomColors(final String pathImage, final int width, final int height) {
        try {
            final nf loc = new nf(pathImage);
            if (!Config.hasResource(loc)) {
                return null;
            }
            dbg("Colormap " + pathImage);
            final Properties props = new PropertiesOrdered();
            String pathProps = StrUtils.replaceSuffix(pathImage, ".png", ".properties");
            final nf locProps = new nf(pathProps);
            if (Config.hasResource(locProps)) {
                final InputStream in = Config.getResourceStream(locProps);
                props.load(in);
                in.close();
                dbg("Colormap properties: " + pathProps);
            }
            else {
                ((Hashtable<String, String>)props).put("format", CustomColors.paletteFormatDefault);
                ((Hashtable<String, String>)props).put("source", pathImage);
                pathProps = pathImage;
            }
            final CustomColormap cm = new CustomColormap(props, pathProps, width, height, CustomColors.paletteFormatDefault);
            if (!cm.isValid(pathProps)) {
                return null;
            }
            return cm;
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static void updateUseDefaultGrassFoliageColors() {
        CustomColors.useDefaultGrassFoliageColors = (CustomColors.foliageBirchColors == null && CustomColors.foliagePineColors == null && CustomColors.swampGrassColors == null && CustomColors.swampFoliageColors == null && Config.isSwampColors() && Config.isSmoothBiomes());
    }
    
    public static int getColorMultiplier(final bvp quad, final awt blockState, final amy blockAccess, et blockPos, final RenderEnv renderEnv) {
        final aow block = blockState.u();
        awt bs = renderEnv.getBlockState();
        if (CustomColors.blockColormaps != null) {
            if (!quad.c()) {
                if (block == aox.c) {
                    bs = CustomColors.BLOCK_STATE_DIRT;
                }
                if (block == aox.af) {
                    return -1;
                }
            }
            if (block == aox.cF && renderEnv.getMetadata() >= 8) {
                blockPos = blockPos.b();
                bs = blockAccess.o(blockPos);
            }
            final CustomColormap cm = getBlockColormap(bs);
            if (cm != null) {
                if (Config.isSmoothBiomes() && !cm.isColorConstant()) {
                    return getSmoothColorMultiplier(blockState, blockAccess, blockPos, cm, renderEnv.getColorizerBlockPosM());
                }
                return cm.getColor(blockAccess, blockPos);
            }
        }
        if (!quad.c()) {
            return -1;
        }
        if (block == aox.bx) {
            return getLilypadColorMultiplier(blockAccess, blockPos);
        }
        if (block == aox.af) {
            return getRedstoneColor(renderEnv.getBlockState());
        }
        if (block instanceof aug) {
            return getStemColorMultiplier(block, blockAccess, blockPos, renderEnv);
        }
        if (CustomColors.useDefaultGrassFoliageColors) {
            return -1;
        }
        final int metadata = renderEnv.getMetadata();
        IColorizer colorizer;
        if (block == aox.c || block == aox.H || block == aox.cF) {
            colorizer = CustomColors.COLORIZER_GRASS;
        }
        else if (block == aox.cF) {
            colorizer = CustomColors.COLORIZER_GRASS;
            if (metadata >= 8) {
                blockPos = blockPos.b();
            }
        }
        else if (block == aox.t) {
            switch (metadata & 0x3) {
                case 0: {
                    colorizer = CustomColors.COLORIZER_FOLIAGE;
                    break;
                }
                case 1: {
                    colorizer = CustomColors.COLORIZER_FOLIAGE_PINE;
                    break;
                }
                case 2: {
                    colorizer = CustomColors.COLORIZER_FOLIAGE_BIRCH;
                    break;
                }
                default: {
                    colorizer = CustomColors.COLORIZER_FOLIAGE;
                    break;
                }
            }
        }
        else if (block == aox.u) {
            colorizer = CustomColors.COLORIZER_FOLIAGE;
        }
        else {
            if (block != aox.bn) {
                return -1;
            }
            colorizer = CustomColors.COLORIZER_FOLIAGE;
        }
        if (Config.isSmoothBiomes() && !colorizer.isColorConstant()) {
            return getSmoothColorMultiplier(blockState, blockAccess, blockPos, colorizer, renderEnv.getColorizerBlockPosM());
        }
        return colorizer.getColor(bs, blockAccess, blockPos);
    }
    
    protected static anh getColorBiome(final amy blockAccess, final et blockPos) {
        anh biome = blockAccess.b(blockPos);
        if (biome == anm.h && !Config.isSwampColors()) {
            biome = anm.c;
        }
        return biome;
    }
    
    private static CustomColormap getBlockColormap(final awt blockState) {
        if (CustomColors.blockColormaps == null) {
            return null;
        }
        if (!(blockState instanceof awp)) {
            return null;
        }
        final awp bs = (awp)blockState;
        final int blockId = bs.getBlockId();
        if (blockId < 0 || blockId >= CustomColors.blockColormaps.length) {
            return null;
        }
        final CustomColormap[] cms = CustomColors.blockColormaps[blockId];
        if (cms == null) {
            return null;
        }
        for (int i = 0; i < cms.length; ++i) {
            final CustomColormap cm = cms[i];
            if (cm.matchesBlock(bs)) {
                return cm;
            }
        }
        return null;
    }
    
    private static int getSmoothColorMultiplier(final awt blockState, final amy blockAccess, final et blockPos, final IColorizer colorizer, final BlockPosM blockPosM) {
        int sumRed = 0;
        int sumGreen = 0;
        int sumBlue = 0;
        final int x = blockPos.p();
        final int y = blockPos.q();
        final int z = blockPos.r();
        final BlockPosM posM = blockPosM;
        for (int ix = x - 1; ix <= x + 1; ++ix) {
            for (int iz = z - 1; iz <= z + 1; ++iz) {
                posM.setXyz(ix, y, iz);
                final int col = colorizer.getColor(blockState, blockAccess, posM);
                sumRed += (col >> 16 & 0xFF);
                sumGreen += (col >> 8 & 0xFF);
                sumBlue += (col & 0xFF);
            }
        }
        final int r = sumRed / 9;
        final int g = sumGreen / 9;
        final int b = sumBlue / 9;
        return r << 16 | g << 8 | b;
    }
    
    public static int getFluidColor(final amy blockAccess, final awt blockState, final et blockPos, final RenderEnv renderEnv) {
        final aow block = blockState.u();
        IColorizer colorizer = getBlockColormap(blockState);
        if (colorizer == null && blockState.a() == bcz.h) {
            colorizer = CustomColors.COLORIZER_WATER;
        }
        if (colorizer == null) {
            return getBlockColors().a(blockState, blockAccess, blockPos, 0);
        }
        if (Config.isSmoothBiomes() && !colorizer.isColorConstant()) {
            return getSmoothColorMultiplier(blockState, blockAccess, blockPos, colorizer, renderEnv.getColorizerBlockPosM());
        }
        return colorizer.getColor(blockState, blockAccess, blockPos);
    }
    
    public static bik getBlockColors() {
        return bib.z().al();
    }
    
    public static void updatePortalFX(final btf fx) {
        if (CustomColors.particlePortalColor < 0) {
            return;
        }
        final int col = CustomColors.particlePortalColor;
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        final float redF = red / 255.0f;
        final float greenF = green / 255.0f;
        final float blueF = blue / 255.0f;
        fx.a(redF, greenF, blueF);
    }
    
    public static void updateMyceliumFX(final btf fx) {
        if (CustomColors.myceliumParticleColors == null) {
            return;
        }
        final int col = CustomColors.myceliumParticleColors.getColorRandom();
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        final float redF = red / 255.0f;
        final float greenF = green / 255.0f;
        final float blueF = blue / 255.0f;
        fx.a(redF, greenF, blueF);
    }
    
    private static int getRedstoneColor(final awt blockState) {
        if (CustomColors.redstoneColors == null) {
            return -1;
        }
        final int level = getRedstoneLevel(blockState, 15);
        final int col = CustomColors.redstoneColors.getColor(level);
        return col;
    }
    
    public static void updateReddustFX(final btf fx, final amy blockAccess, final double x, final double y, final double z) {
        if (CustomColors.redstoneColors == null) {
            return;
        }
        final awt state = blockAccess.o(new et(x, y, z));
        final int level = getRedstoneLevel(state, 15);
        final int col = CustomColors.redstoneColors.getColor(level);
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        final float redF = red / 255.0f;
        final float greenF = green / 255.0f;
        final float blueF = blue / 255.0f;
        fx.a(redF, greenF, blueF);
    }
    
    private static int getRedstoneLevel(final awt state, final int def) {
        final aow block = state.u();
        if (!(block instanceof atf)) {
            return def;
        }
        final Object val = state.c((axj)atf.e);
        if (!(val instanceof Integer)) {
            return def;
        }
        final Integer valInt = (Integer)val;
        return valInt;
    }
    
    public static float getXpOrbTimer(final float timer) {
        if (CustomColors.xpOrbTime <= 0) {
            return timer;
        }
        final float kt = 628.0f / CustomColors.xpOrbTime;
        return timer * kt;
    }
    
    public static int getXpOrbColor(final float timer) {
        if (CustomColors.xpOrbColors == null) {
            return -1;
        }
        final int index = (int)Math.round((rk.a(timer) + 1.0f) * (CustomColors.xpOrbColors.getLength() - 1) / 2.0);
        final int col = CustomColors.xpOrbColors.getColor(index);
        return col;
    }
    
    public static int getDurabilityColor(final float dur, final int color) {
        if (CustomColors.durabilityColors == null) {
            return color;
        }
        final int index = (int)(dur * CustomColors.durabilityColors.getLength());
        final int col = CustomColors.durabilityColors.getColor(index);
        return col;
    }
    
    public static void updateWaterFX(final btf fx, final amy blockAccess, final double x, final double y, final double z, final RenderEnv renderEnv) {
        if (CustomColors.waterColors == null && CustomColors.blockColormaps == null && CustomColors.particleWaterColor < 0) {
            return;
        }
        final et blockPos = new et(x, y, z);
        renderEnv.reset(CustomColors.BLOCK_STATE_WATER, blockPos);
        final int col = getFluidColor(blockAccess, CustomColors.BLOCK_STATE_WATER, blockPos, renderEnv);
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        float redF = red / 255.0f;
        float greenF = green / 255.0f;
        float blueF = blue / 255.0f;
        if (CustomColors.particleWaterColor >= 0) {
            final int redDrop = CustomColors.particleWaterColor >> 16 & 0xFF;
            final int greenDrop = CustomColors.particleWaterColor >> 8 & 0xFF;
            final int blueDrop = CustomColors.particleWaterColor & 0xFF;
            redF *= redDrop / 255.0f;
            greenF *= greenDrop / 255.0f;
            blueF *= blueDrop / 255.0f;
        }
        fx.a(redF, greenF, blueF);
    }
    
    private static int getLilypadColorMultiplier(final amy blockAccess, final et blockPos) {
        if (CustomColors.lilyPadColor < 0) {
            return getBlockColors().a(aox.bx.t(), blockAccess, blockPos, 0);
        }
        return CustomColors.lilyPadColor;
    }
    
    private static bhe getFogColorNether(final bhe col) {
        if (CustomColors.fogColorNether == null) {
            return col;
        }
        return CustomColors.fogColorNether;
    }
    
    private static bhe getFogColorEnd(final bhe col) {
        if (CustomColors.fogColorEnd == null) {
            return col;
        }
        return CustomColors.fogColorEnd;
    }
    
    private static bhe getSkyColorEnd(final bhe col) {
        if (CustomColors.skyColorEnd == null) {
            return col;
        }
        return CustomColors.skyColorEnd;
    }
    
    public static bhe getSkyColor(final bhe skyColor3d, final amy blockAccess, final double x, final double y, final double z) {
        if (CustomColors.skyColors == null) {
            return skyColor3d;
        }
        final int col = CustomColors.skyColors.getColorSmooth(blockAccess, x, y, z, 3);
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        float redF = red / 255.0f;
        float greenF = green / 255.0f;
        float blueF = blue / 255.0f;
        final float cRed = (float)skyColor3d.b / 0.5f;
        final float cGreen = (float)skyColor3d.c / 0.66275f;
        final float cBlue = (float)skyColor3d.d;
        redF *= cRed;
        greenF *= cGreen;
        blueF *= cBlue;
        final bhe newCol = CustomColors.skyColorFader.getColor(redF, greenF, blueF);
        return newCol;
    }
    
    private static bhe getFogColor(final bhe fogColor3d, final amy blockAccess, final double x, final double y, final double z) {
        if (CustomColors.fogColors == null) {
            return fogColor3d;
        }
        final int col = CustomColors.fogColors.getColorSmooth(blockAccess, x, y, z, 3);
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        float redF = red / 255.0f;
        float greenF = green / 255.0f;
        float blueF = blue / 255.0f;
        final float cRed = (float)fogColor3d.b / 0.753f;
        final float cGreen = (float)fogColor3d.c / 0.8471f;
        final float cBlue = (float)fogColor3d.d;
        redF *= cRed;
        greenF *= cGreen;
        blueF *= cBlue;
        final bhe newCol = CustomColors.fogColorFader.getColor(redF, greenF, blueF);
        return newCol;
    }
    
    public static bhe getUnderwaterColor(final amy blockAccess, final double x, final double y, final double z) {
        return getUnderFluidColor(blockAccess, x, y, z, CustomColors.underwaterColors, CustomColors.underwaterColorFader);
    }
    
    public static bhe getUnderlavaColor(final amy blockAccess, final double x, final double y, final double z) {
        return getUnderFluidColor(blockAccess, x, y, z, CustomColors.underlavaColors, CustomColors.underlavaColorFader);
    }
    
    public static bhe getUnderFluidColor(final amy blockAccess, final double x, final double y, final double z, final CustomColormap underFluidColors, final CustomColorFader underFluidColorFader) {
        if (underFluidColors == null) {
            return null;
        }
        final int col = underFluidColors.getColorSmooth(blockAccess, x, y, z, 3);
        final int red = col >> 16 & 0xFF;
        final int green = col >> 8 & 0xFF;
        final int blue = col & 0xFF;
        final float redF = red / 255.0f;
        final float greenF = green / 255.0f;
        final float blueF = blue / 255.0f;
        final bhe newCol = underFluidColorFader.getColor(redF, greenF, blueF);
        return newCol;
    }
    
    private static int getStemColorMultiplier(final aow blockStem, final amy blockAccess, final et blockPos, final RenderEnv renderEnv) {
        CustomColormap colors = CustomColors.stemColors;
        if (blockStem == aox.bl && CustomColors.stemPumpkinColors != null) {
            colors = CustomColors.stemPumpkinColors;
        }
        if (blockStem == aox.bm && CustomColors.stemMelonColors != null) {
            colors = CustomColors.stemMelonColors;
        }
        if (colors == null) {
            return -1;
        }
        final int level = renderEnv.getMetadata();
        return colors.getColor(level);
    }
    
    public static boolean updateLightmap(final amu world, final float torchFlickerX, final int[] lmColors, final boolean nightvision, final float partialTicks) {
        if (world == null) {
            return false;
        }
        if (CustomColors.lightMapPacks == null) {
            return false;
        }
        final int dimensionId = world.s.q().a();
        final int lightMapIndex = dimensionId - CustomColors.lightmapMinDimensionId;
        if (lightMapIndex < 0 || lightMapIndex >= CustomColors.lightMapPacks.length) {
            return false;
        }
        final LightMapPack lightMapPack = CustomColors.lightMapPacks[lightMapIndex];
        return lightMapPack != null && lightMapPack.updateLightmap(world, torchFlickerX, lmColors, nightvision, partialTicks);
    }
    
    public static bhe getWorldFogColor(final bhe fogVec, final amu world, final vg renderViewEntity, final float partialTicks) {
        final ayn worldType = world.s.q();
        final bib mc = bib.z();
        if (worldType == ayn.b) {
            return getFogColorNether(fogVec);
        }
        if (worldType == ayn.a) {
            return getFogColor(fogVec, (amy)mc.f, renderViewEntity.p, renderViewEntity.q + 1.0, renderViewEntity.r);
        }
        if (worldType == ayn.c) {
            return getFogColorEnd(fogVec);
        }
        return fogVec;
    }
    
    public static bhe getWorldSkyColor(final bhe skyVec, final amu world, final vg renderViewEntity, final float partialTicks) {
        final ayn worldType = world.s.q();
        final bib mc = bib.z();
        if (worldType == ayn.a) {
            return getSkyColor(skyVec, (amy)mc.f, renderViewEntity.p, renderViewEntity.q + 1.0, renderViewEntity.r);
        }
        if (worldType == ayn.c) {
            return getSkyColorEnd(skyVec);
        }
        return skyVec;
    }
    
    private static int[] readSpawnEggColors(final Properties props, final String fileName, final String prefix, final String logName) {
        final List<Integer> list = new ArrayList<Integer>();
        final Set keys = props.keySet();
        int countColors = 0;
        for (final String key : keys) {
            final String value = props.getProperty(key);
            if (!key.startsWith(prefix)) {
                continue;
            }
            final String name = StrUtils.removePrefix(key, prefix);
            int id = EntityUtils.getEntityIdByName(name);
            if (id < 0) {
                id = EntityUtils.getEntityIdByLocation(new nf(name).toString());
            }
            if (id < 0) {
                warn("Invalid spawn egg name: " + key);
            }
            else {
                final int color = parseColor(value);
                if (color < 0) {
                    warn("Invalid spawn egg color: " + key + " = " + value);
                }
                else {
                    while (list.size() <= id) {
                        list.add(-1);
                    }
                    list.set(id, color);
                    ++countColors;
                }
            }
        }
        if (countColors <= 0) {
            return null;
        }
        dbg(logName + " colors: " + countColors);
        final int[] colors = new int[list.size()];
        for (int i = 0; i < colors.length; ++i) {
            colors[i] = list.get(i);
        }
        return colors;
    }
    
    private static int getSpawnEggColor(final ajv item, final aip itemStack, final int layer, final int color) {
        if (CustomColors.spawnEggPrimaryColors == null && CustomColors.spawnEggSecondaryColors == null) {
            return color;
        }
        final fy nbt = itemStack.p();
        if (nbt == null) {
            return color;
        }
        final fy tag = nbt.p("EntityTag");
        if (tag == null) {
            return color;
        }
        final String loc = tag.l("id");
        final int id = EntityUtils.getEntityIdByLocation(loc);
        final int[] eggColors = (layer == 0) ? CustomColors.spawnEggPrimaryColors : CustomColors.spawnEggSecondaryColors;
        if (eggColors == null) {
            return color;
        }
        if (id < 0 || id >= eggColors.length) {
            return color;
        }
        final int eggColor = eggColors[id];
        if (eggColor < 0) {
            return color;
        }
        return eggColor;
    }
    
    public static int getColorFromItemStack(final aip itemStack, final int layer, final int color) {
        if (itemStack == null) {
            return color;
        }
        final ain item = itemStack.c();
        if (item == null) {
            return color;
        }
        if (item instanceof ajv) {
            return getSpawnEggColor((ajv)item, itemStack, layer, color);
        }
        return color;
    }
    
    private static float[][] readDyeColors(final Properties props, final String fileName, final String prefix, final String logName) {
        final ahs[] dyeValues = ahs.values();
        final Map<String, ahs> mapDyes = new HashMap<String, ahs>();
        for (int i = 0; i < dyeValues.length; ++i) {
            final ahs dye = dyeValues[i];
            mapDyes.put(dye.m(), dye);
        }
        final float[][] colors = new float[dyeValues.length][];
        int countColors = 0;
        final Set keys = props.keySet();
        for (final String key : keys) {
            final String value = props.getProperty(key);
            if (!key.startsWith(prefix)) {
                continue;
            }
            String name = StrUtils.removePrefix(key, prefix);
            if (name.equals("lightBlue")) {
                name = "light_blue";
            }
            final ahs dye2 = mapDyes.get(name);
            final int color = parseColor(value);
            if (dye2 == null || color < 0) {
                warn("Invalid color: " + key + " = " + value);
            }
            else {
                final float[] rgb = { (color >> 16 & 0xFF) / 255.0f, (color >> 8 & 0xFF) / 255.0f, (color & 0xFF) / 255.0f };
                colors[dye2.ordinal()] = rgb;
                ++countColors;
            }
        }
        if (countColors <= 0) {
            return null;
        }
        dbg(logName + " colors: " + countColors);
        return colors;
    }
    
    private static float[] getDyeColors(final ahs dye, final float[][] dyeColors, final float[] colors) {
        if (dyeColors == null) {
            return colors;
        }
        if (dye == null) {
            return colors;
        }
        final float[] customColors = dyeColors[dye.ordinal()];
        if (customColors == null) {
            return colors;
        }
        return customColors;
    }
    
    public static float[] getWolfCollarColors(final ahs dye, final float[] colors) {
        return getDyeColors(dye, CustomColors.wolfCollarColors, colors);
    }
    
    public static float[] getSheepColors(final ahs dye, final float[] colors) {
        return getDyeColors(dye, CustomColors.sheepColors, colors);
    }
    
    private static int[] readTextColors(final Properties props, final String fileName, final String prefix, final String logName) {
        final int[] colors = new int[32];
        Arrays.fill(colors, -1);
        int countColors = 0;
        final Set keys = props.keySet();
        for (final String key : keys) {
            final String value = props.getProperty(key);
            if (!key.startsWith(prefix)) {
                continue;
            }
            final String name = StrUtils.removePrefix(key, prefix);
            final int code = Config.parseInt(name, -1);
            final int color = parseColor(value);
            if (code < 0 || code >= colors.length || color < 0) {
                warn("Invalid color: " + key + " = " + value);
            }
            else {
                colors[code] = color;
                ++countColors;
            }
        }
        if (countColors <= 0) {
            return null;
        }
        dbg(logName + " colors: " + countColors);
        return colors;
    }
    
    public static int getTextColor(final int index, final int color) {
        if (CustomColors.textColors == null) {
            return color;
        }
        if (index < 0 || index >= CustomColors.textColors.length) {
            return color;
        }
        final int customColor = CustomColors.textColors[index];
        if (customColor < 0) {
            return color;
        }
        return customColor;
    }
    
    private static int[] readMapColors(final Properties props, final String fileName, final String prefix, final String logName) {
        final int[] colors = new int[bda.a.length];
        Arrays.fill(colors, -1);
        int countColors = 0;
        final Set keys = props.keySet();
        for (final String key : keys) {
            final String value = props.getProperty(key);
            if (!key.startsWith(prefix)) {
                continue;
            }
            final String name = StrUtils.removePrefix(key, prefix);
            final int index = getMapColorIndex(name);
            final int color = parseColor(value);
            if (index < 0 || index >= colors.length || color < 0) {
                warn("Invalid color: " + key + " = " + value);
            }
            else {
                colors[index] = color;
                ++countColors;
            }
        }
        if (countColors <= 0) {
            return null;
        }
        dbg(logName + " colors: " + countColors);
        return colors;
    }
    
    private static int[] readPotionColors(final Properties props, final String fileName, final String prefix, final String logName) {
        final int[] colors = new int[getMaxPotionId()];
        Arrays.fill(colors, -1);
        int countColors = 0;
        final Set keys = props.keySet();
        for (final String key : keys) {
            final String value = props.getProperty(key);
            if (!key.startsWith(prefix)) {
                continue;
            }
            final String name = key;
            final int index = getPotionId(name);
            final int color = parseColor(value);
            if (index < 0 || index >= colors.length || color < 0) {
                warn("Invalid color: " + key + " = " + value);
            }
            else {
                colors[index] = color;
                ++countColors;
            }
        }
        if (countColors <= 0) {
            return null;
        }
        dbg(logName + " colors: " + countColors);
        return colors;
    }
    
    private static int getMaxPotionId() {
        int maxId = 0;
        final Set<nf> keys = uz.b.c();
        for (final nf rl : keys) {
            final uz potion = (uz)uz.b.c((Object)rl);
            final int id = uz.a(potion);
            if (id > maxId) {
                maxId = id;
            }
        }
        return maxId;
    }
    
    private static int getPotionId(String name) {
        if (name.equals("potion.water")) {
            return 0;
        }
        name = StrUtils.replacePrefix(name, "potion.", "effect.");
        final Set<nf> keys = uz.b.c();
        for (final nf rl : keys) {
            final uz potion = (uz)uz.b.c((Object)rl);
            if (potion.a().equals(name)) {
                return uz.a(potion);
            }
        }
        return -1;
    }
    
    public static int getPotionColor(final uz potion, final int color) {
        int potionId = 0;
        if (potion != null) {
            potionId = uz.a(potion);
        }
        return getPotionColor(potionId, color);
    }
    
    public static int getPotionColor(final int potionId, final int color) {
        if (CustomColors.potionColors == null) {
            return color;
        }
        if (potionId < 0 || potionId >= CustomColors.potionColors.length) {
            return color;
        }
        final int potionColor = CustomColors.potionColors[potionId];
        if (potionColor < 0) {
            return color;
        }
        return potionColor;
    }
    
    private static int getMapColorIndex(final String name) {
        if (name == null) {
            return -1;
        }
        if (name.equals("air")) {
            return bda.c.ad;
        }
        if (name.equals("grass")) {
            return bda.d.ad;
        }
        if (name.equals("sand")) {
            return bda.e.ad;
        }
        if (name.equals("cloth")) {
            return bda.f.ad;
        }
        if (name.equals("tnt")) {
            return bda.g.ad;
        }
        if (name.equals("ice")) {
            return bda.h.ad;
        }
        if (name.equals("iron")) {
            return bda.i.ad;
        }
        if (name.equals("foliage")) {
            return bda.j.ad;
        }
        if (name.equals("clay")) {
            return bda.l.ad;
        }
        if (name.equals("dirt")) {
            return bda.m.ad;
        }
        if (name.equals("stone")) {
            return bda.n.ad;
        }
        if (name.equals("water")) {
            return bda.o.ad;
        }
        if (name.equals("wood")) {
            return bda.p.ad;
        }
        if (name.equals("quartz")) {
            return bda.q.ad;
        }
        if (name.equals("gold")) {
            return bda.G.ad;
        }
        if (name.equals("diamond")) {
            return bda.H.ad;
        }
        if (name.equals("lapis")) {
            return bda.I.ad;
        }
        if (name.equals("emerald")) {
            return bda.J.ad;
        }
        if (name.equals("podzol")) {
            return bda.K.ad;
        }
        if (name.equals("netherrack")) {
            return bda.L.ad;
        }
        if (name.equals("snow") || name.equals("white")) {
            return bda.k.ad;
        }
        if (name.equals("adobe") || name.equals("orange")) {
            return bda.r.ad;
        }
        if (name.equals("magenta")) {
            return bda.s.ad;
        }
        if (name.equals("light_blue") || name.equals("lightBlue")) {
            return bda.t.ad;
        }
        if (name.equals("yellow")) {
            return bda.u.ad;
        }
        if (name.equals("lime")) {
            return bda.v.ad;
        }
        if (name.equals("pink")) {
            return bda.w.ad;
        }
        if (name.equals("gray")) {
            return bda.x.ad;
        }
        if (name.equals("silver")) {
            return bda.y.ad;
        }
        if (name.equals("cyan")) {
            return bda.z.ad;
        }
        if (name.equals("purple")) {
            return bda.A.ad;
        }
        if (name.equals("blue")) {
            return bda.B.ad;
        }
        if (name.equals("brown")) {
            return bda.C.ad;
        }
        if (name.equals("green")) {
            return bda.D.ad;
        }
        if (name.equals("red")) {
            return bda.E.ad;
        }
        if (name.equals("black")) {
            return bda.F.ad;
        }
        return -1;
    }
    
    private static int[] getMapColors() {
        final bda[] mapColors = bda.a;
        final int[] colors = new int[mapColors.length];
        Arrays.fill(colors, -1);
        for (int i = 0; i < mapColors.length && i < colors.length; ++i) {
            final bda mapColor = mapColors[i];
            if (mapColor != null) {
                colors[i] = mapColor.ac;
            }
        }
        return colors;
    }
    
    private static void setMapColors(final int[] colors) {
        if (colors == null) {
            return;
        }
        final bda[] mapColors = bda.a;
        boolean changed = false;
        for (int i = 0; i < mapColors.length && i < colors.length; ++i) {
            final bda mapColor = mapColors[i];
            if (mapColor != null) {
                final int color = colors[i];
                if (color >= 0) {
                    if (mapColor.ac != color) {
                        mapColor.ac = color;
                        changed = true;
                    }
                }
            }
        }
        if (changed) {
            bib.z().N().reloadBannerTextures();
        }
    }
    
    private static void dbg(final String str) {
        Config.dbg("CustomColors: " + str);
    }
    
    private static void warn(final String str) {
        Config.warn("CustomColors: " + str);
    }
    
    public static int getExpBarTextColor(final int color) {
        if (CustomColors.expBarTextColor < 0) {
            return color;
        }
        return CustomColors.expBarTextColor;
    }
    
    public static int getBossTextColor(final int color) {
        if (CustomColors.bossTextColor < 0) {
            return color;
        }
        return CustomColors.bossTextColor;
    }
    
    public static int getSignTextColor(final int color) {
        if (CustomColors.signTextColor < 0) {
            return color;
        }
        return CustomColors.signTextColor;
    }
    
    static {
        CustomColors.paletteFormatDefault = "vanilla";
        CustomColors.waterColors = null;
        CustomColors.foliagePineColors = null;
        CustomColors.foliageBirchColors = null;
        CustomColors.swampFoliageColors = null;
        CustomColors.swampGrassColors = null;
        CustomColors.colorsBlockColormaps = null;
        CustomColors.blockColormaps = null;
        CustomColors.skyColors = null;
        CustomColors.skyColorFader = new CustomColorFader();
        CustomColors.fogColors = null;
        CustomColors.fogColorFader = new CustomColorFader();
        CustomColors.underwaterColors = null;
        CustomColors.underwaterColorFader = new CustomColorFader();
        CustomColors.underlavaColors = null;
        CustomColors.underlavaColorFader = new CustomColorFader();
        CustomColors.lightMapPacks = null;
        CustomColors.lightmapMinDimensionId = 0;
        CustomColors.redstoneColors = null;
        CustomColors.xpOrbColors = null;
        CustomColors.xpOrbTime = -1;
        CustomColors.durabilityColors = null;
        CustomColors.stemColors = null;
        CustomColors.stemMelonColors = null;
        CustomColors.stemPumpkinColors = null;
        CustomColors.myceliumParticleColors = null;
        CustomColors.useDefaultGrassFoliageColors = true;
        CustomColors.particleWaterColor = -1;
        CustomColors.particlePortalColor = -1;
        CustomColors.lilyPadColor = -1;
        CustomColors.expBarTextColor = -1;
        CustomColors.bossTextColor = -1;
        CustomColors.signTextColor = -1;
        CustomColors.fogColorNether = null;
        CustomColors.fogColorEnd = null;
        CustomColors.skyColorEnd = null;
        CustomColors.spawnEggPrimaryColors = null;
        CustomColors.spawnEggSecondaryColors = null;
        CustomColors.wolfCollarColors = null;
        CustomColors.sheepColors = null;
        CustomColors.textColors = null;
        CustomColors.mapColorsOriginal = null;
        CustomColors.potionColors = null;
        BLOCK_STATE_DIRT = aox.d.t();
        BLOCK_STATE_WATER = aox.j.t();
        CustomColors.random = new Random();
        COLORIZER_GRASS = new IColorizer() {
            @Override
            public int getColor(final awt blockState, final amy blockAccess, final et blockPos) {
                final anh biome = CustomColors.getColorBiome(blockAccess, blockPos);
                if (CustomColors.swampGrassColors != null && biome == anm.h) {
                    return CustomColors.swampGrassColors.getColor(biome, blockPos);
                }
                return biome.b(blockPos);
            }
            
            @Override
            public boolean isColorConstant() {
                return false;
            }
        };
        COLORIZER_FOLIAGE = new IColorizer() {
            @Override
            public int getColor(final awt blockState, final amy blockAccess, final et blockPos) {
                final anh biome = CustomColors.getColorBiome(blockAccess, blockPos);
                if (CustomColors.swampFoliageColors != null && biome == anm.h) {
                    return CustomColors.swampFoliageColors.getColor(biome, blockPos);
                }
                return biome.c(blockPos);
            }
            
            @Override
            public boolean isColorConstant() {
                return false;
            }
        };
        COLORIZER_FOLIAGE_PINE = new IColorizer() {
            @Override
            public int getColor(final awt blockState, final amy blockAccess, final et blockPos) {
                if (CustomColors.foliagePineColors != null) {
                    return CustomColors.foliagePineColors.getColor(blockAccess, blockPos);
                }
                return amq.a();
            }
            
            @Override
            public boolean isColorConstant() {
                return CustomColors.foliagePineColors == null;
            }
        };
        COLORIZER_FOLIAGE_BIRCH = new IColorizer() {
            @Override
            public int getColor(final awt blockState, final amy blockAccess, final et blockPos) {
                if (CustomColors.foliageBirchColors != null) {
                    return CustomColors.foliageBirchColors.getColor(blockAccess, blockPos);
                }
                return amq.b();
            }
            
            @Override
            public boolean isColorConstant() {
                return CustomColors.foliageBirchColors == null;
            }
        };
        COLORIZER_WATER = new IColorizer() {
            @Override
            public int getColor(final awt blockState, final amy blockAccess, final et blockPos) {
                final anh biome = CustomColors.getColorBiome(blockAccess, blockPos);
                if (CustomColors.waterColors != null) {
                    return CustomColors.waterColors.getColor(biome, blockPos);
                }
                if (Reflector.ForgeBiome_getWaterColorMultiplier.exists()) {
                    return Reflector.callInt(biome, Reflector.ForgeBiome_getWaterColorMultiplier, new Object[0]);
                }
                return biome.o();
            }
            
            @Override
            public boolean isColorConstant() {
                return false;
            }
        };
    }
    
    public interface IColorizer
    {
        int getColor(final awt p0, final amy p1, final et p2);
        
        boolean isColorConstant();
    }
}
