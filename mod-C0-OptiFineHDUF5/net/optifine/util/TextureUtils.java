// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.util;

import java.util.List;
import java.util.ArrayList;
import java.awt.image.RenderedImage;
import org.lwjgl.BufferUtils;
import java.io.File;
import javax.imageio.stream.ImageInputStream;
import java.util.Iterator;
import javax.imageio.ImageReader;
import javax.imageio.ImageIO;
import java.awt.Dimension;
import java.io.InputStream;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import net.optifine.shaders.MultiTexID;
import java.io.IOException;
import net.optifine.CustomBlockLayers;
import net.optifine.CustomLoadingScreens;
import net.optifine.CustomGuis;
import net.optifine.CustomPanorama;
import net.optifine.SmartLeaves;
import net.optifine.Lang;
import net.optifine.shaders.Shaders;
import net.optifine.entity.model.CustomEntityModels;
import net.optifine.CustomItems;
import net.optifine.RandomEntities;
import net.optifine.CustomColors;
import net.optifine.BetterSnow;
import net.optifine.BetterGrass;
import net.optifine.NaturalTextures;
import net.optifine.TextureAnimations;
import net.optifine.CustomSky;
import java.awt.Graphics2D;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.nio.IntBuffer;

public class TextureUtils
{
    public static final String texGrassTop = "grass_top";
    public static final String texStone = "stone";
    public static final String texDirt = "dirt";
    public static final String texCoarseDirt = "coarse_dirt";
    public static final String texGrassSide = "grass_side";
    public static final String texStoneslabSide = "stone_slab_side";
    public static final String texStoneslabTop = "stone_slab_top";
    public static final String texBedrock = "bedrock";
    public static final String texSand = "sand";
    public static final String texGravel = "gravel";
    public static final String texLogOak = "log_oak";
    public static final String texLogBigOak = "log_big_oak";
    public static final String texLogAcacia = "log_acacia";
    public static final String texLogSpruce = "log_spruce";
    public static final String texLogBirch = "log_birch";
    public static final String texLogJungle = "log_jungle";
    public static final String texLogOakTop = "log_oak_top";
    public static final String texLogBigOakTop = "log_big_oak_top";
    public static final String texLogAcaciaTop = "log_acacia_top";
    public static final String texLogSpruceTop = "log_spruce_top";
    public static final String texLogBirchTop = "log_birch_top";
    public static final String texLogJungleTop = "log_jungle_top";
    public static final String texLeavesOak = "leaves_oak";
    public static final String texLeavesBigOak = "leaves_big_oak";
    public static final String texLeavesAcacia = "leaves_acacia";
    public static final String texLeavesBirch = "leaves_birch";
    public static final String texLeavesSpuce = "leaves_spruce";
    public static final String texLeavesJungle = "leaves_jungle";
    public static final String texGoldOre = "gold_ore";
    public static final String texIronOre = "iron_ore";
    public static final String texCoalOre = "coal_ore";
    public static final String texObsidian = "obsidian";
    public static final String texGrassSideOverlay = "grass_side_overlay";
    public static final String texSnow = "snow";
    public static final String texGrassSideSnowed = "grass_side_snowed";
    public static final String texMyceliumSide = "mycelium_side";
    public static final String texMyceliumTop = "mycelium_top";
    public static final String texDiamondOre = "diamond_ore";
    public static final String texRedstoneOre = "redstone_ore";
    public static final String texLapisOre = "lapis_ore";
    public static final String texCactusSide = "cactus_side";
    public static final String texClay = "clay";
    public static final String texFarmlandWet = "farmland_wet";
    public static final String texFarmlandDry = "farmland_dry";
    public static final String texNetherrack = "netherrack";
    public static final String texSoulSand = "soul_sand";
    public static final String texGlowstone = "glowstone";
    public static final String texLeavesSpruce = "leaves_spruce";
    public static final String texLeavesSpruceOpaque = "leaves_spruce_opaque";
    public static final String texEndStone = "end_stone";
    public static final String texSandstoneTop = "sandstone_top";
    public static final String texSandstoneBottom = "sandstone_bottom";
    public static final String texRedstoneLampOff = "redstone_lamp_off";
    public static final String texRedstoneLampOn = "redstone_lamp_on";
    public static final String texWaterStill = "water_still";
    public static final String texWaterFlow = "water_flow";
    public static final String texLavaStill = "lava_still";
    public static final String texLavaFlow = "lava_flow";
    public static final String texFireLayer0 = "fire_layer_0";
    public static final String texFireLayer1 = "fire_layer_1";
    public static final String texPortal = "portal";
    public static final String texGlass = "glass";
    public static final String texGlassPaneTop = "glass_pane_top";
    public static final String texCompass = "compass";
    public static final String texClock = "clock";
    public static cdq iconGrassTop;
    public static cdq iconGrassSide;
    public static cdq iconGrassSideOverlay;
    public static cdq iconSnow;
    public static cdq iconGrassSideSnowed;
    public static cdq iconMyceliumSide;
    public static cdq iconMyceliumTop;
    public static cdq iconWaterStill;
    public static cdq iconWaterFlow;
    public static cdq iconLavaStill;
    public static cdq iconLavaFlow;
    public static cdq iconPortal;
    public static cdq iconFireLayer0;
    public static cdq iconFireLayer1;
    public static cdq iconGlass;
    public static cdq iconGlassPaneTop;
    public static cdq iconCompass;
    public static cdq iconClock;
    public static final String SPRITE_PREFIX_BLOCKS = "minecraft:blocks/";
    public static final String SPRITE_PREFIX_ITEMS = "minecraft:items/";
    private static IntBuffer staticBuffer;
    
