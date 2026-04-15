// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.io.InputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import org.lwjgl.opengl.GL11;
import java.util.Arrays;
import org.lwjgl.BufferUtils;
import java.util.Map;
import java.nio.IntBuffer;
import java.nio.ByteBuffer;

public class ShadersTex
{
    public static final int initialBufferSize = 1048576;
    public static ByteBuffer byteBuffer;
    public static IntBuffer intBuffer;
    public static int[] intArray;
    public static final int defBaseTexColor = 0;
    public static final int defNormTexColor = -8421377;
    public static final int defSpecTexColor = 0;
    public static Map<Integer, MultiTexID> multiTexMap;
    public static cdp updatingTextureMap;
    public static cdq updatingSprite;
    public static MultiTexID updatingTex;
    public static MultiTexID boundTex;
    public static int updatingPage;
    public static String iconName;
    public static cep resManager;
    static nf resLocation;
    static int imageSize;
    
    public static IntBuffer getIntBuffer(final int size) {
        if (ShadersTex.intBuffer.capacity() < size) {
            final int bufferSize = roundUpPOT(size);
            ShadersTex.byteBuffer = BufferUtils.createByteBuffer(bufferSize * 4);
            ShadersTex.intBuffer = ShadersTex.byteBuffer.asIntBuffer();
        }
        return ShadersTex.intBuffer;
    }
    
    public static int[] getIntArray(final int size) {
        if (ShadersTex.intArray == null) {
            ShadersTex.intArray = new int[1048576];
        }
        if (ShadersTex.intArray.length < size) {
            ShadersTex.intArray = new int[roundUpPOT(size)];
        }
        return ShadersTex.intArray;
    }
    
    public static int roundUpPOT(final int x) {
        int i = x - 1;
        i |= i >> 1;
        i |= i >> 2;
        i |= i >> 4;
        i |= i >> 8;
        i |= i >> 16;
        return i + 1;
    }
    
    public static int log2(int x) {
        int log = 0;
        if ((x & 0xFFFF0000) != 0x0) {
            log += 16;
            x >>= 16;
        }
        if ((x & 0xFF00) != 0x0) {
            log += 8;
            x >>= 8;
        }
        if ((x & 0xF0) != 0x0) {
            log += 4;
            x >>= 4;
        }
        if ((x & 0x6) != 0x0) {
            log += 2;
            x >>= 2;
        }
        if ((x & 0x2) != 0x0) {
            ++log;
        }
        return log;
    }
    
    public static IntBuffer fillIntBuffer(final int size, final int value) {
        final int[] aint = getIntArray(size);
        final IntBuffer intBuf = getIntBuffer(size);
        Arrays.fill(ShadersTex.intArray, 0, size, value);
        ShadersTex.intBuffer.put(ShadersTex.intArray, 0, size);
        return ShadersTex.intBuffer;
    }
    
    public static int[] createAIntImage(final int size) {
        final int[] aint = new int[size * 3];
        Arrays.fill(aint, 0, size, 0);
        Arrays.fill(aint, size, size * 2, -8421377);
        Arrays.fill(aint, size * 2, size * 3, 0);
        return aint;
    }
    
    public static int[] createAIntImage(final int size, final int color) {
        final int[] aint = new int[size * 3];
        Arrays.fill(aint, 0, size, color);
        Arrays.fill(aint, size, size * 2, -8421377);
        Arrays.fill(aint, size * 2, size * 3, 0);
        return aint;
    }
    
    public static MultiTexID getMultiTexID(final cdf tex) {
        MultiTexID multiTex = tex.multiTex;
        if (multiTex == null) {
            final int baseTex = tex.b();
            multiTex = ShadersTex.multiTexMap.get(baseTex);
            if (multiTex == null) {
                multiTex = new MultiTexID(baseTex, GL11.glGenTextures(), GL11.glGenTextures());
                ShadersTex.multiTexMap.put(baseTex, multiTex);
            }
            tex.multiTex = multiTex;
        }
        return multiTex;
    }
    
