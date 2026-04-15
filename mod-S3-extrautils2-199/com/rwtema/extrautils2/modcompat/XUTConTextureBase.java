// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.modcompat;

import com.rwtema.extrautils2.utils.helpers.CIELabHelper;
import javax.annotation.Nullable;
import java.util.Map;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.Validate;
import com.rwtema.extrautils2.utils.helpers.CollectionHelper;
import com.rwtema.extrautils2.utils.LogHelper;
import com.rwtema.extrautils2.utils.helpers.ColorHelper;
import com.rwtema.extrautils2.fluids.TexturePlasma;
import net.minecraft.util.ResourceLocation;
import java.util.HashMap;
import com.rwtema.extrautils2.utils.datastructures.IntPair;
import slimeknights.tconstruct.library.client.texture.AbstractColoredTexture;

public abstract class XUTConTextureBase extends AbstractColoredTexture
{
    static final IntPair[] directNeighbours;
    private static final IntPair[] offsets;
    int min;
    int max;
    private HashMap<IntPair, Integer> colorOverrides;
    private HashMap<IntPair, Integer> valueOverrides;
    private int[] colorPalette;
    
    protected XUTConTextureBase(final ResourceLocation baseTexture, final String spriteName) {
        super(baseTexture, spriteName);
        this.colorPalette = null;
    }
    
    protected XUTConTextureBase(final String baseTextureLocation, final String spriteName) {
        super(new ResourceLocation(baseTextureLocation), spriteName);
        this.colorPalette = null;
    }
    
    public static boolean[] invert(final boolean[] data) {
        final boolean[] data2 = new boolean[data.length];
        for (int i = 0; i < data.length; ++i) {
            data2[i] = !data[i];
        }
        return data2;
    }
    
    public static boolean[] filter(final int[] data, final int level) {
        final boolean[] t = new boolean[data.length];
        for (int i = 0; i < data.length; ++i) {
            t[i] = (data[i] == level);
        }
        return t;
    }
    
    public static boolean[] filterUp(final int[] data, final int level) {
        final boolean[] t = new boolean[data.length];
        for (int i = 0; i < data.length; ++i) {
            t[i] = (data[i] >= level);
        }
        return t;
    }
    
    public static boolean[] filterDown(final int[] data, final int level) {
        final boolean[] t = new boolean[data.length];
        for (int i = 0; i < data.length; ++i) {
            t[i] = (data[i] <= level);
        }
        return t;
    }
    
    private static int coord(final int x, final int y, final int w, final int h) {
        if (x < 0 || y < 0 || x >= w || y >= h) {
            return -1;
        }
        return y * w + x;
    }
    
    public static int getBrightness(final int pixel) {
        return ColorHelper.brightness(TexturePlasma.directColorModel.getRed(pixel), TexturePlasma.directColorModel.getGreen(pixel), TexturePlasma.directColorModel.getBlue(pixel));
    }
    
    private static void check(final int[] edges, final int[] data, final int x, final int y, final int w, final int h) {
        final int coord = coord(x, y, w, h);
        final int col = data[coord];
        edges[coord] = ((col != 0 && TexturePlasma.directColorModel.getAlpha(col) >= 32) ? 1 : 0);
    }
    
    private static void logImg(final int[] levels, final int width, final int height) {
        if (!LogHelper.isDeObf) {
            return;
        }
        final StringBuilder builder = new StringBuilder("\n");
        for (int x = 0; x < width; ++x) {
            for (int y = 0; y < height; ++y) {
                final int level = levels[coord(x, y, width, height)];
                if (level < 0) {
                    builder.append(' ');
                }
                else {
                    builder.append(CollectionHelper.CHAR_DIGITS[level]);
                }
            }
            builder.append('\n');
        }
        LogHelper.debug(builder.toString(), new Object[0]);
    }
    