    public static void update() {
        final cdp mapBlocks = getTextureMapBlocks();
        if (mapBlocks == null) {
            return;
        }
        final String prefix = "minecraft:blocks/";
        TextureUtils.iconGrassTop = mapBlocks.getSpriteSafe(prefix + "grass_top");
        TextureUtils.iconGrassSide = mapBlocks.getSpriteSafe(prefix + "grass_side");
        TextureUtils.iconGrassSideOverlay = mapBlocks.getSpriteSafe(prefix + "grass_side_overlay");
        TextureUtils.iconSnow = mapBlocks.getSpriteSafe(prefix + "snow");
        TextureUtils.iconGrassSideSnowed = mapBlocks.getSpriteSafe(prefix + "grass_side_snowed");
        TextureUtils.iconMyceliumSide = mapBlocks.getSpriteSafe(prefix + "mycelium_side");
        TextureUtils.iconMyceliumTop = mapBlocks.getSpriteSafe(prefix + "mycelium_top");
        TextureUtils.iconWaterStill = mapBlocks.getSpriteSafe(prefix + "water_still");
        TextureUtils.iconWaterFlow = mapBlocks.getSpriteSafe(prefix + "water_flow");
        TextureUtils.iconLavaStill = mapBlocks.getSpriteSafe(prefix + "lava_still");
        TextureUtils.iconLavaFlow = mapBlocks.getSpriteSafe(prefix + "lava_flow");
        TextureUtils.iconFireLayer0 = mapBlocks.getSpriteSafe(prefix + "fire_layer_0");
        TextureUtils.iconFireLayer1 = mapBlocks.getSpriteSafe(prefix + "fire_layer_1");
        TextureUtils.iconPortal = mapBlocks.getSpriteSafe(prefix + "portal");
        TextureUtils.iconGlass = mapBlocks.getSpriteSafe(prefix + "glass");
        TextureUtils.iconGlassPaneTop = mapBlocks.getSpriteSafe(prefix + "glass_pane_top");
        final String prefixItems = "minecraft:items/";
        TextureUtils.iconCompass = mapBlocks.getSpriteSafe(prefixItems + "compass");
        TextureUtils.iconClock = mapBlocks.getSpriteSafe(prefixItems + "clock");
    }
    
    public static BufferedImage fixTextureDimensions(final String name, final BufferedImage bi) {
        if (name.startsWith("/mob/zombie") || name.startsWith("/mob/pigzombie")) {
            final int width = bi.getWidth();
            final int height = bi.getHeight();
            if (width == height * 2) {
                final BufferedImage scaledImage = new BufferedImage(width, height * 2, 2);
                final Graphics2D gr = scaledImage.createGraphics();
                gr.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                gr.drawImage(bi, 0, 0, width, height, null);
                return scaledImage;
            }
        }
        return bi;
    }
    
    public static int ceilPowerOfTwo(final int val) {
        int i;
        for (i = 1; i < val; i *= 2) {}
        return i;
    }
    
    public static int getPowerOfTwo(final int val) {
        int i;
        int po2;
        for (i = 1, po2 = 0; i < val; i *= 2, ++po2) {}
        return po2;
    }
    
    public static int twoToPower(final int power) {
        int val = 1;
        for (int i = 0; i < power; ++i) {
            val *= 2;
        }
        return val;
    }
    
    public static cds getTexture(final nf loc) {
        cds tex = Config.getTextureManager().b(loc);
        if (tex != null) {
            return tex;
        }
        if (!Config.hasResource(loc)) {
            return null;
        }
        tex = (cds)new cdm(loc);
        Config.getTextureManager().a(loc, tex);
        return tex;
    }
    