    public static void deleteTextures(final cdf atex, final int texid) {
        final MultiTexID multiTex = atex.multiTex;
        if (multiTex != null) {
            atex.multiTex = null;
            ShadersTex.multiTexMap.remove(multiTex.base);
            bus.h(multiTex.norm);
            bus.h(multiTex.spec);
            if (multiTex.base != texid) {
                SMCLog.warning("Error : MultiTexID.base mismatch: " + multiTex.base + ", texid: " + texid);
                bus.h(multiTex.base);
            }
        }
    }
    
    public static void bindNSTextures(final int normTex, final int specTex) {
        if (Shaders.isRenderingWorld && bus.getActiveTextureUnit() == 33984) {
            bus.g(33986);
            bus.i(normTex);
            bus.g(33987);
            bus.i(specTex);
            bus.g(33984);
        }
    }
    
    public static void bindNSTextures(final MultiTexID multiTex) {
        bindNSTextures(multiTex.norm, multiTex.spec);
    }
    
    public static void bindTextures(final int baseTex, final int normTex, final int specTex) {
        if (Shaders.isRenderingWorld && bus.getActiveTextureUnit() == 33984) {
            bus.g(33986);
            bus.i(normTex);
            bus.g(33987);
            bus.i(specTex);
            bus.g(33984);
        }
        bus.i(baseTex);
    }
    
    public static void bindTextures(final MultiTexID multiTex) {
        ShadersTex.boundTex = multiTex;
        if (Shaders.isRenderingWorld && bus.getActiveTextureUnit() == 33984) {
            if (Shaders.configNormalMap) {
                bus.g(33986);
                bus.i(multiTex.norm);
            }
            if (Shaders.configSpecularMap) {
                bus.g(33987);
                bus.i(multiTex.spec);
            }
            bus.g(33984);
        }
        bus.i(multiTex.base);
    }
    
    public static void bindTexture(final cds tex) {
        final int texId = tex.b();
        bindTextures(tex.getMultiTexID());
        if (bus.getActiveTextureUnit() == 33984) {
            final int prevSizeX = Shaders.atlasSizeX;
            final int prevSizeY = Shaders.atlasSizeY;
            if (tex instanceof cdp) {
                Shaders.atlasSizeX = ((cdp)tex).atlasWidth;
                Shaders.atlasSizeY = ((cdp)tex).atlasHeight;
            }
            else {
                Shaders.atlasSizeX = 0;
                Shaders.atlasSizeY = 0;
            }
            if (Shaders.atlasSizeX != prevSizeX || Shaders.atlasSizeY != prevSizeY) {
                Shaders.uniform_atlasSize.setValue(Shaders.atlasSizeX, Shaders.atlasSizeY);
            }
        }
    }
    
    public static void bindTextureMapForUpdateAndRender(final cdr tm, final nf resLoc) {
        final cdp tex = (cdp)tm.b(resLoc);
        Shaders.atlasSizeX = tex.atlasWidth;
        Shaders.atlasSizeY = tex.atlasHeight;
        bindTextures(ShadersTex.updatingTex = tex.getMultiTexID());
    }
    
    public static void bindTextures(final int baseTex) {
        final MultiTexID multiTex = ShadersTex.multiTexMap.get(baseTex);
        bindTextures(multiTex);
    }
    
    public static void initDynamicTexture(final int texID, final int width, final int height, final cdg tex) {
        final MultiTexID multiTex = tex.getMultiTexID();
        final int[] aint = tex.e();
        final int size = width * height;
        Arrays.fill(aint, size, size * 2, -8421377);
        Arrays.fill(aint, size * 2, size * 3, 0);
        cdt.a(multiTex.base, width, height);
        cdt.a(false, false);
        cdt.a(false);
        cdt.a(multiTex.norm, width, height);
        cdt.a(false, false);
        cdt.a(false);
        cdt.a(multiTex.spec, width, height);
        cdt.a(false, false);
        cdt.a(false);
        bus.i(multiTex.base);
    }
    