    public static int[] getEdgeDist(final int[] data, final int width, final int height) {
        final int[] edges = new int[width * height];
        for (int i = 0; i < edges.length; ++i) {
            edges[i] = -1;
        }
        for (int x = 0; x < width; ++x) {
            check(edges, data, x, 0, width, height);
            check(edges, data, x, height - 1, width, height);
        }
        for (int y = 1; y < height - 1; ++y) {
            check(edges, data, 0, y, width, height);
            check(edges, data, width - 1, y, width, height);
        }
        for (int x = 1; x < width - 1; ++x) {
            for (int y2 = 1; y2 < height - 1; ++y2) {
                final int coord = coord(x, y2, width, height);
                final int col = data[coord];
                if (col == 0 || TexturePlasma.directColorModel.getAlpha(col) < 32) {
                    edges[coord] = 0;
                }
            }
        }
        int[] prevValues = new int[edges.length];
        int[] curValues = edges;
        boolean incomplete;
        do {
            final int[] t = prevValues;
            prevValues = curValues;
            curValues = t;
            incomplete = false;
            for (int x2 = 0; x2 < width; ++x2) {
                for (int y3 = 0; y3 < height; ++y3) {
                    final int coord2 = coord(x2, y3, width, height);
                    if (prevValues[coord2] == -1) {
                        incomplete = true;
                        int n = -1;
                        for (final IntPair pair : XUTConTextureBase.directNeighbours) {
                            final int otherN = prevValues[coord(x2 + pair.x, y3 + pair.y, width, height)];
                            if (otherN != -1) {
                                if (n == -1) {
                                    n = otherN + 1;
                                }
                                else {
                                    n = Math.min(n, otherN + 1);
                                }
                            }
                        }
                        curValues[coord2] = n;
                    }
                    else {
                        curValues[coord2] = prevValues[coord2];
                    }
                }
            }
        } while (incomplete);
        return curValues;
    }
    
    public static boolean[] and(final boolean[]... inputArrays) {
        final int length = inputArrays[0].length;
        for (int i = 1; i < inputArrays.length; ++i) {
            Validate.isTrue(inputArrays[i].length == length);
        }
        final boolean[] c = new boolean[length];
        for (int j = 0; j < length; ++j) {
            c[j] = true;
            for (final boolean[] aT : inputArrays) {
                if (!aT[j]) {
                    c[j] = false;
                    break;
                }
            }
        }
        return c;
    }
    
    public static boolean[] or(final boolean[]... inputArrays) {
        final int length = inputArrays[0].length;
        for (int i = 1; i < inputArrays.length; ++i) {
            Validate.isTrue(inputArrays[i].length == length);
        }
        final boolean[] c = new boolean[length];
        for (int j = 0; j < length; ++j) {
            for (final boolean[] aT : inputArrays) {
                if (aT[j]) {
                    c[j] = true;
                    break;
                }
            }
        }
        return c;
    }
    
    public static int multPixel(final int col, final int b) {
        return 0xFF000000 | MathHelper.func_76125_a(TexturePlasma.directColorModel.getRed(col) * b / 255, 0, 255) << 16 | MathHelper.func_76125_a(TexturePlasma.directColorModel.getGreen(col) * b / 255, 0, 255) << 8 | MathHelper.func_76125_a(TexturePlasma.directColorModel.getBlue(col) * b / 255, 0, 255);
    }
    
    public void logImg(final boolean[] img) {
        if (!LogHelper.isDeObf) {
            return;
        }
        final StringBuilder builder = new StringBuilder("\n");
        builder.append('/');
        for (int x = 0; x < this.field_130223_c; ++x) {
            builder.append('-');
        }
        builder.append('\\');
        for (int x = 0; x < this.field_130223_c; ++x) {
            builder.append('|');
            for (int y = 0; y < this.field_130224_d; ++y) {
                builder.append(img[this.coord(x, y)] ? '1' : ' ');
            }
            builder.append('|');
            builder.append('\n');
        }
        builder.append('\\');
        for (int x = 0; x < this.field_130223_c; ++x) {
            builder.append('-');
        }
        builder.append('/');
        LogHelper.debug(builder.toString(), new Object[0]);
    }
    