    public static void resourcesReloaded(final cep rm) {
        if (getTextureMapBlocks() == null) {
            return;
        }
        Config.dbg("*** Reloading custom textures ***");
        CustomSky.reset();
        TextureAnimations.reset();
        update();
        NaturalTextures.update();
        BetterGrass.update();
        BetterSnow.update();
        TextureAnimations.update();
        CustomColors.update();
        CustomSky.update();
        RandomEntities.update();
        CustomItems.updateModels();
        CustomEntityModels.update();
        Shaders.resourcesReloaded();
        Lang.resourcesReloaded();
        Config.updateTexturePackClouds();
        SmartLeaves.updateLeavesModels();
        CustomPanorama.update();
        CustomGuis.update();
        cce.update();
        CustomLoadingScreens.update();
        CustomBlockLayers.update();
        Config.getTextureManager().e();
    }
    
    public static cdp getTextureMapBlocks() {
        return bib.z().R();
    }
    
    public static void registerResourceListener() {
        final cep rm = Config.getResourceManager();
        if (rm instanceof cen) {
            final cen rrm = (cen)rm;
            final ceq rl = (ceq)new ceq() {
                public void a(final cep var1) {
                    TextureUtils.resourcesReloaded(var1);
                }
            };
            rrm.a(rl);
        }
        final cdv tto = (cdv)new cdv() {
            public void e() {
                TextureAnimations.updateAnimations();
            }
            
            public void a(final cep var1) throws IOException {
            }
            
            public int b() {
                return 0;
            }
            
            public void b(final boolean p_174936_1, final boolean p_174936_2) {
            }
            
            public void a() {
            }
            
            public MultiTexID getMultiTexID() {
                return null;
            }
        };
        final nf ttol = new nf("optifine/TickableTextures");
        Config.getTextureManager().a(ttol, tto);
    }
    
    public static nf fixResourceLocation(nf loc, final String basePath) {
        if (!loc.b().equals("minecraft")) {
            return loc;
        }
        final String path = loc.a();
        final String pathFixed = fixResourcePath(path, basePath);
        if (pathFixed != path) {
            loc = new nf(loc.b(), pathFixed);
        }
        return loc;
    }
    
    public static String fixResourcePath(String path, String basePath) {
        final String strAssMc = "assets/minecraft/";
        if (path.startsWith(strAssMc)) {
            path = path.substring(strAssMc.length());
            return path;
        }
        if (path.startsWith("./")) {
            path = path.substring(2);
            if (!basePath.endsWith("/")) {
                basePath += "/";
            }
            path = basePath + path;
            return path;
        }
        if (path.startsWith("/~")) {
            path = path.substring(1);
        }
        final String strMcpatcher = "mcpatcher/";
        if (path.startsWith("~/")) {
            path = path.substring(2);
            path = strMcpatcher + path;
            return path;
        }
        if (path.startsWith("/")) {
            path = strMcpatcher + path.substring(1);
            return path;
        }
        return path;
    }
    
    public static String getBasePath(final String path) {
        final int pos = path.lastIndexOf(47);
        if (pos < 0) {
            return "";
        }
        return path.substring(0, pos);
    }
    
    public static void applyAnisotropicLevel() {
        if (GLContext.getCapabilities().GL_EXT_texture_filter_anisotropic) {
            final float maxLevel = GL11.glGetFloat(34047);
            float level = (float)Config.getAnisotropicFilterLevel();
            level = Math.min(level, maxLevel);
            GL11.glTexParameterf(3553, 34046, level);
        }
    }
    
    public static void bindTexture(final int glTexId) {
        bus.i(glTexId);
    }
    
    public static boolean isPowerOfTwo(final int x) {
        final int x2 = rk.c(x);
        return x2 == x;
    }
    