    public static void updateDynamicTexture(final int texID, final int[] src, final int width, final int height, final cdg tex) {
        final MultiTexID multiTex = tex.getMultiTexID();
        bus.i(multiTex.base);
        updateDynTexSubImage1(src, width, height, 0, 0, 0);
        bus.i(multiTex.norm);
        updateDynTexSubImage1(src, width, height, 0, 0, 1);
        bus.i(multiTex.spec);
        updateDynTexSubImage1(src, width, height, 0, 0, 2);
        bus.i(multiTex.base);
    }
    
    public static void updateDynTexSubImage1(final int[] src, final int width, final int height, final int posX, final int posY, final int page) {
        final int size = width * height;
        final IntBuffer intBuf = getIntBuffer(size);
        intBuf.clear();
        final int offset = page * size;
        if (src.length < offset + size) {
            return;
        }
        intBuf.put(src, offset, size).position(0).limit(size);
        GL11.glTexSubImage2D(3553, 0, posX, posY, width, height, 32993, 33639, intBuf);
        intBuf.clear();
    }
    
    public static cds createDefaultTexture() {
        final cdg tex = new cdg(1, 1);
        tex.e()[0] = -1;
        tex.d();
        return (cds)tex;
    }
    
    public static void allocateTextureMap(final int texID, final int mipmapLevels, final int width, final int height, final cdn stitcher, final cdp tex) {
        SMCLog.info("allocateTextureMap " + mipmapLevels + " " + width + " " + height + " ");
        ShadersTex.updatingTextureMap = tex;
        tex.atlasWidth = width;
        tex.atlasHeight = height;
        final MultiTexID multiTex = ShadersTex.updatingTex = getMultiTexID((cdf)tex);
        cdt.a(multiTex.base, mipmapLevels, width, height);
        if (Shaders.configNormalMap) {
            cdt.a(multiTex.norm, mipmapLevels, width, height);
        }
        if (Shaders.configSpecularMap) {
            cdt.a(multiTex.spec, mipmapLevels, width, height);
        }
        bus.i(texID);
    }
    
    public static cdq setSprite(final cdq tas) {
        return ShadersTex.updatingSprite = tas;
    }
    
    public static String setIconName(final String name) {
        return ShadersTex.iconName = name;
    }
    
    public static void uploadTexSubForLoadAtlas(final int[][] data, final int width, final int height, final int xoffset, final int yoffset, final boolean linear, final boolean clamp) {
        cdt.a(data, width, height, xoffset, yoffset, linear, clamp);
        final boolean border = false;
        if (Shaders.configNormalMap) {
            final int[][] aaint = readImageAndMipmaps(ShadersTex.iconName + "_n", width, height, data.length, border, -8421377);
            bus.i(ShadersTex.updatingTex.norm);
            cdt.a(aaint, width, height, xoffset, yoffset, linear, clamp);
        }
        if (Shaders.configSpecularMap) {
            final int[][] aaint = readImageAndMipmaps(ShadersTex.iconName + "_s", width, height, data.length, border, 0);
            bus.i(ShadersTex.updatingTex.spec);
            cdt.a(aaint, width, height, xoffset, yoffset, linear, clamp);
        }
        bus.i(ShadersTex.updatingTex.base);
    }
    
    public static int[][] readImageAndMipmaps(final String name, final int width, final int height, final int numLevels, final boolean border, final int defColor) {
        int[][] aaint = new int[numLevels][];
        final int[] aint = aaint[0] = new int[width * height];
        boolean goodImage = false;
        final BufferedImage image = readImage(ShadersTex.updatingTextureMap.completeResourceLocation(new nf(name)));
        if (image != null) {
            final int imageWidth = image.getWidth();
            final int imageHeight = image.getHeight();
            if (imageWidth + (border ? 16 : 0) == width) {
                goodImage = true;
                image.getRGB(0, 0, imageWidth, imageWidth, aint, 0, imageWidth);
            }
        }
        if (!goodImage) {
            Arrays.fill(aint, defColor);
        }
        bus.i(ShadersTex.updatingTex.spec);
        aaint = genMipmapsSimple(aaint.length - 1, width, aaint);
        return aaint;
    }
    
