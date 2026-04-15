// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util;

import net.minecraft.util.math.AxisAlignedBB;

public class NumberHelper
{
    public static AxisAlignedBB createBoundingBox(final BlockLocation corner1, final BlockLocation corner2) {
        final int minZ = Math.min(corner1.getZ(), corner2.getZ());
        final int minX = Math.min(corner1.getX(), corner2.getX());
        final int minY = Math.min(corner1.getY(), corner2.getY());
        final int maxZ = Math.max(corner1.getZ(), corner2.getZ());
        final int maxX = Math.max(corner1.getX(), corner2.getX());
        final int maxY = Math.max(corner1.getY(), corner2.getY());
        return createBoundingBoxFromBounds(minX, minY, minZ, maxX, maxY, maxZ);
    }
    
    public static AxisAlignedBB createBoundingBoxFromBounds(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final double d0 = Math.min(x1, x2);
        final double d2 = Math.min(y1, y2);
        final double d3 = Math.min(z1, z2);
        final double d4 = Math.max(x1, x2);
        final double d5 = Math.max(y1, y2);
        final double d6 = Math.max(z1, z2);
        return new AxisAlignedBB(d0, d2, d3, d4, d5, d6);
    }
    
    public static boolean isInteger(final String str) {
        if (str == null) {
            return false;
        }
        final int length = str.length();
        if (length == 0) {
            return false;
        }
        int i = 0;
        if (str.charAt(0) == '-') {
            if (length == 1) {
                return false;
            }
            i = 1;
        }
        while (i < length) {
            final char c = str.charAt(i);
            if (c <= '/' || c >= ':') {
                return false;
            }
            ++i;
        }
        return true;
    }
    
    public static int[] range(final int start, final int end) {
        final int[] values = new int[end - start + 1];
        for (int i = start; i <= end; ++i) {
            values[i - start] = i;
        }
        return values;
    }
    
    public static void interpolate(final double[] smallArray, final double[] largeArray, final int xSize, final int ySize, final int zSize, final int xSpacing, final int ySpacing, final int zSpacing) {
        final int realXSize = xSize - 1;
        final int realZSize = zSize - 1;
        final int realYSize = ySize - 1;
        final int largeHeight = realYSize * ySpacing;
        final int width = realXSize * xSpacing;
        for (int i = 0; i < realXSize; ++i) {
            final int j = i * 5;
            final int k = (i + 1) * 5;
            for (int l = 0; l < realZSize; ++l) {
                final int i2 = (j + l) * 33;
                final int j2 = (j + l + 1) * 33;
                final int k2 = (k + l) * 33;
                final int l2 = (k + l + 1) * 33;
                for (int i3 = 0; i3 < realYSize; ++i3) {
                    final double d0 = 0.125;
                    double d2 = smallArray[i2 + i3];
                    double d3 = smallArray[j2 + i3];
                    double d4 = smallArray[k2 + i3];
                    double d5 = smallArray[l2 + i3];
                    final double d6 = (smallArray[i2 + i3 + 1] - d2) * 0.125;
                    final double d7 = (smallArray[j2 + i3 + 1] - d3) * 0.125;
                    final double d8 = (smallArray[k2 + i3 + 1] - d4) * 0.125;
                    final double d9 = (smallArray[l2 + i3 + 1] - d5) * 0.125;
                    for (int j3 = 0; j3 < ySpacing; ++j3) {
                        double d10 = d2;
                        double d11 = d3;
                        final double d12 = (d4 - d2) * 0.25;
                        final double d13 = (d5 - d3) * 0.25;
                        for (int k3 = 0; k3 < xSpacing; ++k3) {
                            final double d14 = (d11 - d10) * 0.25;
                            double lvt_45_1_ = d10 - d14;
                            for (int l3 = 0; l3 < zSpacing; ++l3) {
                                lvt_45_1_ += d14;
                                final int x = i * 4 + k3;
                                final int y = i3 * 8 + j3;
                                final int z = l * 4 + l3;
                                final int index = (x * width + z) * largeHeight + y;
                                largeArray[index] = lvt_45_1_;
                            }
                            d10 += d12;
                            d11 += d13;
                        }
                        d2 += d6;
                        d3 += d7;
                        d4 += d8;
                        d5 += d9;
                    }
                }
            }
        }
    }
}