    public static BufferedImage scaleImage(final BufferedImage bi, final int w2) {
        final int w3 = bi.getWidth();
        final int h = bi.getHeight();
        final int h2 = h * w2 / w3;
        final BufferedImage bi2 = new BufferedImage(w2, h2, 2);
        final Graphics2D g2 = bi2.createGraphics();
        Object method = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
        if (w2 < w3 || w2 % w3 != 0) {
            method = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
        }
        g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION, method);
        g2.drawImage(bi, 0, 0, w2, h2, null);
        return bi2;
    }
    
    public static int scaleToGrid(final int size, final int sizeGrid) {
        if (size == sizeGrid) {
            return size;
        }
        int sizeNew;
        for (sizeNew = size / sizeGrid * sizeGrid; sizeNew < size; sizeNew += sizeGrid) {}
        return sizeNew;
    }
    
    public static int scaleToMin(final int size, final int sizeMin) {
        if (size >= sizeMin) {
            return size;
        }
        int sizeNew;
        for (sizeNew = sizeMin / size * size; sizeNew < sizeMin; sizeNew += size) {}
        return sizeNew;
    }
    
    public static Dimension getImageSize(final InputStream in, final String suffix) {
        final Iterator iter = ImageIO.getImageReadersBySuffix(suffix);
        while (iter.hasNext()) {
            final ImageReader reader = iter.next();
            try {
                final ImageInputStream iis = ImageIO.createImageInputStream(in);
                reader.setInput(iis);
                final int width = reader.getWidth(reader.getMinIndex());
                final int height = reader.getHeight(reader.getMinIndex());
                return new Dimension(width, height);
            }
            catch (final IOException e) {
                continue;
            }
            finally {
                reader.dispose();
            }
            break;
        }
        return null;
    }
    
    public static void dbgMipmaps(final cdq textureatlassprite) {
        final int[][] data = textureatlassprite.a(0);
        for (int l = 0; l < data.length; ++l) {
            final int[] ints = data[l];
            if (ints == null) {
                Config.dbg("" + l + ": " + ints);
            }
            else {
                Config.dbg("" + l + ": " + ints.length);
            }
        }
    }
    
    public static void saveGlTexture(final String name, final int textureId, final int mipmapLevels, final int width, final int height) {
        bindTexture(textureId);
        GL11.glPixelStorei(3333, 1);
        GL11.glPixelStorei(3317, 1);
        final File fileBase = new File(name);
        final File dir = fileBase.getParentFile();
        if (dir != null) {
            dir.mkdirs();
        }
        for (int i = 0; i < 16; ++i) {
            final File filePng = new File(name + "_" + i + ".png");
            filePng.delete();
        }
        for (int level = 0; level <= mipmapLevels; ++level) {
            final File filePng = new File(name + "_" + level + ".png");
            final int widthLevel = width >> level;
            final int heightLevel = height >> level;
            final int sizeLevel = widthLevel * heightLevel;
            final IntBuffer buf = BufferUtils.createIntBuffer(sizeLevel);
            final int[] data = new int[sizeLevel];
            GL11.glGetTexImage(3553, level, 32993, 33639, buf);
            buf.get(data);
            final BufferedImage image = new BufferedImage(widthLevel, heightLevel, 2);
            image.setRGB(0, 0, widthLevel, heightLevel, data, 0, widthLevel);
            try {
                ImageIO.write(image, "png", filePng);
                Config.dbg("Exported: " + filePng);
            }
            catch (final Exception e) {
                Config.warn("Error writing: " + filePng);
                Config.warn("" + e.getClass().getName() + ": " + e.getMessage());
            }
        }
    }
    
    public static void generateCustomMipmaps(final cdq tas, final int mipmaps) {
        final int w = tas.c();
        final int h = tas.d();
        if (tas.k() < 1) {
            final List<int[][]> listDatas = new ArrayList<int[][]>();
            final int[][] datas = new int[mipmaps + 1][];
            final int[] data = new int[w * h];
            datas[0] = data;
            listDatas.add(datas);
            tas.a((List)listDatas);
        }
        final List<int[][]> listDatas2 = new ArrayList<int[][]>();
        for (int frameCount = tas.k(), i = 0; i < frameCount; ++i) {
            int[] data2 = getFrameData(tas, i, 0);
            if (data2 == null || data2.length < 1) {
                data2 = new int[w * h];
            }
            if (data2.length != w * h) {
                int dim = (int)Math.round(Math.sqrt(data2.length));
                if (dim * dim != data2.length) {
                    data2 = new int[] { 0 };
                    dim = 1;
                }
                final BufferedImage image = new BufferedImage(dim, dim, 2);
                image.setRGB(0, 0, dim, dim, data2, 0, dim);
                final BufferedImage image2 = scaleImage(image, w);
                final int[] data3 = new int[w * h];
                image2.getRGB(0, 0, w, h, data3, 0, w);
                data2 = data3;
            }
            final int[][] datas2 = new int[mipmaps + 1][];
            datas2[0] = data2;
            listDatas2.add(datas2);
        }
        tas.a((List)listDatas2);
        tas.d(mipmaps);
    }
    
    public static int[] getFrameData(final cdq tas, final int frame, final int level) {
        final List<int[][]> listDatas = tas.getFramesTextureData();
        if (listDatas.size() <= frame) {
            return null;
        }
        final int[][] datas = listDatas.get(frame);
        if (datas == null || datas.length <= level) {
            return null;
        }
        final int[] data = datas[level];
        return data;
    }
    
    public static int getGLMaximumTextureSize() {
        for (int i = 65536; i > 0; i >>= 1) {
            bus.a(32868, 0, 6408, i, i, 0, 6408, 5121, (IntBuffer)null);
            final int err = GL11.glGetError();
            final int width = bus.c(32868, 0, 4096);
            if (width != 0) {
                return i;
            }
        }
        return -1;
    }
    
    static {
        TextureUtils.staticBuffer = bia.f(256);
    }
}