    public void logImg(final int[] levels) {
        final int width = this.field_130223_c;
        final int height = this.field_130224_d;
        logImg(levels, width, height);
    }
    
    protected void addColorPalette(final int... colorPalette) {
        this.colorPalette = colorPalette;
    }
    
    public void addOverrides(final Map<IntPair, Integer> map, final boolean[] filter, final int color) {
        for (int x = 0; x < this.field_130223_c; ++x) {
            for (int y = 0; y < this.field_130224_d; ++y) {
                final int coord = this.coord(x, y);
                if (filter[coord]) {
                    map.put(IntPair.of(x, y), color);
                }
            }
        }
    }
    
    public boolean[] getCorners(final boolean[] data) {
        final boolean[] corners = new boolean[this.field_130223_c * this.field_130224_d];
        for (int x = 0; x < this.field_130223_c; ++x) {
            for (int y = 0; y < this.field_130224_d; ++y) {
                final int i = coord(x, y, this.field_130223_c, this.field_130224_d);
                if (data[i]) {
                    int an = -1;
                    int n = 0;
                    for (final IntPair offset : XUTConTextureBase.offsets) {
                        final int coord2 = coord(x + offset.x, y + offset.y, this.field_130223_c, this.field_130224_d);
                        if (coord2 != -1 && data[coord2]) {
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
                        corners[this.coord(x, y)] = true;
                    }
                }
            }
        }
        return corners;
    }
    
    public int[] getEdgeDist(final int[] data) {
        final int width = this.field_130223_c;
        final int height = this.field_130224_d;
        return getEdgeDist(data, width, height);
    }
    
    protected IntPair toIntPair(final int pxCoord) {
        final int y = pxCoord / this.field_130223_c;
        final int x = pxCoord - y * this.field_130223_c;
        return IntPair.of(x, y);
    }
    
    @Nullable
    protected <T> T getMipmapValue(final HashMap<IntPair, T> map, final int pxCoord, final int mipmap) {
        if (mipmap == 0) {
            return map.get(this.toIntPair(pxCoord));
        }
        final int y = pxCoord / this.field_130223_c;
        final int x = pxCoord - y * this.field_130223_c;
        final int n = 1 << mipmap;
        int prevD = -1;
        T curBest = null;
        for (int dx = 0; dx < n; ++dx) {
            for (int dy = 0; dy < n; ++dy) {
                final IntPair pair = IntPair.of(x * n + dx, y * n + dy);
                final T t = map.get(pair);
                if (t != null) {
                    final int d = (dx - n >> 2) * (dx - n >> 2) + (dy - n >> 2) * (dy - n >> 2);
                    if (d == 0) {
                        return curBest;
                    }
                    if (prevD == -1 || d < prevD) {
                        curBest = t;
                        prevD = d;
                    }
                }
            }
        }
        return curBest;
    }
    
    protected void processData(final int[] data) {
        this.valueOverrides = new HashMap<IntPair, Integer>();
        this.colorOverrides = new HashMap<IntPair, Integer>();
        this.preProcess(data, this.valueOverrides, this.colorOverrides);
        this.getLimits(data);
        super.processData(data);
        this.colorPalette = null;
        this.valueOverrides = null;
        this.colorOverrides = null;
    }
    
    private void getLimits(final int[] data) {
        this.min = 255;
        this.max = 0;
        for (int x = 0; x < this.field_130223_c; ++x) {
            for (int y = 0; y < this.field_130224_d; ++y) {
                final int c = data[this.coord(x, y)];
                if (c != 0) {
                    if (TexturePlasma.directColorModel.getAlpha(c) >= 32) {
                        final IntPair coord = IntPair.of(x, y);
                        if (!this.valueOverrides.containsKey(coord)) {
                            if (!this.colorOverrides.containsKey(coord)) {
                                final int brightness = getBrightness(c);
                                this.min = Math.min(this.min, brightness);
                                this.max = Math.max(this.max, brightness);
                            }
                        }
                    }
                }
            }
        }
    }
    
    protected abstract void preProcess(final int[] p0, final Map<IntPair, Integer> p1, final Map<IntPair, Integer> p2);
    
    protected boolean[] shift(final boolean[] input, final int dx, final int dy) {
        final boolean[] output = new boolean[input.length];
        for (int x = 0; x < this.field_130223_c; ++x) {
            for (int y = 0; y < this.field_130224_d; ++y) {
                final int outCoord = coord(x + dx, y + dy, this.field_130223_c, this.field_130224_d);
                if (outCoord != -1) {
                    output[outCoord] = input[this.coord(x, y)];
                }
            }
        }
        return output;
    }
    
    protected boolean[] expand(final boolean[] input) {
        final boolean[] output = new boolean[input.length];
        for (int x = 0; x < this.field_130223_c; ++x) {
            for (int y = 0; y < this.field_130224_d; ++y) {
                if (input[this.coord(x, y)]) {
                    final boolean[] array = output;
                    final int coord2 = this.coord(x, y);
                    array[coord2] |= true;
                    for (final IntPair offset : XUTConTextureBase.offsets) {
                        final int coord = coord(x + offset.x, y + offset.y, this.field_130223_c, this.field_130224_d);
                        if (coord != -1) {
                            final boolean[] array2 = output;
                            final int n = coord;
                            array2[n] |= true;
                        }
                    }
                }
            }
        }
        return output;
    }
    
    protected int mean(final int[] input) {
        int n = 0;
        int total = 0;
        final boolean[] output = new boolean[input.length];
        for (int x = 0; x < this.field_130223_c; ++x) {
            for (int y = 0; y < this.field_130224_d; ++y) {
                final int col = input[this.coord(x, y)];
                if (TexturePlasma.directColorModel.getAlpha(col) >= 32) {
                    final int red = TexturePlasma.directColorModel.getRed(col);
                    final int green = TexturePlasma.directColorModel.getGreen(col);
                    final int blue = TexturePlasma.directColorModel.getBlue(col);
                    final int brightness = ColorHelper.brightness(red, green, blue);
                    total += brightness;
                    ++n;
                }
            }
        }
        return total / n;
    }
    
    protected int colorPixel(final int pixel, final int pxCoord) {
        final Integer valueOverride = this.getMipmapValue(this.valueOverrides, pxCoord, 0);
        if (valueOverride != null) {
            return valueOverride;
        }
        if (ColorHelper.getA(pixel) <= 0) {
            return 0;
        }
        final Integer colorOverride = this.getMipmapValue(this.colorOverrides, pxCoord, 0);
        if (colorOverride != null) {
            return CIELabHelper.changeColor(pixel, colorOverride);
        }
        if (this.colorPalette == null) {
            return pixel;
        }
        if (pixel == 0 || TexturePlasma.directColorModel.getAlpha(pixel) < 32) {
            return 0;
        }
        if (this.min == this.max) {
            return this.colorPalette[0];
        }
        final int brightness = getBrightness(pixel);
        final float intensity = (brightness - this.min) / (float)(this.max - this.min);
        return TexturePlasma.interpolate(intensity, this.colorPalette);
    }
    
    static {
        directNeighbours = new IntPair[] { IntPair.of(1, 0), IntPair.of(0, 1), IntPair.of(-1, 0), IntPair.of(0, -1) };
        offsets = new IntPair[] { IntPair.of(0, 1), IntPair.of(1, 1), IntPair.of(1, 0), IntPair.of(1, -1), IntPair.of(0, -1), IntPair.of(-1, -1), IntPair.of(-1, 0), IntPair.of(-1, 1) };
    }
}
