// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.modcompat;

import net.minecraft.util.math.MathHelper;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import com.rwtema.extrautils2.utils.datastructures.IntPair;
import java.util.Map;
import net.minecraft.util.ResourceLocation;

public class XUTConTextureMagicWood extends XUTConTextureBase
{
    static int[][] offsets;
    
    protected XUTConTextureMagicWood(final ResourceLocation baseTexture, final String spriteName) {
        super(baseTexture, spriteName);
    }
    
    protected XUTConTextureMagicWood(final String baseTextureLocation, final String spriteName) {
        super(baseTextureLocation, spriteName);
    }
    
    private boolean[][] orwise(final boolean[][] a, final boolean[][] b) {
        for (int i = 0; i < a.length; ++i) {
            for (int j = 0; j < a[i].length; ++j) {
                final boolean[] array = a[i];
                final int n = j;
                array[n] |= b[i][j];
            }
        }
        return a;
    }
    
    private boolean[][] mult(final boolean[][] a, final boolean[][] b) {
        for (int i = 0; i < a.length; ++i) {
            for (int j = 0; j < a[i].length; ++j) {
                final boolean[] array = a[i];
                final int n = j;
                array[n] &= b[i][j];
            }
        }
        return a;
    }
    
    private boolean[][] multI(final boolean[][] a, final boolean[][] b) {
        for (int i = 0; i < a.length; ++i) {
            for (int j = 0; j < a[i].length; ++j) {
                final boolean[] array = a[i];
                final int n = j;
                array[n] &= !b[i][j];
            }
        }
        return a;
    }
    
    private boolean[][] expand(final boolean[][] base, final int n) {
        boolean[][] output = this.expand(base);
        for (int i = 0; i < n - 1; ++i) {
            output = this.expand(output);
        }
        return output;
    }
    
    private boolean[][] contract(final boolean[][] base, final int n) {
        boolean[][] output = this.contract(base);
        for (int i = 0; i < n - 1; ++i) {
            output = this.contract(output);
        }
        return output;
    }
    
    @Override
    protected void preProcess(final int[] datum, final Map<IntPair, Integer> valueOverride, final Map<IntPair, Integer> colorOverride) {
        final int w = this.field_130223_c;
        final int h = this.field_130224_d;
        final int[][] pixels = new int[w][h];
        final boolean[][] base = new boolean[w][h];
        int mean = 0;
        int div = 0;
        for (int x = 0; x < w; ++x) {
            for (int y = 0; y < h; ++y) {
                final int c = datum[this.coord(x, y)];
                pixels[x][y] = ColorHelper.brightness(c);
                final boolean nottrans = c != 0 && ColorHelper.getA(c) > 64;
                if (nottrans) {
                    base[x][y] = true;
                    mean += pixels[x][y];
                    ++div;
                }
            }
        }
        if (div == 0) {
            div = 1;
        }
        mean = mean / div * 2 / 4;
        int n;
        if (w >= 256) {
            n = 5;
        }
        else if (w >= 128) {
            n = 4;
        }
        else if (w >= 64) {
            n = 3;
        }
        else if (w >= 32) {
            n = 2;
        }
        else {
            n = 1;
        }
        final boolean[][] baseSilhouette = this.contract(base, n);
        final boolean[][] interior1 = this.contract(baseSilhouette, n);
        final boolean[][] baseCorners = this.multI(this.mult(this.expand(this.getCorners(baseSilhouette), n), baseSilhouette), interior1);
        final boolean[][] baseCornersShift = this.orwise(this.orwise(this.shift(baseCorners, 0, -1), this.shift(baseCorners, -1, 0)), this.shift(baseCorners, -1, -1));
        final boolean[][] interior2 = this.contract(interior1, 2 * n);
        final boolean[][] interior3 = this.contract(interior2, n);
        final boolean[][] interior4 = this.contract(interior3, n);
        final boolean[][] interiorCorners = this.multI(this.mult(this.expand(this.getCorners(interior2), n), interior2), interior3);
        final boolean[][] interiorCornersShift = this.orwise(this.orwise(this.shift(interiorCorners, -1, 0), this.shift(interiorCorners, 0, -1)), this.shift(interiorCorners, -1, -1));
        final int trans = 0;
        final int gold = -398001;
        final int gold_highlight = -117;
        final int wood = -6455217;
        final int darkwood = -10071758;
        final int[][] outpixels = new int[w][h];
        for (int x2 = 0; x2 < w; ++x2) {
            for (int y2 = 0; y2 < h; ++y2) {
                if (!baseSilhouette[x2][y2]) {
                    if (base[x2][y2]) {
                        outpixels[x2][y2] = XUTConTextureBase.multPixel(darkwood, pixels[x2][y2] / 2);
                    }
                    else {
                        outpixels[x2][y2] = trans;
                    }
                }
                else if (!interior1[x2][y2]) {
                    if (baseCorners[x2][y2]) {
                        if (baseCornersShift[x2][y2]) {
                            outpixels[x2][y2] = XUTConTextureBase.multPixel(gold, Math.max(pixels[x2][y2], mean));
                        }
                        else {
                            outpixels[x2][y2] = XUTConTextureBase.multPixel(gold_highlight, Math.max(pixels[x2][y2], mean) + 5);
                        }
                    }
                    else {
                        outpixels[x2][y2] = XUTConTextureBase.multPixel(darkwood, pixels[x2][y2]);
                    }
                }
                else if (!interior2[x2][y2] || interior3[x2][y2]) {
                    if (interior3[x2][y2] && !interior4[x2][y2]) {
                        outpixels[x2][y2] = XUTConTextureBase.multPixel(wood, pixels[x2][y2] * 3 / 4);
                    }
                    else {
                        outpixels[x2][y2] = XUTConTextureBase.multPixel(wood, pixels[x2][y2]);
                    }
                }
                else if (interiorCorners[x2][y2]) {
                    if (interiorCornersShift[x2][y2]) {
                        outpixels[x2][y2] = XUTConTextureBase.multPixel(gold, Math.max(pixels[x2][y2], mean));
                    }
                    else {
                        outpixels[x2][y2] = XUTConTextureBase.multPixel(gold_highlight, Math.max(pixels[x2][y2], mean) + 5);
                    }
                }
                else {
                    outpixels[x2][y2] = XUTConTextureBase.multPixel(darkwood, pixels[x2][y2]);
                }
                valueOverride.put(IntPair.of(x2, y2), outpixels[x2][y2]);
            }
        }
    }
    