    public static BufferedImage readImage(final nf resLoc) {
        try {
            if (!Config.hasResource(resLoc)) {
                return null;
            }
            final InputStream istr = Config.getResourceStream(resLoc);
            if (istr == null) {
                return null;
            }
            final BufferedImage image = ImageIO.read(istr);
            istr.close();
            return image;
        }
        catch (final IOException e) {
            return null;
        }
    }
    
    public static int[][] genMipmapsSimple(final int maxLevel, final int width, final int[][] data) {
        for (int level = 1; level <= maxLevel; ++level) {
            if (data[level] == null) {
                final int cw = width >> level;
                final int pw = cw * 2;
                final int[] aintp = data[level - 1];
                final int n = level;
                final int[] array = new int[cw * cw];
                data[n] = array;
                final int[] aintc = array;
                for (int y = 0; y < cw; ++y) {
                    for (int x = 0; x < cw; ++x) {
                        final int ppos = y * 2 * pw + x * 2;
                        aintc[y * cw + x] = blend4Simple(aintp[ppos], aintp[ppos + 1], aintp[ppos + pw], aintp[ppos + pw + 1]);
                    }
                }
            }
        }
        return data;
    }
    
    public static void uploadTexSub(final int[][] data, final int width, final int height, final int xoffset, final int yoffset, final boolean linear, final boolean clamp) {
        cdt.a(data, width, height, xoffset, yoffset, linear, clamp);
        if (Shaders.configNormalMap || Shaders.configSpecularMap) {
            if (Shaders.configNormalMap) {
                bus.i(ShadersTex.updatingTex.norm);
                uploadTexSub1(data, width, height, xoffset, yoffset, 1);
            }
            if (Shaders.configSpecularMap) {
                bus.i(ShadersTex.updatingTex.spec);
                uploadTexSub1(data, width, height, xoffset, yoffset, 2);
            }
            bus.i(ShadersTex.updatingTex.base);
        }
    }
    
    public static void uploadTexSub1(final int[][] src, final int width, final int height, final int posX, final int posY, final int page) {
        final int size = width * height;
        final IntBuffer intBuf = getIntBuffer(size);
        for (int numLevel = src.length, level = 0, lw = width, lh = height, px = posX, py = posY; lw > 0 && lh > 0 && level < numLevel; lw >>= 1, lh >>= 1, px >>= 1, py >>= 1, ++level) {
            final int lsize = lw * lh;
            final int[] aint = src[level];
            intBuf.clear();
            if (aint.length >= lsize * (page + 1)) {
                intBuf.put(aint, lsize * page, lsize).position(0).limit(lsize);
                GL11.glTexSubImage2D(3553, level, px, py, lw, lh, 32993, 33639, intBuf);
            }
        }
        intBuf.clear();
    }
    
    public static int blend4Alpha(final int c0, final int c1, final int c2, final int c3) {
        int a0 = c0 >>> 24 & 0xFF;
        int a2 = c1 >>> 24 & 0xFF;
        int a3 = c2 >>> 24 & 0xFF;
        int a4 = c3 >>> 24 & 0xFF;
        final int as = a0 + a2 + a3 + a4;
        final int an = (as + 2) / 4;
        int dv;
        if (as != 0) {
            dv = as;
        }
        else {
            dv = 4;
            a3 = (a4 = (a2 = (a0 = 1)));
        }
        final int frac = (dv + 1) / 2;
        final int color = an << 24 | ((c0 >>> 16 & 0xFF) * a0 + (c1 >>> 16 & 0xFF) * a2 + (c2 >>> 16 & 0xFF) * a3 + (c3 >>> 16 & 0xFF) * a4 + frac) / dv << 16 | ((c0 >>> 8 & 0xFF) * a0 + (c1 >>> 8 & 0xFF) * a2 + (c2 >>> 8 & 0xFF) * a3 + (c3 >>> 8 & 0xFF) * a4 + frac) / dv << 8 | ((c0 >>> 0 & 0xFF) * a0 + (c1 >>> 0 & 0xFF) * a2 + (c2 >>> 0 & 0xFF) * a3 + (c3 >>> 0 & 0xFF) * a4 + frac) / dv << 0;
        return color;
    }
    