    private int clamp(final int i) {
        return MathHelper.func_76125_a(i, 0, 255);
    }
    
    public boolean get(final boolean[][] img, final int x, final int y) {
        return x >= 0 && y >= 0 && x < img.length && y < img[x].length && img[x][y];
    }
    
    public boolean[][] shift(final boolean[][] img, final int dx, final int dy) {
        final int w = img.length;
        final boolean[][] img2 = new boolean[w][w];
        for (int x = Math.max(-dx, 0); x < Math.min(w, w + dx); ++x) {
            System.arraycopy(img[x + dx], Math.max(-dy, 0) + dy, img2[x], Math.max(-dy, 0), Math.min(w, w + dy) - Math.max(-dy, 0));
        }
        return img2;
    }
    
    public boolean[][] getCorners(final boolean[][] img) {
        final int w = img.length;
        final boolean[][] img2 = new boolean[w][w];
        for (int x = 0; x < w; ++x) {
            for (int y = 0; y < w; ++y) {
                if (img[x][y]) {
                    int an = -1;
                    int n = 0;
                    for (final int[] offset : XUTConTextureMagicWood.offsets) {
                        if (this.get(img, x + offset[0], y + offset[1])) {
                            if (an == -1) {
                                an = n;
                            }
                            n = 0;
                        }
                        else if (++n == 5) {
                            break;
                        }
                    }
                    if (an != -1) {
                        n += an;
                    }
                    if (n >= 5) {
                        img2[x][y] = true;
                    }
                }
            }
        }
        return img2;
    }
    
    public boolean[][] contract(final boolean[][] img) {
        final int w = img.length;
        final boolean[][] img2 = new boolean[w][w];
        for (int x = 0; x < w; ++x) {
            System.arraycopy(img[x], 0, img2[x], 0, w);
        }
        for (int x = 0; x < w; ++x) {
            for (int y = 0; y < w; ++y) {
                if (img[x][y]) {
                    if (x == 0 || y == 0 || x == w - 1 || y == w - 1) {
                        img2[x][y] = false;
                    }
                }
                else {
                    if (x > 0) {
                        img2[x - 1][y] = false;
                    }
                    if (y > 0) {
                        img2[x][y - 1] = false;
                    }
                    if (x < w - 1) {
                        img2[x + 1][y] = false;
                    }
                    if (y < w - 1) {
                        img2[x][y + 1] = false;
                    }
                }
            }
        }
        return img2;
    }
    
    public boolean[][] expand(final boolean[][] img) {
        final int w = img.length;
        final boolean[][] img2 = new boolean[w][w];
        for (int x = 0; x < w; ++x) {
            System.arraycopy(img[x], 0, img2[x], 0, w);
        }
        for (int x = 0; x < w; ++x) {
            for (int y = 0; y < w; ++y) {
                if (img[x][y]) {
                    for (final int[] offset : XUTConTextureMagicWood.offsets) {
                        final int dx = x + offset[0];
                        final int dy = y + offset[1];
                        if (dx >= 0 && dy >= 0 && dx < w && dy < w) {
                            img2[dx][dy] = true;
                        }
                    }
                }
            }
        }
        return img2;
    }
    
    static {
        XUTConTextureMagicWood.offsets = new int[][] { { 0, 1 }, { 1, 1 }, { 1, 0 }, { 1, -1 }, { 0, -1 }, { -1, -1 }, { -1, 0 }, { -1, 1 } };
    }
}