    public static int blend4Simple(final int c0, final int c1, final int c2, final int c3) {
        final int color = ((c0 >>> 24 & 0xFF) + (c1 >>> 24 & 0xFF) + (c2 >>> 24 & 0xFF) + (c3 >>> 24 & 0xFF) + 2) / 4 << 24 | ((c0 >>> 16 & 0xFF) + (c1 >>> 16 & 0xFF) + (c2 >>> 16 & 0xFF) + (c3 >>> 16 & 0xFF) + 2) / 4 << 16 | ((c0 >>> 8 & 0xFF) + (c1 >>> 8 & 0xFF) + (c2 >>> 8 & 0xFF) + (c3 >>> 8 & 0xFF) + 2) / 4 << 8 | ((c0 >>> 0 & 0xFF) + (c1 >>> 0 & 0xFF) + (c2 >>> 0 & 0xFF) + (c3 >>> 0 & 0xFF) + 2) / 4 << 0;
        return color;
    }
    
    public static void genMipmapAlpha(final int[] aint, final int offset, final int width, final int height) {
        final int minwh = Math.min(width, height);
        int w2 = width;
        int w3 = width;
        int h2 = height;
        int h3 = height;
        int o2 = offset;
        int o3 = offset;
        o2 = offset;
        w2 = width;
        h2 = height;
        o3 = 0;
        w3 = 0;
        h3 = 0;
        int level = 0;
        while (w2 > 1 && h2 > 1) {
            o3 = o2 + w2 * h2;
            w3 = w2 / 2;
            h3 = h2 / 2;
            for (int y = 0; y < h3; ++y) {
                final int p1 = o3 + y * w3;
                final int p2 = o2 + y * 2 * w2;
                for (int x = 0; x < w3; ++x) {
                    aint[p1 + x] = blend4Alpha(aint[p2 + x * 2], aint[p2 + (x * 2 + 1)], aint[p2 + w2 + x * 2], aint[p2 + w2 + (x * 2 + 1)]);
                }
            }
            ++level;
            w2 = w3;
            h2 = h3;
            o2 = o3;
        }
        while (level > 0) {
            --level;
            w2 = width >> level;
            h2 = height >> level;
            int p3;
            o2 = (p3 = o3 - w2 * h2);
            for (int y2 = 0; y2 < h2; ++y2) {
                for (int x2 = 0; x2 < w2; ++x2) {
                    if (aint[p3] == 0) {
                        aint[p3] = (aint[o3 + y2 / 2 * w3 + x2 / 2] & 0xFFFFFF);
                    }
                    ++p3;
                }
            }
            o3 = o2;
            w3 = w2;
            h3 = h2;
        }
    }
    
    public static void genMipmapSimple(final int[] aint, final int offset, final int width, final int height) {
        final int minwh = Math.min(width, height);
        int w2 = width;
        int w3 = width;
        int h2 = height;
        int h3 = height;
        int o2 = offset;
        int o3 = offset;
        o2 = offset;
        w2 = width;
        h2 = height;
        o3 = 0;
        w3 = 0;
        h3 = 0;
        int level = 0;
        while (w2 > 1 && h2 > 1) {
            o3 = o2 + w2 * h2;
            w3 = w2 / 2;
            h3 = h2 / 2;
            for (int y = 0; y < h3; ++y) {
                final int p1 = o3 + y * w3;
                final int p2 = o2 + y * 2 * w2;
                for (int x = 0; x < w3; ++x) {
                    aint[p1 + x] = blend4Simple(aint[p2 + x * 2], aint[p2 + (x * 2 + 1)], aint[p2 + w2 + x * 2], aint[p2 + w2 + (x * 2 + 1)]);
                }
            }
            ++level;
            w2 = w3;
            h2 = h3;
            o2 = o3;
        }
        while (level > 0) {
            --level;
            w2 = width >> level;
            h2 = height >> level;
            int p3;
            o2 = (p3 = o3 - w2 * h2);
            for (int y2 = 0; y2 < h2; ++y2) {
                for (int x2 = 0; x2 < w2; ++x2) {
                    if (aint[p3] == 0) {
                        aint[p3] = (aint[o3 + y2 / 2 * w3 + x2 / 2] & 0xFFFFFF);
                    }
                    ++p3;
                }
            }
            o3 = o2;
            w3 = w2;
            h3 = h2;
        }
    }
    
    public static boolean isSemiTransparent(final int[] aint, final int width, final int height) {
        final int size = width * height;
        if (aint[0] >>> 24 == 255 && aint[size - 1] == 0) {
            return true;
        }
        for (int i = 0; i < size; ++i) {
            final int alpha = aint[i] >>> 24;
            if (alpha != 0 && alpha != 255) {
                return true;
            }
        }
        return false;
    }
    
    public static void updateSubTex1(final int[] src, final int width, final int height, final int posX, final int posY) {
        int level = 0;
        for (int cw = width, ch = height, cx = posX, cy = posY; cw > 0 && ch > 0; cw /= 2, ch /= 2, cx /= 2, cy /= 2) {
            GL11.glCopyTexSubImage2D(3553, level, cx, cy, 0, 0, cw, ch);
            ++level;
        }
    }
    
    public static void setupTexture(final MultiTexID multiTex, final int[] src, final int width, final int height, final boolean linear, final boolean clamp) {
        final int mmfilter = linear ? 9729 : 9728;
        final int wraptype = clamp ? 33071 : 10497;
        final int size = width * height;
        final IntBuffer intBuf = getIntBuffer(size);
        intBuf.clear();
        intBuf.put(src, 0, size).position(0).limit(size);
        bus.i(multiTex.base);
        GL11.glTexImage2D(3553, 0, 6408, width, height, 0, 32993, 33639, intBuf);
        GL11.glTexParameteri(3553, 10241, mmfilter);
        GL11.glTexParameteri(3553, 10240, mmfilter);
        GL11.glTexParameteri(3553, 10242, wraptype);
        GL11.glTexParameteri(3553, 10243, wraptype);
        intBuf.put(src, size, size).position(0).limit(size);
        bus.i(multiTex.norm);
        GL11.glTexImage2D(3553, 0, 6408, width, height, 0, 32993, 33639, intBuf);
        GL11.glTexParameteri(3553, 10241, mmfilter);
        GL11.glTexParameteri(3553, 10240, mmfilter);
        GL11.glTexParameteri(3553, 10242, wraptype);
        GL11.glTexParameteri(3553, 10243, wraptype);
        intBuf.put(src, size * 2, size).position(0).limit(size);
        bus.i(multiTex.spec);
        GL11.glTexImage2D(3553, 0, 6408, width, height, 0, 32993, 33639, intBuf);
        GL11.glTexParameteri(3553, 10241, mmfilter);
        GL11.glTexParameteri(3553, 10240, mmfilter);
        GL11.glTexParameteri(3553, 10242, wraptype);
        GL11.glTexParameteri(3553, 10243, wraptype);
        bus.i(multiTex.base);
    }
    
    public static void updateSubImage(final MultiTexID multiTex, final int[] src, final int width, final int height, final int posX, final int posY, final boolean linear, final boolean clamp) {
        final int size = width * height;
        final IntBuffer intBuf = getIntBuffer(size);
        intBuf.clear();
        intBuf.put(src, 0, size);
        intBuf.position(0).limit(size);
        bus.i(multiTex.base);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexSubImage2D(3553, 0, posX, posY, width, height, 32993, 33639, intBuf);
        if (src.length == size * 3) {
            intBuf.clear();
            intBuf.put(src, size, size).position(0);
            intBuf.position(0).limit(size);
        }
        bus.i(multiTex.norm);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexSubImage2D(3553, 0, posX, posY, width, height, 32993, 33639, intBuf);
        if (src.length == size * 3) {
            intBuf.clear();
            intBuf.put(src, size * 2, size);
            intBuf.position(0).limit(size);
        }
        bus.i(multiTex.spec);
        GL11.glTexParameteri(3553, 10241, 9728);
        GL11.glTexParameteri(3553, 10240, 9728);
        GL11.glTexParameteri(3553, 10242, 10497);
        GL11.glTexParameteri(3553, 10243, 10497);
        GL11.glTexSubImage2D(3553, 0, posX, posY, width, height, 32993, 33639, intBuf);
        bus.g(33984);
    }
    
    public static nf getNSMapLocation(final nf location, final String mapName) {
        if (location == null) {
            return null;
        }
        final String basename = location.a();
        final String[] basenameParts = basename.split(".png");
        final String basenameNoFileType = basenameParts[0];
        return new nf(location.b(), basenameNoFileType + "_" + mapName + ".png");
    }
    
    public static void loadNSMap(final cep manager, final nf location, final int width, final int height, final int[] aint) {
        if (Shaders.configNormalMap) {
            loadNSMap1(manager, getNSMapLocation(location, "n"), width, height, aint, width * height, -8421377);
        }
        if (Shaders.configSpecularMap) {
            loadNSMap1(manager, getNSMapLocation(location, "s"), width, height, aint, width * height * 2, 0);
        }
    }
    
    private static void loadNSMap1(final cep manager, final nf location, final int width, final int height, final int[] aint, final int offset, final int defaultColor) {
        if (loadNSMapFile(manager, location, width, height, aint, offset)) {
            return;
        }
        Arrays.fill(aint, offset, offset + width * height, defaultColor);
    }
    
    private static boolean loadNSMapFile(final cep manager, final nf location, final int width, final int height, final int[] aint, final int offset) {
        if (location == null) {
            return false;
        }
        try {
            final ceo res = manager.a(location);
            final BufferedImage bufferedimage = ImageIO.read(res.b());
            if (bufferedimage == null) {
                return false;
            }
            if (bufferedimage.getWidth() != width || bufferedimage.getHeight() != height) {
                return false;
            }
            bufferedimage.getRGB(0, 0, width, height, aint, offset, width);
            return true;
        }
        catch (final IOException ex) {
            return false;
        }
    }
    
    public static int loadSimpleTexture(final int textureID, final BufferedImage bufferedimage, final boolean linear, final boolean clamp, final cep resourceManager, final nf location, final MultiTexID multiTex) {
        final int width = bufferedimage.getWidth();
        final int height = bufferedimage.getHeight();
        final int size = width * height;
        final int[] aint = getIntArray(size * 3);
        bufferedimage.getRGB(0, 0, width, height, aint, 0, width);
        loadNSMap(resourceManager, location, width, height, aint);
        setupTexture(multiTex, aint, width, height, linear, clamp);
        return textureID;
    }
    
    public static void mergeImage(final int[] aint, final int dstoff, final int srcoff, final int size) {
    }
    
    public static int blendColor(final int color1, final int color2, final int factor1) {
        final int factor2 = 255 - factor1;
        return ((color1 >>> 24 & 0xFF) * factor1 + (color2 >>> 24 & 0xFF) * factor2) / 255 << 24 | ((color1 >>> 16 & 0xFF) * factor1 + (color2 >>> 16 & 0xFF) * factor2) / 255 << 16 | ((color1 >>> 8 & 0xFF) * factor1 + (color2 >>> 8 & 0xFF) * factor2) / 255 << 8 | ((color1 >>> 0 & 0xFF) * factor1 + (color2 >>> 0 & 0xFF) * factor2) / 255 << 0;
    }
    
    public static void loadLayeredTexture(final cdk tex, final cep manager, final List list) {
        int width = 0;
        int height = 0;
        int size = 0;
        int[] image = null;
        for (final String s : list) {
            if (s != null) {
                try {
                    final nf location = new nf(s);
                    final InputStream inputstream = manager.a(location).b();
                    final BufferedImage bufimg = ImageIO.read(inputstream);
                    if (size == 0) {
                        width = bufimg.getWidth();
                        height = bufimg.getHeight();
                        size = width * height;
                        image = createAIntImage(size, 0);
                    }
                    final int[] aint = getIntArray(size * 3);
                    bufimg.getRGB(0, 0, width, height, aint, 0, width);
                    loadNSMap(manager, location, width, height, aint);
                    for (int i = 0; i < size; ++i) {
                        final int alpha = aint[i] >>> 24 & 0xFF;
                        image[size * 0 + i] = blendColor(aint[size * 0 + i], image[size * 0 + i], alpha);
                        image[size * 1 + i] = blendColor(aint[size * 1 + i], image[size * 1 + i], alpha);
                        image[size * 2 + i] = blendColor(aint[size * 2 + i], image[size * 2 + i], alpha);
                    }
                }
                catch (final IOException ex) {
                    ex.printStackTrace();
                }
            }
        }
        setupTexture(tex.getMultiTexID(), image, width, height, false, false);
    }
    
    public static void updateTextureMinMagFilter() {
        final cdr texman = bib.z().N();
        final cds texObj = texman.b(cdp.g);
        if (texObj != null) {
            final MultiTexID multiTex = texObj.getMultiTexID();
            bus.i(multiTex.base);
            GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilB]);
            GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilB]);
            bus.i(multiTex.norm);
            GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilN]);
            GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilN]);
            bus.i(multiTex.spec);
            GL11.glTexParameteri(3553, 10241, Shaders.texMinFilValue[Shaders.configTexMinFilS]);
            GL11.glTexParameteri(3553, 10240, Shaders.texMagFilValue[Shaders.configTexMagFilS]);
            bus.i(0);
        }
    }
    
    public static ceo loadResource(final cep manager, final nf location) throws IOException {
        ShadersTex.resManager = manager;
        ShadersTex.resLocation = location;
        return manager.a(location);
    }
    
    public static int[] loadAtlasSprite(final BufferedImage bufferedimage, final int startX, final int startY, final int w, final int h, final int[] aint, final int offset, final int scansize) {
        ShadersTex.imageSize = w * h;
        bufferedimage.getRGB(startX, startY, w, h, aint, offset, scansize);
        loadNSMap(ShadersTex.resManager, ShadersTex.resLocation, w, h, aint);
        return aint;
    }
    
    public static int[][] getFrameTexData(final int[][] src, final int width, final int height, final int frameIndex) {
        final int numLevel = src.length;
        final int[][] dst = new int[numLevel][];
        for (int level = 0; level < numLevel; ++level) {
            final int[] sr1 = src[level];
            if (sr1 != null) {
                final int frameSize = (width >> level) * (height >> level);
                final int[] ds1 = new int[frameSize * 3];
                dst[level] = ds1;
                final int srcSize = sr1.length / 3;
                int srcPos = frameSize * frameIndex;
                int dstPos = 0;
                System.arraycopy(sr1, srcPos, ds1, dstPos, frameSize);
                srcPos += srcSize;
                dstPos += frameSize;
                System.arraycopy(sr1, srcPos, ds1, dstPos, frameSize);
                srcPos += srcSize;
                dstPos += frameSize;
                System.arraycopy(sr1, srcPos, ds1, dstPos, frameSize);
            }
        }
        return dst;
    }
    
    public static int[][] prepareAF(final cdq tas, final int[][] src, final int width, final int height) {
        final boolean skip = true;
        return src;
    }
    
    public static void fixTransparentColor(final cdq tas, final int[] aint) {
    }
    
    static {
        ShadersTex.byteBuffer = BufferUtils.createByteBuffer(4194304);
        ShadersTex.intBuffer = ShadersTex.byteBuffer.asIntBuffer();
        ShadersTex.intArray = new int[1048576];
        ShadersTex.multiTexMap = new HashMap<Integer, MultiTexID>();
        ShadersTex.updatingTextureMap = null;
        ShadersTex.updatingSprite = null;
        ShadersTex.updatingTex = null;
        ShadersTex.boundTex = null;
        ShadersTex.updatingPage = 0;
        ShadersTex.iconName = null;
        ShadersTex.resManager = null;
        ShadersTex.resLocation = null;
        ShadersTex.imageSize = 0;
    }
}
