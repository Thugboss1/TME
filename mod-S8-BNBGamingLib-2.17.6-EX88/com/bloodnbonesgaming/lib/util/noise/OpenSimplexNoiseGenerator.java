// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.noise;

public class OpenSimplexNoiseGenerator
{
    private static final double STRETCH_CONSTANT_2D = -0.211324865405187;
    private static final double SQUISH_CONSTANT_2D = 0.366025403784439;
    private static final double STRETCH_CONSTANT_3D = -0.16666666666666666;
    private static final double SQUISH_CONSTANT_3D = 0.3333333333333333;
    private static final double STRETCH_CONSTANT_4D = -0.138196601125011;
    private static final double SQUISH_CONSTANT_4D = 0.309016994374947;
    private static final double NORM_CONSTANT_2D = 47.0;
    private static final double NORM_CONSTANT_3D = 103.0;
    private static final double NORM_CONSTANT_4D = 30.0;
    private static final long DEFAULT_SEED = 0L;
    private short[] perm;
    private short[] permGradIndex3D;
    private static byte[] gradients2D;
    private static byte[] gradients3D;
    private static byte[] gradients4D;
    
    public OpenSimplexNoiseGenerator() {
        this(0L);
    }
    
    public OpenSimplexNoiseGenerator(final short[] perm) {
        this.perm = perm;
        this.permGradIndex3D = new short[256];
        for (int i = 0; i < 256; ++i) {
            this.permGradIndex3D[i] = (short)(perm[i] % (OpenSimplexNoiseGenerator.gradients3D.length / 3) * 3);
        }
    }
    
    public OpenSimplexNoiseGenerator(long seed) {
        this.perm = new short[256];
        this.permGradIndex3D = new short[256];
        final short[] source = new short[256];
        for (short i = 0; i < 256; ++i) {
            source[i] = i;
        }
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        seed = seed * 6364136223846793005L + 1442695040888963407L;
        for (int j = 255; j >= 0; --j) {
            seed = seed * 6364136223846793005L + 1442695040888963407L;
            int r = (int)((seed + 31L) % (j + 1));
            if (r < 0) {
                r += j + 1;
            }
            this.perm[j] = source[r];
            this.permGradIndex3D[j] = (short)(this.perm[j] % (OpenSimplexNoiseGenerator.gradients3D.length / 3) * 3);
            source[r] = source[j];
        }
    }
    
    public double eval(final double x, final double y) {
        final double stretchOffset = (x + y) * -0.211324865405187;
        final double xs = x + stretchOffset;
        final double ys = y + stretchOffset;
        int xsb = fastFloor(xs);
        int ysb = fastFloor(ys);
        final double squishOffset = (xsb + ysb) * 0.366025403784439;
        final double xb = xsb + squishOffset;
        final double yb = ysb + squishOffset;
        final double xins = xs - xsb;
        final double yins = ys - ysb;
        final double inSum = xins + yins;
        double dx0 = x - xb;
        double dy0 = y - yb;
        double value = 0.0;
        final double dx2 = dx0 - 1.0 - 0.366025403784439;
        final double dy2 = dy0 - 0.0 - 0.366025403784439;
        double attn1 = 2.0 - dx2 * dx2 - dy2 * dy2;
        if (attn1 > 0.0) {
            attn1 *= attn1;
            value += attn1 * attn1 * this.extrapolate(xsb + 1, ysb + 0, dx2, dy2);
        }
        final double dx3 = dx0 - 0.0 - 0.366025403784439;
        final double dy3 = dy0 - 1.0 - 0.366025403784439;
        double attn2 = 2.0 - dx3 * dx3 - dy3 * dy3;
        if (attn2 > 0.0) {
            attn2 *= attn2;
            value += attn2 * attn2 * this.extrapolate(xsb + 0, ysb + 1, dx3, dy3);
        }
        int xsv_ext;
        int ysv_ext;
        double dx_ext;
        double dy_ext;
        if (inSum <= 1.0) {
            final double zins = 1.0 - inSum;
            if (zins > xins || zins > yins) {
                if (xins > yins) {
                    xsv_ext = xsb + 1;
                    ysv_ext = ysb - 1;
                    dx_ext = dx0 - 1.0;
                    dy_ext = dy0 + 1.0;
                }
                else {
                    xsv_ext = xsb - 1;
                    ysv_ext = ysb + 1;
                    dx_ext = dx0 + 1.0;
                    dy_ext = dy0 - 1.0;
                }
            }
            else {
                xsv_ext = xsb + 1;
                ysv_ext = ysb + 1;
                dx_ext = dx0 - 1.0 - 0.732050807568878;
                dy_ext = dy0 - 1.0 - 0.732050807568878;
            }
        }
        else {
            final double zins = 2.0 - inSum;
            if (zins < xins || zins < yins) {
                if (xins > yins) {
                    xsv_ext = xsb + 2;
                    ysv_ext = ysb + 0;
                    dx_ext = dx0 - 2.0 - 0.732050807568878;
                    dy_ext = dy0 + 0.0 - 0.732050807568878;
                }
                else {
                    xsv_ext = xsb + 0;
                    ysv_ext = ysb + 2;
                    dx_ext = dx0 + 0.0 - 0.732050807568878;
                    dy_ext = dy0 - 2.0 - 0.732050807568878;
                }
            }
            else {
                dx_ext = dx0;
                dy_ext = dy0;
                xsv_ext = xsb;
                ysv_ext = ysb;
            }
            ++xsb;
            ++ysb;
            dx0 = dx0 - 1.0 - 0.732050807568878;
            dy0 = dy0 - 1.0 - 0.732050807568878;
        }
        double attn3 = 2.0 - dx0 * dx0 - dy0 * dy0;
        if (attn3 > 0.0) {
            attn3 *= attn3;
            value += attn3 * attn3 * this.extrapolate(xsb, ysb, dx0, dy0);
        }
        double attn_ext = 2.0 - dx_ext * dx_ext - dy_ext * dy_ext;
        if (attn_ext > 0.0) {
            attn_ext *= attn_ext;
            value += attn_ext * attn_ext * this.extrapolate(xsv_ext, ysv_ext, dx_ext, dy_ext);
        }
        return value / 47.0;
    }
    
    public double eval(final double x, final double y, final double z) {
        final double stretchOffset = (x + y + z) * -0.16666666666666666;
        final double xs = x + stretchOffset;
        final double ys = y + stretchOffset;
        final double zs = z + stretchOffset;
        final int xsb = fastFloor(xs);
        final int ysb = fastFloor(ys);
        final int zsb = fastFloor(zs);
        final double squishOffset = (xsb + ysb + zsb) * 0.3333333333333333;
        final double xb = xsb + squishOffset;
        final double yb = ysb + squishOffset;
        final double zb = zsb + squishOffset;
        final double xins = xs - xsb;
        final double yins = ys - ysb;
        final double zins = zs - zsb;
        final double inSum = xins + yins + zins;
        double dx0 = x - xb;
        double dy0 = y - yb;
        double dz0 = z - zb;
        double value = 0.0;
        int xsv_ext0;
        int xsv_ext2;
        double dx_ext0;
        double dx_ext2;
        int ysv_ext2;
        int ysv_ext1;
        double dy_ext2;
        double dy_ext1;
        int zsv_ext0;
        int zsv_ext2;
        double dz_ext0;
        double dz_ext2;
        if (inSum <= 1.0) {
            byte aPoint = 1;
            double aScore = xins;
            byte bPoint = 2;
            double bScore = yins;
            if (aScore >= bScore && zins > bScore) {
                bScore = zins;
                bPoint = 4;
            }
            else if (aScore < bScore && zins > aScore) {
                aScore = zins;
                aPoint = 4;
            }
            final double wins = 1.0 - inSum;
            if (wins > aScore || wins > bScore) {
                final byte c = (bScore > aScore) ? bPoint : aPoint;
                if ((c & 0x1) == 0x0) {
                    xsv_ext0 = xsb - 1;
                    xsv_ext2 = xsb;
                    dx_ext0 = dx0 + 1.0;
                    dx_ext2 = dx0;
                }
                else {
                    xsv_ext2 = (xsv_ext0 = xsb + 1);
                    dx_ext2 = (dx_ext0 = dx0 - 1.0);
                }
                if ((c & 0x2) == 0x0) {
                    ysv_ext1 = (ysv_ext2 = ysb);
                    dy_ext1 = (dy_ext2 = dy0);
                    if ((c & 0x1) == 0x0) {
                        --ysv_ext1;
                        ++dy_ext1;
                    }
                    else {
                        --ysv_ext2;
                        ++dy_ext2;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = ysb + 1);
                    dy_ext1 = (dy_ext2 = dy0 - 1.0);
                }
                if ((c & 0x4) == 0x0) {
                    zsv_ext0 = zsb;
                    zsv_ext2 = zsb - 1;
                    dz_ext0 = dz0;
                    dz_ext2 = dz0 + 1.0;
                }
                else {
                    zsv_ext2 = (zsv_ext0 = zsb + 1);
                    dz_ext2 = (dz_ext0 = dz0 - 1.0);
                }
            }
            else {
                final byte c = (byte)(aPoint | bPoint);
                if ((c & 0x1) == 0x0) {
                    xsv_ext0 = xsb;
                    xsv_ext2 = xsb - 1;
                    dx_ext0 = dx0 - 0.6666666666666666;
                    dx_ext2 = dx0 + 1.0 - 0.3333333333333333;
                }
                else {
                    xsv_ext2 = (xsv_ext0 = xsb + 1);
                    dx_ext0 = dx0 - 1.0 - 0.6666666666666666;
                    dx_ext2 = dx0 - 1.0 - 0.3333333333333333;
                }
                if ((c & 0x2) == 0x0) {
                    ysv_ext2 = ysb;
                    ysv_ext1 = ysb - 1;
                    dy_ext2 = dy0 - 0.6666666666666666;
                    dy_ext1 = dy0 + 1.0 - 0.3333333333333333;
                }
                else {
                    ysv_ext1 = (ysv_ext2 = ysb + 1);
                    dy_ext2 = dy0 - 1.0 - 0.6666666666666666;
                    dy_ext1 = dy0 - 1.0 - 0.3333333333333333;
                }
                if ((c & 0x4) == 0x0) {
                    zsv_ext0 = zsb;
                    zsv_ext2 = zsb - 1;
                    dz_ext0 = dz0 - 0.6666666666666666;
                    dz_ext2 = dz0 + 1.0 - 0.3333333333333333;
                }
                else {
                    zsv_ext2 = (zsv_ext0 = zsb + 1);
                    dz_ext0 = dz0 - 1.0 - 0.6666666666666666;
                    dz_ext2 = dz0 - 1.0 - 0.3333333333333333;
                }
            }
            double attn0 = 2.0 - dx0 * dx0 - dy0 * dy0 - dz0 * dz0;
            if (attn0 > 0.0) {
                attn0 *= attn0;
                value += attn0 * attn0 * this.extrapolate(xsb + 0, ysb + 0, zsb + 0, dx0, dy0, dz0);
            }
            final double dx2 = dx0 - 1.0 - 0.3333333333333333;
            final double dy2 = dy0 - 0.0 - 0.3333333333333333;
            final double dz2 = dz0 - 0.0 - 0.3333333333333333;
            double attn2 = 2.0 - dx2 * dx2 - dy2 * dy2 - dz2 * dz2;
            if (attn2 > 0.0) {
                attn2 *= attn2;
                value += attn2 * attn2 * this.extrapolate(xsb + 1, ysb + 0, zsb + 0, dx2, dy2, dz2);
            }
            final double dx3 = dx0 - 0.0 - 0.3333333333333333;
            final double dy3 = dy0 - 1.0 - 0.3333333333333333;
            final double dz3 = dz2;
            double attn3 = 2.0 - dx3 * dx3 - dy3 * dy3 - dz3 * dz3;
            if (attn3 > 0.0) {
                attn3 *= attn3;
                value += attn3 * attn3 * this.extrapolate(xsb + 0, ysb + 1, zsb + 0, dx3, dy3, dz3);
            }
            final double dx4 = dx3;
            final double dy4 = dy2;
            final double dz4 = dz0 - 1.0 - 0.3333333333333333;
            double attn4 = 2.0 - dx4 * dx4 - dy4 * dy4 - dz4 * dz4;
            if (attn4 > 0.0) {
                attn4 *= attn4;
                value += attn4 * attn4 * this.extrapolate(xsb + 0, ysb + 0, zsb + 1, dx4, dy4, dz4);
            }
        }
        else if (inSum >= 2.0) {
            byte aPoint = 6;
            double aScore = xins;
            byte bPoint = 5;
            double bScore = yins;
            if (aScore <= bScore && zins < bScore) {
                bScore = zins;
                bPoint = 3;
            }
            else if (aScore > bScore && zins < aScore) {
                aScore = zins;
                aPoint = 3;
            }
            final double wins = 3.0 - inSum;
            if (wins < aScore || wins < bScore) {
                final byte c = (bScore < aScore) ? bPoint : aPoint;
                if ((c & 0x1) != 0x0) {
                    xsv_ext0 = xsb + 2;
                    xsv_ext2 = xsb + 1;
                    dx_ext0 = dx0 - 2.0 - 1.0;
                    dx_ext2 = dx0 - 1.0 - 1.0;
                }
                else {
                    xsv_ext2 = (xsv_ext0 = xsb);
                    dx_ext2 = (dx_ext0 = dx0 - 1.0);
                }
                if ((c & 0x2) != 0x0) {
                    ysv_ext1 = (ysv_ext2 = ysb + 1);
                    dy_ext1 = (dy_ext2 = dy0 - 1.0 - 1.0);
                    if ((c & 0x1) != 0x0) {
                        ++ysv_ext1;
                        --dy_ext1;
                    }
                    else {
                        ++ysv_ext2;
                        --dy_ext2;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = ysb);
                    dy_ext1 = (dy_ext2 = dy0 - 1.0);
                }
                if ((c & 0x4) != 0x0) {
                    zsv_ext0 = zsb + 1;
                    zsv_ext2 = zsb + 2;
                    dz_ext0 = dz0 - 1.0 - 1.0;
                    dz_ext2 = dz0 - 2.0 - 1.0;
                }
                else {
                    zsv_ext2 = (zsv_ext0 = zsb);
                    dz_ext2 = (dz_ext0 = dz0 - 1.0);
                }
            }
            else {
                final byte c = (byte)(aPoint & bPoint);
                if ((c & 0x1) != 0x0) {
                    xsv_ext0 = xsb + 1;
                    xsv_ext2 = xsb + 2;
                    dx_ext0 = dx0 - 1.0 - 0.3333333333333333;
                    dx_ext2 = dx0 - 2.0 - 0.6666666666666666;
                }
                else {
                    xsv_ext2 = (xsv_ext0 = xsb);
                    dx_ext0 = dx0 - 0.3333333333333333;
                    dx_ext2 = dx0 - 0.6666666666666666;
                }
                if ((c & 0x2) != 0x0) {
                    ysv_ext2 = ysb + 1;
                    ysv_ext1 = ysb + 2;
                    dy_ext2 = dy0 - 1.0 - 0.3333333333333333;
                    dy_ext1 = dy0 - 2.0 - 0.6666666666666666;
                }
                else {
                    ysv_ext1 = (ysv_ext2 = ysb);
                    dy_ext2 = dy0 - 0.3333333333333333;
                    dy_ext1 = dy0 - 0.6666666666666666;
                }
                if ((c & 0x4) != 0x0) {
                    zsv_ext0 = zsb + 1;
                    zsv_ext2 = zsb + 2;
                    dz_ext0 = dz0 - 1.0 - 0.3333333333333333;
                    dz_ext2 = dz0 - 2.0 - 0.6666666666666666;
                }
                else {
                    zsv_ext2 = (zsv_ext0 = zsb);
                    dz_ext0 = dz0 - 0.3333333333333333;
                    dz_ext2 = dz0 - 0.6666666666666666;
                }
            }
            final double dx5 = dx0 - 1.0 - 0.6666666666666666;
            final double dy5 = dy0 - 1.0 - 0.6666666666666666;
            final double dz5 = dz0 - 0.0 - 0.6666666666666666;
            double attn5 = 2.0 - dx5 * dx5 - dy5 * dy5 - dz5 * dz5;
            if (attn5 > 0.0) {
                attn5 *= attn5;
                value += attn5 * attn5 * this.extrapolate(xsb + 1, ysb + 1, zsb + 0, dx5, dy5, dz5);
            }
            final double dx6 = dx5;
            final double dy6 = dy0 - 0.0 - 0.6666666666666666;
            final double dz6 = dz0 - 1.0 - 0.6666666666666666;
            double attn6 = 2.0 - dx6 * dx6 - dy6 * dy6 - dz6 * dz6;
            if (attn6 > 0.0) {
                attn6 *= attn6;
                value += attn6 * attn6 * this.extrapolate(xsb + 1, ysb + 0, zsb + 1, dx6, dy6, dz6);
            }
            final double dx7 = dx0 - 0.0 - 0.6666666666666666;
            final double dy7 = dy5;
            final double dz7 = dz6;
            double attn7 = 2.0 - dx7 * dx7 - dy7 * dy7 - dz7 * dz7;
            if (attn7 > 0.0) {
                attn7 *= attn7;
                value += attn7 * attn7 * this.extrapolate(xsb + 0, ysb + 1, zsb + 1, dx7, dy7, dz7);
            }
            dx0 = dx0 - 1.0 - 1.0;
            dy0 = dy0 - 1.0 - 1.0;
            dz0 = dz0 - 1.0 - 1.0;
            double attn8 = 2.0 - dx0 * dx0 - dy0 * dy0 - dz0 * dz0;
            if (attn8 > 0.0) {
                attn8 *= attn8;
                value += attn8 * attn8 * this.extrapolate(xsb + 1, ysb + 1, zsb + 1, dx0, dy0, dz0);
            }
        }
        else {
            final double p1 = xins + yins;
            double aScore2;
            byte aPoint2;
            boolean aIsFurtherSide;
            if (p1 > 1.0) {
                aScore2 = p1 - 1.0;
                aPoint2 = 3;
                aIsFurtherSide = true;
            }
            else {
                aScore2 = 1.0 - p1;
                aPoint2 = 4;
                aIsFurtherSide = false;
            }
            final double p2 = xins + zins;
            double bScore;
            byte bPoint2;
            boolean bIsFurtherSide;
            if (p2 > 1.0) {
                bScore = p2 - 1.0;
                bPoint2 = 5;
                bIsFurtherSide = true;
            }
            else {
                bScore = 1.0 - p2;
                bPoint2 = 2;
                bIsFurtherSide = false;
            }
            final double p3 = yins + zins;
            if (p3 > 1.0) {
                final double score = p3 - 1.0;
                if (aScore2 <= bScore && aScore2 < score) {
                    aScore2 = score;
                    aPoint2 = 6;
                    aIsFurtherSide = true;
                }
                else if (aScore2 > bScore && bScore < score) {
                    bScore = score;
                    bPoint2 = 6;
                    bIsFurtherSide = true;
                }
            }
            else {
                final double score = 1.0 - p3;
                if (aScore2 <= bScore && aScore2 < score) {
                    aScore2 = score;
                    aPoint2 = 1;
                    aIsFurtherSide = false;
                }
                else if (aScore2 > bScore && bScore < score) {
                    bScore = score;
                    bPoint2 = 1;
                    bIsFurtherSide = false;
                }
            }
            if (aIsFurtherSide == bIsFurtherSide) {
                if (aIsFurtherSide) {
                    dx_ext0 = dx0 - 1.0 - 1.0;
                    dy_ext2 = dy0 - 1.0 - 1.0;
                    dz_ext0 = dz0 - 1.0 - 1.0;
                    xsv_ext0 = xsb + 1;
                    ysv_ext2 = ysb + 1;
                    zsv_ext0 = zsb + 1;
                    final byte c2 = (byte)(aPoint2 & bPoint2);
                    if ((c2 & 0x1) != 0x0) {
                        dx_ext2 = dx0 - 2.0 - 0.6666666666666666;
                        dy_ext1 = dy0 - 0.6666666666666666;
                        dz_ext2 = dz0 - 0.6666666666666666;
                        xsv_ext2 = xsb + 2;
                        ysv_ext1 = ysb;
                        zsv_ext2 = zsb;
                    }
                    else if ((c2 & 0x2) != 0x0) {
                        dx_ext2 = dx0 - 0.6666666666666666;
                        dy_ext1 = dy0 - 2.0 - 0.6666666666666666;
                        dz_ext2 = dz0 - 0.6666666666666666;
                        xsv_ext2 = xsb;
                        ysv_ext1 = ysb + 2;
                        zsv_ext2 = zsb;
                    }
                    else {
                        dx_ext2 = dx0 - 0.6666666666666666;
                        dy_ext1 = dy0 - 0.6666666666666666;
                        dz_ext2 = dz0 - 2.0 - 0.6666666666666666;
                        xsv_ext2 = xsb;
                        ysv_ext1 = ysb;
                        zsv_ext2 = zsb + 2;
                    }
                }
                else {
                    dx_ext0 = dx0;
                    dy_ext2 = dy0;
                    dz_ext0 = dz0;
                    xsv_ext0 = xsb;
                    ysv_ext2 = ysb;
                    zsv_ext0 = zsb;
                    final byte c2 = (byte)(aPoint2 | bPoint2);
                    if ((c2 & 0x1) == 0x0) {
                        dx_ext2 = dx0 + 1.0 - 0.3333333333333333;
                        dy_ext1 = dy0 - 1.0 - 0.3333333333333333;
                        dz_ext2 = dz0 - 1.0 - 0.3333333333333333;
                        xsv_ext2 = xsb - 1;
                        ysv_ext1 = ysb + 1;
                        zsv_ext2 = zsb + 1;
                    }
                    else if ((c2 & 0x2) == 0x0) {
                        dx_ext2 = dx0 - 1.0 - 0.3333333333333333;
                        dy_ext1 = dy0 + 1.0 - 0.3333333333333333;
                        dz_ext2 = dz0 - 1.0 - 0.3333333333333333;
                        xsv_ext2 = xsb + 1;
                        ysv_ext1 = ysb - 1;
                        zsv_ext2 = zsb + 1;
                    }
                    else {
                        dx_ext2 = dx0 - 1.0 - 0.3333333333333333;
                        dy_ext1 = dy0 - 1.0 - 0.3333333333333333;
                        dz_ext2 = dz0 + 1.0 - 0.3333333333333333;
                        xsv_ext2 = xsb + 1;
                        ysv_ext1 = ysb + 1;
                        zsv_ext2 = zsb - 1;
                    }
                }
            }
            else {
                byte c3;
                byte c4;
                if (aIsFurtherSide) {
                    c3 = aPoint2;
                    c4 = bPoint2;
                }
                else {
                    c3 = bPoint2;
                    c4 = aPoint2;
                }
                if ((c3 & 0x1) == 0x0) {
                    dx_ext0 = dx0 + 1.0 - 0.3333333333333333;
                    dy_ext2 = dy0 - 1.0 - 0.3333333333333333;
                    dz_ext0 = dz0 - 1.0 - 0.3333333333333333;
                    xsv_ext0 = xsb - 1;
                    ysv_ext2 = ysb + 1;
                    zsv_ext0 = zsb + 1;
                }
                else if ((c3 & 0x2) == 0x0) {
                    dx_ext0 = dx0 - 1.0 - 0.3333333333333333;
                    dy_ext2 = dy0 + 1.0 - 0.3333333333333333;
                    dz_ext0 = dz0 - 1.0 - 0.3333333333333333;
                    xsv_ext0 = xsb + 1;
                    ysv_ext2 = ysb - 1;
                    zsv_ext0 = zsb + 1;
                }
                else {
                    dx_ext0 = dx0 - 1.0 - 0.3333333333333333;
                    dy_ext2 = dy0 - 1.0 - 0.3333333333333333;
                    dz_ext0 = dz0 + 1.0 - 0.3333333333333333;
                    xsv_ext0 = xsb + 1;
                    ysv_ext2 = ysb + 1;
                    zsv_ext0 = zsb - 1;
                }
                dx_ext2 = dx0 - 0.6666666666666666;
                dy_ext1 = dy0 - 0.6666666666666666;
                dz_ext2 = dz0 - 0.6666666666666666;
                xsv_ext2 = xsb;
                ysv_ext1 = ysb;
                zsv_ext2 = zsb;
                if ((c4 & 0x1) != 0x0) {
                    dx_ext2 -= 2.0;
                    xsv_ext2 += 2;
                }
                else if ((c4 & 0x2) != 0x0) {
                    dy_ext1 -= 2.0;
                    ysv_ext1 += 2;
                }
                else {
                    dz_ext2 -= 2.0;
                    zsv_ext2 += 2;
                }
            }
            final double dx8 = dx0 - 1.0 - 0.3333333333333333;
            final double dy8 = dy0 - 0.0 - 0.3333333333333333;
            final double dz8 = dz0 - 0.0 - 0.3333333333333333;
            double attn9 = 2.0 - dx8 * dx8 - dy8 * dy8 - dz8 * dz8;
            if (attn9 > 0.0) {
                attn9 *= attn9;
                value += attn9 * attn9 * this.extrapolate(xsb + 1, ysb + 0, zsb + 0, dx8, dy8, dz8);
            }
            final double dx9 = dx0 - 0.0 - 0.3333333333333333;
            final double dy9 = dy0 - 1.0 - 0.3333333333333333;
            final double dz9 = dz8;
            double attn10 = 2.0 - dx9 * dx9 - dy9 * dy9 - dz9 * dz9;
            if (attn10 > 0.0) {
                attn10 *= attn10;
                value += attn10 * attn10 * this.extrapolate(xsb + 0, ysb + 1, zsb + 0, dx9, dy9, dz9);
            }
            final double dx10 = dx9;
            final double dy10 = dy8;
            final double dz10 = dz0 - 1.0 - 0.3333333333333333;
            double attn11 = 2.0 - dx10 * dx10 - dy10 * dy10 - dz10 * dz10;
            if (attn11 > 0.0) {
                attn11 *= attn11;
                value += attn11 * attn11 * this.extrapolate(xsb + 0, ysb + 0, zsb + 1, dx10, dy10, dz10);
            }
            final double dx11 = dx0 - 1.0 - 0.6666666666666666;
            final double dy11 = dy0 - 1.0 - 0.6666666666666666;
            final double dz11 = dz0 - 0.0 - 0.6666666666666666;
            double attn12 = 2.0 - dx11 * dx11 - dy11 * dy11 - dz11 * dz11;
            if (attn12 > 0.0) {
                attn12 *= attn12;
                value += attn12 * attn12 * this.extrapolate(xsb + 1, ysb + 1, zsb + 0, dx11, dy11, dz11);
            }
            final double dx12 = dx11;
            final double dy12 = dy0 - 0.0 - 0.6666666666666666;
            final double dz12 = dz0 - 1.0 - 0.6666666666666666;
            double attn13 = 2.0 - dx12 * dx12 - dy12 * dy12 - dz12 * dz12;
            if (attn13 > 0.0) {
                attn13 *= attn13;
                value += attn13 * attn13 * this.extrapolate(xsb + 1, ysb + 0, zsb + 1, dx12, dy12, dz12);
            }
            final double dx13 = dx0 - 0.0 - 0.6666666666666666;
            final double dy13 = dy11;
            final double dz13 = dz12;
            double attn14 = 2.0 - dx13 * dx13 - dy13 * dy13 - dz13 * dz13;
            if (attn14 > 0.0) {
                attn14 *= attn14;
                value += attn14 * attn14 * this.extrapolate(xsb + 0, ysb + 1, zsb + 1, dx13, dy13, dz13);
            }
        }
        double attn_ext0 = 2.0 - dx_ext0 * dx_ext0 - dy_ext2 * dy_ext2 - dz_ext0 * dz_ext0;
        if (attn_ext0 > 0.0) {
            attn_ext0 *= attn_ext0;
            value += attn_ext0 * attn_ext0 * this.extrapolate(xsv_ext0, ysv_ext2, zsv_ext0, dx_ext0, dy_ext2, dz_ext0);
        }
        double attn_ext2 = 2.0 - dx_ext2 * dx_ext2 - dy_ext1 * dy_ext1 - dz_ext2 * dz_ext2;
        if (attn_ext2 > 0.0) {
            attn_ext2 *= attn_ext2;
            value += attn_ext2 * attn_ext2 * this.extrapolate(xsv_ext2, ysv_ext1, zsv_ext2, dx_ext2, dy_ext1, dz_ext2);
        }
        return value / 103.0;
    }
    
    public double eval(final double x, final double y, final double z, final double w) {
        final double stretchOffset = (x + y + z + w) * -0.138196601125011;
        final double xs = x + stretchOffset;
        final double ys = y + stretchOffset;
        final double zs = z + stretchOffset;
        final double ws = w + stretchOffset;
        final int xsb = fastFloor(xs);
        final int ysb = fastFloor(ys);
        final int zsb = fastFloor(zs);
        final int wsb = fastFloor(ws);
        final double squishOffset = (xsb + ysb + zsb + wsb) * 0.309016994374947;
        final double xb = xsb + squishOffset;
        final double yb = ysb + squishOffset;
        final double zb = zsb + squishOffset;
        final double wb = wsb + squishOffset;
        final double xins = xs - xsb;
        final double yins = ys - ysb;
        final double zins = zs - zsb;
        final double wins = ws - wsb;
        final double inSum = xins + yins + zins + wins;
        double dx0 = x - xb;
        double dy0 = y - yb;
        double dz0 = z - zb;
        double dw0 = w - wb;
        double value = 0.0;
        int xsv_ext0;
        int xsv_ext3;
        int xsv_ext2;
        double dx_ext0;
        double dx_ext3;
        double dx_ext2;
        int ysv_ext3;
        int ysv_ext2;
        int ysv_ext1;
        double dy_ext3;
        double dy_ext2;
        double dy_ext1;
        int zsv_ext3;
        int zsv_ext2;
        int zsv_ext1;
        double dz_ext3;
        double dz_ext2;
        double dz_ext1;
        int wsv_ext2;
        int wsv_ext1;
        int wsv_ext3;
        double dw_ext2;
        double dw_ext1;
        double dw_ext3;
        if (inSum <= 1.0) {
            byte aPoint = 1;
            double aScore = xins;
            byte bPoint = 2;
            double bScore = yins;
            if (aScore >= bScore && zins > bScore) {
                bScore = zins;
                bPoint = 4;
            }
            else if (aScore < bScore && zins > aScore) {
                aScore = zins;
                aPoint = 4;
            }
            if (aScore >= bScore && wins > bScore) {
                bScore = wins;
                bPoint = 8;
            }
            else if (aScore < bScore && wins > aScore) {
                aScore = wins;
                aPoint = 8;
            }
            final double uins = 1.0 - inSum;
            if (uins > aScore || uins > bScore) {
                final byte c = (bScore > aScore) ? bPoint : aPoint;
                if ((c & 0x1) == 0x0) {
                    xsv_ext0 = xsb - 1;
                    xsv_ext2 = (xsv_ext3 = xsb);
                    dx_ext0 = dx0 + 1.0;
                    dx_ext2 = (dx_ext3 = dx0);
                }
                else {
                    xsv_ext3 = (xsv_ext0 = (xsv_ext2 = xsb + 1));
                    dx_ext3 = (dx_ext0 = (dx_ext2 = dx0 - 1.0));
                }
                if ((c & 0x2) == 0x0) {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb));
                    dy_ext1 = (dy_ext2 = (dy_ext3 = dy0));
                    if ((c & 0x1) == 0x1) {
                        --ysv_ext2;
                        ++dy_ext2;
                    }
                    else {
                        --ysv_ext1;
                        ++dy_ext1;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb + 1));
                    dy_ext1 = (dy_ext2 = (dy_ext3 = dy0 - 1.0));
                }
                if ((c & 0x4) == 0x0) {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb));
                    dz_ext1 = (dz_ext2 = (dz_ext3 = dz0));
                    if ((c & 0x3) != 0x0) {
                        if ((c & 0x3) == 0x3) {
                            --zsv_ext2;
                            ++dz_ext2;
                        }
                        else {
                            --zsv_ext1;
                            ++dz_ext1;
                        }
                    }
                    else {
                        --zsv_ext3;
                        ++dz_ext3;
                    }
                }
                else {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb + 1));
                    dz_ext1 = (dz_ext2 = (dz_ext3 = dz0 - 1.0));
                }
                if ((c & 0x8) == 0x0) {
                    wsv_ext1 = (wsv_ext2 = wsb);
                    wsv_ext3 = wsb - 1;
                    dw_ext1 = (dw_ext2 = dw0);
                    dw_ext3 = dw0 + 1.0;
                }
                else {
                    wsv_ext1 = (wsv_ext2 = (wsv_ext3 = wsb + 1));
                    dw_ext1 = (dw_ext2 = (dw_ext3 = dw0 - 1.0));
                }
            }
            else {
                final byte c = (byte)(aPoint | bPoint);
                if ((c & 0x1) == 0x0) {
                    xsv_ext2 = (xsv_ext0 = xsb);
                    xsv_ext3 = xsb - 1;
                    dx_ext0 = dx0 - 0.618033988749894;
                    dx_ext3 = dx0 + 1.0 - 0.309016994374947;
                    dx_ext2 = dx0 - 0.309016994374947;
                }
                else {
                    xsv_ext3 = (xsv_ext0 = (xsv_ext2 = xsb + 1));
                    dx_ext0 = dx0 - 1.0 - 0.618033988749894;
                    dx_ext2 = (dx_ext3 = dx0 - 1.0 - 0.309016994374947);
                }
                if ((c & 0x2) == 0x0) {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb));
                    dy_ext2 = dy0 - 0.618033988749894;
                    dy_ext3 = (dy_ext1 = dy0 - 0.309016994374947);
                    if ((c & 0x1) == 0x1) {
                        --ysv_ext1;
                        ++dy_ext1;
                    }
                    else {
                        --ysv_ext3;
                        ++dy_ext3;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb + 1));
                    dy_ext2 = dy0 - 1.0 - 0.618033988749894;
                    dy_ext3 = (dy_ext1 = dy0 - 1.0 - 0.309016994374947);
                }
                if ((c & 0x4) == 0x0) {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb));
                    dz_ext2 = dz0 - 0.618033988749894;
                    dz_ext3 = (dz_ext1 = dz0 - 0.309016994374947);
                    if ((c & 0x3) == 0x3) {
                        --zsv_ext1;
                        ++dz_ext1;
                    }
                    else {
                        --zsv_ext3;
                        ++dz_ext3;
                    }
                }
                else {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb + 1));
                    dz_ext2 = dz0 - 1.0 - 0.618033988749894;
                    dz_ext3 = (dz_ext1 = dz0 - 1.0 - 0.309016994374947);
                }
                if ((c & 0x8) == 0x0) {
                    wsv_ext1 = (wsv_ext2 = wsb);
                    wsv_ext3 = wsb - 1;
                    dw_ext2 = dw0 - 0.618033988749894;
                    dw_ext1 = dw0 - 0.309016994374947;
                    dw_ext3 = dw0 + 1.0 - 0.309016994374947;
                }
                else {
                    wsv_ext1 = (wsv_ext2 = (wsv_ext3 = wsb + 1));
                    dw_ext2 = dw0 - 1.0 - 0.618033988749894;
                    dw_ext3 = (dw_ext1 = dw0 - 1.0 - 0.309016994374947);
                }
            }
            double attn0 = 2.0 - dx0 * dx0 - dy0 * dy0 - dz0 * dz0 - dw0 * dw0;
            if (attn0 > 0.0) {
                attn0 *= attn0;
                value += attn0 * attn0 * this.extrapolate(xsb + 0, ysb + 0, zsb + 0, wsb + 0, dx0, dy0, dz0, dw0);
            }
            final double dx2 = dx0 - 1.0 - 0.309016994374947;
            final double dy2 = dy0 - 0.0 - 0.309016994374947;
            final double dz2 = dz0 - 0.0 - 0.309016994374947;
            final double dw2 = dw0 - 0.0 - 0.309016994374947;
            double attn2 = 2.0 - dx2 * dx2 - dy2 * dy2 - dz2 * dz2 - dw2 * dw2;
            if (attn2 > 0.0) {
                attn2 *= attn2;
                value += attn2 * attn2 * this.extrapolate(xsb + 1, ysb + 0, zsb + 0, wsb + 0, dx2, dy2, dz2, dw2);
            }
            final double dx3 = dx0 - 0.0 - 0.309016994374947;
            final double dy3 = dy0 - 1.0 - 0.309016994374947;
            final double dz3 = dz2;
            final double dw3 = dw2;
            double attn3 = 2.0 - dx3 * dx3 - dy3 * dy3 - dz3 * dz3 - dw3 * dw3;
            if (attn3 > 0.0) {
                attn3 *= attn3;
                value += attn3 * attn3 * this.extrapolate(xsb + 0, ysb + 1, zsb + 0, wsb + 0, dx3, dy3, dz3, dw3);
            }
            final double dx4 = dx3;
            final double dy4 = dy2;
            final double dz4 = dz0 - 1.0 - 0.309016994374947;
            final double dw4 = dw2;
            double attn4 = 2.0 - dx4 * dx4 - dy4 * dy4 - dz4 * dz4 - dw4 * dw4;
            if (attn4 > 0.0) {
                attn4 *= attn4;
                value += attn4 * attn4 * this.extrapolate(xsb + 0, ysb + 0, zsb + 1, wsb + 0, dx4, dy4, dz4, dw4);
            }
            final double dx5 = dx3;
            final double dy5 = dy2;
            final double dz5 = dz2;
            final double dw5 = dw0 - 1.0 - 0.309016994374947;
            double attn5 = 2.0 - dx5 * dx5 - dy5 * dy5 - dz5 * dz5 - dw5 * dw5;
            if (attn5 > 0.0) {
                attn5 *= attn5;
                value += attn5 * attn5 * this.extrapolate(xsb + 0, ysb + 0, zsb + 0, wsb + 1, dx5, dy5, dz5, dw5);
            }
        }
        else if (inSum >= 3.0) {
            byte aPoint = 14;
            double aScore = xins;
            byte bPoint = 13;
            double bScore = yins;
            if (aScore <= bScore && zins < bScore) {
                bScore = zins;
                bPoint = 11;
            }
            else if (aScore > bScore && zins < aScore) {
                aScore = zins;
                aPoint = 11;
            }
            if (aScore <= bScore && wins < bScore) {
                bScore = wins;
                bPoint = 7;
            }
            else if (aScore > bScore && wins < aScore) {
                aScore = wins;
                aPoint = 7;
            }
            final double uins = 4.0 - inSum;
            if (uins < aScore || uins < bScore) {
                final byte c = (bScore < aScore) ? bPoint : aPoint;
                if ((c & 0x1) != 0x0) {
                    xsv_ext0 = xsb + 2;
                    xsv_ext2 = (xsv_ext3 = xsb + 1);
                    dx_ext0 = dx0 - 2.0 - 1.236067977499788;
                    dx_ext2 = (dx_ext3 = dx0 - 1.0 - 1.236067977499788);
                }
                else {
                    xsv_ext3 = (xsv_ext0 = (xsv_ext2 = xsb));
                    dx_ext3 = (dx_ext0 = (dx_ext2 = dx0 - 1.236067977499788));
                }
                if ((c & 0x2) != 0x0) {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb + 1));
                    dy_ext1 = (dy_ext2 = (dy_ext3 = dy0 - 1.0 - 1.236067977499788));
                    if ((c & 0x1) != 0x0) {
                        ++ysv_ext1;
                        --dy_ext1;
                    }
                    else {
                        ++ysv_ext2;
                        --dy_ext2;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb));
                    dy_ext1 = (dy_ext2 = (dy_ext3 = dy0 - 1.236067977499788));
                }
                if ((c & 0x4) != 0x0) {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb + 1));
                    dz_ext1 = (dz_ext2 = (dz_ext3 = dz0 - 1.0 - 1.236067977499788));
                    if ((c & 0x3) != 0x3) {
                        if ((c & 0x3) == 0x0) {
                            ++zsv_ext2;
                            --dz_ext2;
                        }
                        else {
                            ++zsv_ext1;
                            --dz_ext1;
                        }
                    }
                    else {
                        ++zsv_ext3;
                        --dz_ext3;
                    }
                }
                else {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb));
                    dz_ext1 = (dz_ext2 = (dz_ext3 = dz0 - 1.236067977499788));
                }
                if ((c & 0x8) != 0x0) {
                    wsv_ext1 = (wsv_ext2 = wsb + 1);
                    wsv_ext3 = wsb + 2;
                    dw_ext1 = (dw_ext2 = dw0 - 1.0 - 1.236067977499788);
                    dw_ext3 = dw0 - 2.0 - 1.236067977499788;
                }
                else {
                    wsv_ext1 = (wsv_ext2 = (wsv_ext3 = wsb));
                    dw_ext1 = (dw_ext2 = (dw_ext3 = dw0 - 1.236067977499788));
                }
            }
            else {
                final byte c = (byte)(aPoint & bPoint);
                if ((c & 0x1) != 0x0) {
                    xsv_ext2 = (xsv_ext0 = xsb + 1);
                    xsv_ext3 = xsb + 2;
                    dx_ext0 = dx0 - 1.0 - 0.618033988749894;
                    dx_ext3 = dx0 - 2.0 - 0.927050983124841;
                    dx_ext2 = dx0 - 1.0 - 0.927050983124841;
                }
                else {
                    xsv_ext3 = (xsv_ext0 = (xsv_ext2 = xsb));
                    dx_ext0 = dx0 - 0.618033988749894;
                    dx_ext2 = (dx_ext3 = dx0 - 0.927050983124841);
                }
                if ((c & 0x2) != 0x0) {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb + 1));
                    dy_ext2 = dy0 - 1.0 - 0.618033988749894;
                    dy_ext3 = (dy_ext1 = dy0 - 1.0 - 0.927050983124841);
                    if ((c & 0x1) != 0x0) {
                        ++ysv_ext3;
                        --dy_ext3;
                    }
                    else {
                        ++ysv_ext1;
                        --dy_ext1;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = (ysv_ext3 = ysb));
                    dy_ext2 = dy0 - 0.618033988749894;
                    dy_ext3 = (dy_ext1 = dy0 - 0.927050983124841);
                }
                if ((c & 0x4) != 0x0) {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb + 1));
                    dz_ext2 = dz0 - 1.0 - 0.618033988749894;
                    dz_ext3 = (dz_ext1 = dz0 - 1.0 - 0.927050983124841);
                    if ((c & 0x3) != 0x0) {
                        ++zsv_ext3;
                        --dz_ext3;
                    }
                    else {
                        ++zsv_ext1;
                        --dz_ext1;
                    }
                }
                else {
                    zsv_ext1 = (zsv_ext2 = (zsv_ext3 = zsb));
                    dz_ext2 = dz0 - 0.618033988749894;
                    dz_ext3 = (dz_ext1 = dz0 - 0.927050983124841);
                }
                if ((c & 0x8) != 0x0) {
                    wsv_ext1 = (wsv_ext2 = wsb + 1);
                    wsv_ext3 = wsb + 2;
                    dw_ext2 = dw0 - 1.0 - 0.618033988749894;
                    dw_ext1 = dw0 - 1.0 - 0.927050983124841;
                    dw_ext3 = dw0 - 2.0 - 0.927050983124841;
                }
                else {
                    wsv_ext1 = (wsv_ext2 = (wsv_ext3 = wsb));
                    dw_ext2 = dw0 - 0.618033988749894;
                    dw_ext3 = (dw_ext1 = dw0 - 0.927050983124841);
                }
            }
            final double dx6 = dx0 - 1.0 - 0.927050983124841;
            final double dy6 = dy0 - 1.0 - 0.927050983124841;
            final double dz6 = dz0 - 1.0 - 0.927050983124841;
            final double dw6 = dw0 - 0.927050983124841;
            double attn6 = 2.0 - dx6 * dx6 - dy6 * dy6 - dz6 * dz6 - dw6 * dw6;
            if (attn6 > 0.0) {
                attn6 *= attn6;
                value += attn6 * attn6 * this.extrapolate(xsb + 1, ysb + 1, zsb + 1, wsb + 0, dx6, dy6, dz6, dw6);
            }
            final double dx7 = dx6;
            final double dy7 = dy6;
            final double dz7 = dz0 - 0.927050983124841;
            final double dw7 = dw0 - 1.0 - 0.927050983124841;
            double attn7 = 2.0 - dx7 * dx7 - dy7 * dy7 - dz7 * dz7 - dw7 * dw7;
            if (attn7 > 0.0) {
                attn7 *= attn7;
                value += attn7 * attn7 * this.extrapolate(xsb + 1, ysb + 1, zsb + 0, wsb + 1, dx7, dy7, dz7, dw7);
            }
            final double dx8 = dx6;
            final double dy8 = dy0 - 0.927050983124841;
            final double dz8 = dz6;
            final double dw8 = dw7;
            double attn8 = 2.0 - dx8 * dx8 - dy8 * dy8 - dz8 * dz8 - dw8 * dw8;
            if (attn8 > 0.0) {
                attn8 *= attn8;
                value += attn8 * attn8 * this.extrapolate(xsb + 1, ysb + 0, zsb + 1, wsb + 1, dx8, dy8, dz8, dw8);
            }
            final double dx9 = dx0 - 0.927050983124841;
            final double dz9 = dz6;
            final double dy9 = dy6;
            final double dw9 = dw7;
            double attn9 = 2.0 - dx9 * dx9 - dy9 * dy9 - dz9 * dz9 - dw9 * dw9;
            if (attn9 > 0.0) {
                attn9 *= attn9;
                value += attn9 * attn9 * this.extrapolate(xsb + 0, ysb + 1, zsb + 1, wsb + 1, dx9, dy9, dz9, dw9);
            }
            dx0 = dx0 - 1.0 - 1.236067977499788;
            dy0 = dy0 - 1.0 - 1.236067977499788;
            dz0 = dz0 - 1.0 - 1.236067977499788;
            dw0 = dw0 - 1.0 - 1.236067977499788;
            double attn10 = 2.0 - dx0 * dx0 - dy0 * dy0 - dz0 * dz0 - dw0 * dw0;
            if (attn10 > 0.0) {
                attn10 *= attn10;
                value += attn10 * attn10 * this.extrapolate(xsb + 1, ysb + 1, zsb + 1, wsb + 1, dx0, dy0, dz0, dw0);
            }
        }
        else if (inSum <= 2.0) {
            boolean aIsBiggerSide = true;
            boolean bIsBiggerSide = true;
            double aScore2;
            byte aPoint2;
            if (xins + yins > zins + wins) {
                aScore2 = xins + yins;
                aPoint2 = 3;
            }
            else {
                aScore2 = zins + wins;
                aPoint2 = 12;
            }
            double bScore;
            byte bPoint2;
            if (xins + zins > yins + wins) {
                bScore = xins + zins;
                bPoint2 = 5;
            }
            else {
                bScore = yins + wins;
                bPoint2 = 10;
            }
            if (xins + wins > yins + zins) {
                final double score = xins + wins;
                if (aScore2 >= bScore && score > bScore) {
                    bScore = score;
                    bPoint2 = 9;
                }
                else if (aScore2 < bScore && score > aScore2) {
                    aScore2 = score;
                    aPoint2 = 9;
                }
            }
            else {
                final double score = yins + zins;
                if (aScore2 >= bScore && score > bScore) {
                    bScore = score;
                    bPoint2 = 6;
                }
                else if (aScore2 < bScore && score > aScore2) {
                    aScore2 = score;
                    aPoint2 = 6;
                }
            }
            final double p1 = 2.0 - inSum + xins;
            if (aScore2 >= bScore && p1 > bScore) {
                bScore = p1;
                bPoint2 = 1;
                bIsBiggerSide = false;
            }
            else if (aScore2 < bScore && p1 > aScore2) {
                aScore2 = p1;
                aPoint2 = 1;
                aIsBiggerSide = false;
            }
            final double p2 = 2.0 - inSum + yins;
            if (aScore2 >= bScore && p2 > bScore) {
                bScore = p2;
                bPoint2 = 2;
                bIsBiggerSide = false;
            }
            else if (aScore2 < bScore && p2 > aScore2) {
                aScore2 = p2;
                aPoint2 = 2;
                aIsBiggerSide = false;
            }
            final double p3 = 2.0 - inSum + zins;
            if (aScore2 >= bScore && p3 > bScore) {
                bScore = p3;
                bPoint2 = 4;
                bIsBiggerSide = false;
            }
            else if (aScore2 < bScore && p3 > aScore2) {
                aScore2 = p3;
                aPoint2 = 4;
                aIsBiggerSide = false;
            }
            final double p4 = 2.0 - inSum + wins;
            if (aScore2 >= bScore && p4 > bScore) {
                bScore = p4;
                bPoint2 = 8;
                bIsBiggerSide = false;
            }
            else if (aScore2 < bScore && p4 > aScore2) {
                aScore2 = p4;
                aPoint2 = 8;
                aIsBiggerSide = false;
            }
            if (aIsBiggerSide == bIsBiggerSide) {
                if (aIsBiggerSide) {
                    final byte c2 = (byte)(aPoint2 | bPoint2);
                    final byte c3 = (byte)(aPoint2 & bPoint2);
                    if ((c2 & 0x1) == 0x0) {
                        xsv_ext0 = xsb;
                        xsv_ext3 = xsb - 1;
                        dx_ext0 = dx0 - 0.927050983124841;
                        dx_ext3 = dx0 + 1.0 - 0.618033988749894;
                    }
                    else {
                        xsv_ext3 = (xsv_ext0 = xsb + 1);
                        dx_ext0 = dx0 - 1.0 - 0.927050983124841;
                        dx_ext3 = dx0 - 1.0 - 0.618033988749894;
                    }
                    if ((c2 & 0x2) == 0x0) {
                        ysv_ext2 = ysb;
                        ysv_ext1 = ysb - 1;
                        dy_ext2 = dy0 - 0.927050983124841;
                        dy_ext1 = dy0 + 1.0 - 0.618033988749894;
                    }
                    else {
                        ysv_ext1 = (ysv_ext2 = ysb + 1);
                        dy_ext2 = dy0 - 1.0 - 0.927050983124841;
                        dy_ext1 = dy0 - 1.0 - 0.618033988749894;
                    }
                    if ((c2 & 0x4) == 0x0) {
                        zsv_ext2 = zsb;
                        zsv_ext1 = zsb - 1;
                        dz_ext2 = dz0 - 0.927050983124841;
                        dz_ext1 = dz0 + 1.0 - 0.618033988749894;
                    }
                    else {
                        zsv_ext1 = (zsv_ext2 = zsb + 1);
                        dz_ext2 = dz0 - 1.0 - 0.927050983124841;
                        dz_ext1 = dz0 - 1.0 - 0.618033988749894;
                    }
                    if ((c2 & 0x8) == 0x0) {
                        wsv_ext2 = wsb;
                        wsv_ext1 = wsb - 1;
                        dw_ext2 = dw0 - 0.927050983124841;
                        dw_ext1 = dw0 + 1.0 - 0.618033988749894;
                    }
                    else {
                        wsv_ext1 = (wsv_ext2 = wsb + 1);
                        dw_ext2 = dw0 - 1.0 - 0.927050983124841;
                        dw_ext1 = dw0 - 1.0 - 0.618033988749894;
                    }
                    xsv_ext2 = xsb;
                    ysv_ext3 = ysb;
                    zsv_ext3 = zsb;
                    wsv_ext3 = wsb;
                    dx_ext2 = dx0 - 0.618033988749894;
                    dy_ext3 = dy0 - 0.618033988749894;
                    dz_ext3 = dz0 - 0.618033988749894;
                    dw_ext3 = dw0 - 0.618033988749894;
                    if ((c3 & 0x1) != 0x0) {
                        xsv_ext2 += 2;
                        dx_ext2 -= 2.0;
                    }
                    else if ((c3 & 0x2) != 0x0) {
                        ysv_ext3 += 2;
                        dy_ext3 -= 2.0;
                    }
                    else if ((c3 & 0x4) != 0x0) {
                        zsv_ext3 += 2;
                        dz_ext3 -= 2.0;
                    }
                    else {
                        wsv_ext3 += 2;
                        dw_ext3 -= 2.0;
                    }
                }
                else {
                    xsv_ext2 = xsb;
                    ysv_ext3 = ysb;
                    zsv_ext3 = zsb;
                    wsv_ext3 = wsb;
                    dx_ext2 = dx0;
                    dy_ext3 = dy0;
                    dz_ext3 = dz0;
                    dw_ext3 = dw0;
                    final byte c4 = (byte)(aPoint2 | bPoint2);
                    if ((c4 & 0x1) == 0x0) {
                        xsv_ext0 = xsb - 1;
                        xsv_ext3 = xsb;
                        dx_ext0 = dx0 + 1.0 - 0.309016994374947;
                        dx_ext3 = dx0 - 0.309016994374947;
                    }
                    else {
                        xsv_ext3 = (xsv_ext0 = xsb + 1);
                        dx_ext3 = (dx_ext0 = dx0 - 1.0 - 0.309016994374947);
                    }
                    if ((c4 & 0x2) == 0x0) {
                        ysv_ext1 = (ysv_ext2 = ysb);
                        dy_ext1 = (dy_ext2 = dy0 - 0.309016994374947);
                        if ((c4 & 0x1) == 0x1) {
                            --ysv_ext2;
                            ++dy_ext2;
                        }
                        else {
                            --ysv_ext1;
                            ++dy_ext1;
                        }
                    }
                    else {
                        ysv_ext1 = (ysv_ext2 = ysb + 1);
                        dy_ext1 = (dy_ext2 = dy0 - 1.0 - 0.309016994374947);
                    }
                    if ((c4 & 0x4) == 0x0) {
                        zsv_ext1 = (zsv_ext2 = zsb);
                        dz_ext1 = (dz_ext2 = dz0 - 0.309016994374947);
                        if ((c4 & 0x3) == 0x3) {
                            --zsv_ext2;
                            ++dz_ext2;
                        }
                        else {
                            --zsv_ext1;
                            ++dz_ext1;
                        }
                    }
                    else {
                        zsv_ext1 = (zsv_ext2 = zsb + 1);
                        dz_ext1 = (dz_ext2 = dz0 - 1.0 - 0.309016994374947);
                    }
                    if ((c4 & 0x8) == 0x0) {
                        wsv_ext2 = wsb;
                        wsv_ext1 = wsb - 1;
                        dw_ext2 = dw0 - 0.309016994374947;
                        dw_ext1 = dw0 + 1.0 - 0.309016994374947;
                    }
                    else {
                        wsv_ext1 = (wsv_ext2 = wsb + 1);
                        dw_ext1 = (dw_ext2 = dw0 - 1.0 - 0.309016994374947);
                    }
                }
            }
            else {
                byte c2;
                byte c3;
                if (aIsBiggerSide) {
                    c2 = aPoint2;
                    c3 = bPoint2;
                }
                else {
                    c2 = bPoint2;
                    c3 = aPoint2;
                }
                if ((c2 & 0x1) == 0x0) {
                    xsv_ext0 = xsb - 1;
                    xsv_ext3 = xsb;
                    dx_ext0 = dx0 + 1.0 - 0.309016994374947;
                    dx_ext3 = dx0 - 0.309016994374947;
                }
                else {
                    xsv_ext3 = (xsv_ext0 = xsb + 1);
                    dx_ext3 = (dx_ext0 = dx0 - 1.0 - 0.309016994374947);
                }
                if ((c2 & 0x2) == 0x0) {
                    ysv_ext1 = (ysv_ext2 = ysb);
                    dy_ext1 = (dy_ext2 = dy0 - 0.309016994374947);
                    if ((c2 & 0x1) == 0x1) {
                        --ysv_ext2;
                        ++dy_ext2;
                    }
                    else {
                        --ysv_ext1;
                        ++dy_ext1;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = ysb + 1);
                    dy_ext1 = (dy_ext2 = dy0 - 1.0 - 0.309016994374947);
                }
                if ((c2 & 0x4) == 0x0) {
                    zsv_ext1 = (zsv_ext2 = zsb);
                    dz_ext1 = (dz_ext2 = dz0 - 0.309016994374947);
                    if ((c2 & 0x3) == 0x3) {
                        --zsv_ext2;
                        ++dz_ext2;
                    }
                    else {
                        --zsv_ext1;
                        ++dz_ext1;
                    }
                }
                else {
                    zsv_ext1 = (zsv_ext2 = zsb + 1);
                    dz_ext1 = (dz_ext2 = dz0 - 1.0 - 0.309016994374947);
                }
                if ((c2 & 0x8) == 0x0) {
                    wsv_ext2 = wsb;
                    wsv_ext1 = wsb - 1;
                    dw_ext2 = dw0 - 0.309016994374947;
                    dw_ext1 = dw0 + 1.0 - 0.309016994374947;
                }
                else {
                    wsv_ext1 = (wsv_ext2 = wsb + 1);
                    dw_ext1 = (dw_ext2 = dw0 - 1.0 - 0.309016994374947);
                }
                xsv_ext2 = xsb;
                ysv_ext3 = ysb;
                zsv_ext3 = zsb;
                wsv_ext3 = wsb;
                dx_ext2 = dx0 - 0.618033988749894;
                dy_ext3 = dy0 - 0.618033988749894;
                dz_ext3 = dz0 - 0.618033988749894;
                dw_ext3 = dw0 - 0.618033988749894;
                if ((c3 & 0x1) != 0x0) {
                    xsv_ext2 += 2;
                    dx_ext2 -= 2.0;
                }
                else if ((c3 & 0x2) != 0x0) {
                    ysv_ext3 += 2;
                    dy_ext3 -= 2.0;
                }
                else if ((c3 & 0x4) != 0x0) {
                    zsv_ext3 += 2;
                    dz_ext3 -= 2.0;
                }
                else {
                    wsv_ext3 += 2;
                    dw_ext3 -= 2.0;
                }
            }
            final double dx10 = dx0 - 1.0 - 0.309016994374947;
            final double dy10 = dy0 - 0.0 - 0.309016994374947;
            final double dz10 = dz0 - 0.0 - 0.309016994374947;
            final double dw10 = dw0 - 0.0 - 0.309016994374947;
            double attn11 = 2.0 - dx10 * dx10 - dy10 * dy10 - dz10 * dz10 - dw10 * dw10;
            if (attn11 > 0.0) {
                attn11 *= attn11;
                value += attn11 * attn11 * this.extrapolate(xsb + 1, ysb + 0, zsb + 0, wsb + 0, dx10, dy10, dz10, dw10);
            }
            final double dx11 = dx0 - 0.0 - 0.309016994374947;
            final double dy11 = dy0 - 1.0 - 0.309016994374947;
            final double dz11 = dz10;
            final double dw11 = dw10;
            double attn12 = 2.0 - dx11 * dx11 - dy11 * dy11 - dz11 * dz11 - dw11 * dw11;
            if (attn12 > 0.0) {
                attn12 *= attn12;
                value += attn12 * attn12 * this.extrapolate(xsb + 0, ysb + 1, zsb + 0, wsb + 0, dx11, dy11, dz11, dw11);
            }
            final double dx12 = dx11;
            final double dy12 = dy10;
            final double dz12 = dz0 - 1.0 - 0.309016994374947;
            final double dw12 = dw10;
            double attn13 = 2.0 - dx12 * dx12 - dy12 * dy12 - dz12 * dz12 - dw12 * dw12;
            if (attn13 > 0.0) {
                attn13 *= attn13;
                value += attn13 * attn13 * this.extrapolate(xsb + 0, ysb + 0, zsb + 1, wsb + 0, dx12, dy12, dz12, dw12);
            }
            final double dx13 = dx11;
            final double dy13 = dy10;
            final double dz13 = dz10;
            final double dw13 = dw0 - 1.0 - 0.309016994374947;
            double attn14 = 2.0 - dx13 * dx13 - dy13 * dy13 - dz13 * dz13 - dw13 * dw13;
            if (attn14 > 0.0) {
                attn14 *= attn14;
                value += attn14 * attn14 * this.extrapolate(xsb + 0, ysb + 0, zsb + 0, wsb + 1, dx13, dy13, dz13, dw13);
            }
            final double dx14 = dx0 - 1.0 - 0.618033988749894;
            final double dy14 = dy0 - 1.0 - 0.618033988749894;
            final double dz14 = dz0 - 0.0 - 0.618033988749894;
            final double dw14 = dw0 - 0.0 - 0.618033988749894;
            double attn15 = 2.0 - dx14 * dx14 - dy14 * dy14 - dz14 * dz14 - dw14 * dw14;
            if (attn15 > 0.0) {
                attn15 *= attn15;
                value += attn15 * attn15 * this.extrapolate(xsb + 1, ysb + 1, zsb + 0, wsb + 0, dx14, dy14, dz14, dw14);
            }
            final double dx15 = dx0 - 1.0 - 0.618033988749894;
            final double dy15 = dy0 - 0.0 - 0.618033988749894;
            final double dz15 = dz0 - 1.0 - 0.618033988749894;
            final double dw15 = dw0 - 0.0 - 0.618033988749894;
            double attn16 = 2.0 - dx15 * dx15 - dy15 * dy15 - dz15 * dz15 - dw15 * dw15;
            if (attn16 > 0.0) {
                attn16 *= attn16;
                value += attn16 * attn16 * this.extrapolate(xsb + 1, ysb + 0, zsb + 1, wsb + 0, dx15, dy15, dz15, dw15);
            }
            final double dx16 = dx0 - 1.0 - 0.618033988749894;
            final double dy16 = dy0 - 0.0 - 0.618033988749894;
            final double dz16 = dz0 - 0.0 - 0.618033988749894;
            final double dw16 = dw0 - 1.0 - 0.618033988749894;
            double attn17 = 2.0 - dx16 * dx16 - dy16 * dy16 - dz16 * dz16 - dw16 * dw16;
            if (attn17 > 0.0) {
                attn17 *= attn17;
                value += attn17 * attn17 * this.extrapolate(xsb + 1, ysb + 0, zsb + 0, wsb + 1, dx16, dy16, dz16, dw16);
            }
            final double dx17 = dx0 - 0.0 - 0.618033988749894;
            final double dy17 = dy0 - 1.0 - 0.618033988749894;
            final double dz17 = dz0 - 1.0 - 0.618033988749894;
            final double dw17 = dw0 - 0.0 - 0.618033988749894;
            double attn18 = 2.0 - dx17 * dx17 - dy17 * dy17 - dz17 * dz17 - dw17 * dw17;
            if (attn18 > 0.0) {
                attn18 *= attn18;
                value += attn18 * attn18 * this.extrapolate(xsb + 0, ysb + 1, zsb + 1, wsb + 0, dx17, dy17, dz17, dw17);
            }
            final double dx18 = dx0 - 0.0 - 0.618033988749894;
            final double dy18 = dy0 - 1.0 - 0.618033988749894;
            final double dz18 = dz0 - 0.0 - 0.618033988749894;
            final double dw18 = dw0 - 1.0 - 0.618033988749894;
            double attn19 = 2.0 - dx18 * dx18 - dy18 * dy18 - dz18 * dz18 - dw18 * dw18;
            if (attn19 > 0.0) {
                attn19 *= attn19;
                value += attn19 * attn19 * this.extrapolate(xsb + 0, ysb + 1, zsb + 0, wsb + 1, dx18, dy18, dz18, dw18);
            }
            final double dx19 = dx0 - 0.0 - 0.618033988749894;
            final double dy19 = dy0 - 0.0 - 0.618033988749894;
            final double dz19 = dz0 - 1.0 - 0.618033988749894;
            final double dw19 = dw0 - 1.0 - 0.618033988749894;
            double attn20 = 2.0 - dx19 * dx19 - dy19 * dy19 - dz19 * dz19 - dw19 * dw19;
            if (attn20 > 0.0) {
                attn20 *= attn20;
                value += attn20 * attn20 * this.extrapolate(xsb + 0, ysb + 0, zsb + 1, wsb + 1, dx19, dy19, dz19, dw19);
            }
        }
        else {
            boolean aIsBiggerSide = true;
            boolean bIsBiggerSide = true;
            double aScore2;
            byte aPoint2;
            if (xins + yins < zins + wins) {
                aScore2 = xins + yins;
                aPoint2 = 12;
            }
            else {
                aScore2 = zins + wins;
                aPoint2 = 3;
            }
            double bScore;
            byte bPoint2;
            if (xins + zins < yins + wins) {
                bScore = xins + zins;
                bPoint2 = 10;
            }
            else {
                bScore = yins + wins;
                bPoint2 = 5;
            }
            if (xins + wins < yins + zins) {
                final double score = xins + wins;
                if (aScore2 <= bScore && score < bScore) {
                    bScore = score;
                    bPoint2 = 6;
                }
                else if (aScore2 > bScore && score < aScore2) {
                    aScore2 = score;
                    aPoint2 = 6;
                }
            }
            else {
                final double score = yins + zins;
                if (aScore2 <= bScore && score < bScore) {
                    bScore = score;
                    bPoint2 = 9;
                }
                else if (aScore2 > bScore && score < aScore2) {
                    aScore2 = score;
                    aPoint2 = 9;
                }
            }
            final double p1 = 3.0 - inSum + xins;
            if (aScore2 <= bScore && p1 < bScore) {
                bScore = p1;
                bPoint2 = 14;
                bIsBiggerSide = false;
            }
            else if (aScore2 > bScore && p1 < aScore2) {
                aScore2 = p1;
                aPoint2 = 14;
                aIsBiggerSide = false;
            }
            final double p2 = 3.0 - inSum + yins;
            if (aScore2 <= bScore && p2 < bScore) {
                bScore = p2;
                bPoint2 = 13;
                bIsBiggerSide = false;
            }
            else if (aScore2 > bScore && p2 < aScore2) {
                aScore2 = p2;
                aPoint2 = 13;
                aIsBiggerSide = false;
            }
            final double p3 = 3.0 - inSum + zins;
            if (aScore2 <= bScore && p3 < bScore) {
                bScore = p3;
                bPoint2 = 11;
                bIsBiggerSide = false;
            }
            else if (aScore2 > bScore && p3 < aScore2) {
                aScore2 = p3;
                aPoint2 = 11;
                aIsBiggerSide = false;
            }
            final double p4 = 3.0 - inSum + wins;
            if (aScore2 <= bScore && p4 < bScore) {
                bScore = p4;
                bPoint2 = 7;
                bIsBiggerSide = false;
            }
            else if (aScore2 > bScore && p4 < aScore2) {
                aScore2 = p4;
                aPoint2 = 7;
                aIsBiggerSide = false;
            }
            if (aIsBiggerSide == bIsBiggerSide) {
                if (aIsBiggerSide) {
                    final byte c2 = (byte)(aPoint2 & bPoint2);
                    final byte c3 = (byte)(aPoint2 | bPoint2);
                    xsv_ext3 = (xsv_ext0 = xsb);
                    ysv_ext1 = (ysv_ext2 = ysb);
                    zsv_ext1 = (zsv_ext2 = zsb);
                    wsv_ext1 = (wsv_ext2 = wsb);
                    dx_ext0 = dx0 - 0.309016994374947;
                    dy_ext2 = dy0 - 0.309016994374947;
                    dz_ext2 = dz0 - 0.309016994374947;
                    dw_ext2 = dw0 - 0.309016994374947;
                    dx_ext3 = dx0 - 0.618033988749894;
                    dy_ext1 = dy0 - 0.618033988749894;
                    dz_ext1 = dz0 - 0.618033988749894;
                    dw_ext1 = dw0 - 0.618033988749894;
                    if ((c2 & 0x1) != 0x0) {
                        ++xsv_ext0;
                        --dx_ext0;
                        xsv_ext3 += 2;
                        dx_ext3 -= 2.0;
                    }
                    else if ((c2 & 0x2) != 0x0) {
                        ++ysv_ext2;
                        --dy_ext2;
                        ysv_ext1 += 2;
                        dy_ext1 -= 2.0;
                    }
                    else if ((c2 & 0x4) != 0x0) {
                        ++zsv_ext2;
                        --dz_ext2;
                        zsv_ext1 += 2;
                        dz_ext1 -= 2.0;
                    }
                    else {
                        ++wsv_ext2;
                        --dw_ext2;
                        wsv_ext1 += 2;
                        dw_ext1 -= 2.0;
                    }
                    xsv_ext2 = xsb + 1;
                    ysv_ext3 = ysb + 1;
                    zsv_ext3 = zsb + 1;
                    wsv_ext3 = wsb + 1;
                    dx_ext2 = dx0 - 1.0 - 0.618033988749894;
                    dy_ext3 = dy0 - 1.0 - 0.618033988749894;
                    dz_ext3 = dz0 - 1.0 - 0.618033988749894;
                    dw_ext3 = dw0 - 1.0 - 0.618033988749894;
                    if ((c3 & 0x1) == 0x0) {
                        xsv_ext2 -= 2;
                        dx_ext2 += 2.0;
                    }
                    else if ((c3 & 0x2) == 0x0) {
                        ysv_ext3 -= 2;
                        dy_ext3 += 2.0;
                    }
                    else if ((c3 & 0x4) == 0x0) {
                        zsv_ext3 -= 2;
                        dz_ext3 += 2.0;
                    }
                    else {
                        wsv_ext3 -= 2;
                        dw_ext3 += 2.0;
                    }
                }
                else {
                    xsv_ext2 = xsb + 1;
                    ysv_ext3 = ysb + 1;
                    zsv_ext3 = zsb + 1;
                    wsv_ext3 = wsb + 1;
                    dx_ext2 = dx0 - 1.0 - 1.236067977499788;
                    dy_ext3 = dy0 - 1.0 - 1.236067977499788;
                    dz_ext3 = dz0 - 1.0 - 1.236067977499788;
                    dw_ext3 = dw0 - 1.0 - 1.236067977499788;
                    final byte c4 = (byte)(aPoint2 & bPoint2);
                    if ((c4 & 0x1) != 0x0) {
                        xsv_ext0 = xsb + 2;
                        xsv_ext3 = xsb + 1;
                        dx_ext0 = dx0 - 2.0 - 0.927050983124841;
                        dx_ext3 = dx0 - 1.0 - 0.927050983124841;
                    }
                    else {
                        xsv_ext3 = (xsv_ext0 = xsb);
                        dx_ext3 = (dx_ext0 = dx0 - 0.927050983124841);
                    }
                    if ((c4 & 0x2) != 0x0) {
                        ysv_ext1 = (ysv_ext2 = ysb + 1);
                        dy_ext1 = (dy_ext2 = dy0 - 1.0 - 0.927050983124841);
                        if ((c4 & 0x1) == 0x0) {
                            ++ysv_ext2;
                            --dy_ext2;
                        }
                        else {
                            ++ysv_ext1;
                            --dy_ext1;
                        }
                    }
                    else {
                        ysv_ext1 = (ysv_ext2 = ysb);
                        dy_ext1 = (dy_ext2 = dy0 - 0.927050983124841);
                    }
                    if ((c4 & 0x4) != 0x0) {
                        zsv_ext1 = (zsv_ext2 = zsb + 1);
                        dz_ext1 = (dz_ext2 = dz0 - 1.0 - 0.927050983124841);
                        if ((c4 & 0x3) == 0x0) {
                            ++zsv_ext2;
                            --dz_ext2;
                        }
                        else {
                            ++zsv_ext1;
                            --dz_ext1;
                        }
                    }
                    else {
                        zsv_ext1 = (zsv_ext2 = zsb);
                        dz_ext1 = (dz_ext2 = dz0 - 0.927050983124841);
                    }
                    if ((c4 & 0x8) != 0x0) {
                        wsv_ext2 = wsb + 1;
                        wsv_ext1 = wsb + 2;
                        dw_ext2 = dw0 - 1.0 - 0.927050983124841;
                        dw_ext1 = dw0 - 2.0 - 0.927050983124841;
                    }
                    else {
                        wsv_ext1 = (wsv_ext2 = wsb);
                        dw_ext1 = (dw_ext2 = dw0 - 0.927050983124841);
                    }
                }
            }
            else {
                byte c2;
                byte c3;
                if (aIsBiggerSide) {
                    c2 = aPoint2;
                    c3 = bPoint2;
                }
                else {
                    c2 = bPoint2;
                    c3 = aPoint2;
                }
                if ((c2 & 0x1) != 0x0) {
                    xsv_ext0 = xsb + 2;
                    xsv_ext3 = xsb + 1;
                    dx_ext0 = dx0 - 2.0 - 0.927050983124841;
                    dx_ext3 = dx0 - 1.0 - 0.927050983124841;
                }
                else {
                    xsv_ext3 = (xsv_ext0 = xsb);
                    dx_ext3 = (dx_ext0 = dx0 - 0.927050983124841);
                }
                if ((c2 & 0x2) != 0x0) {
                    ysv_ext1 = (ysv_ext2 = ysb + 1);
                    dy_ext1 = (dy_ext2 = dy0 - 1.0 - 0.927050983124841);
                    if ((c2 & 0x1) == 0x0) {
                        ++ysv_ext2;
                        --dy_ext2;
                    }
                    else {
                        ++ysv_ext1;
                        --dy_ext1;
                    }
                }
                else {
                    ysv_ext1 = (ysv_ext2 = ysb);
                    dy_ext1 = (dy_ext2 = dy0 - 0.927050983124841);
                }
                if ((c2 & 0x4) != 0x0) {
                    zsv_ext1 = (zsv_ext2 = zsb + 1);
                    dz_ext1 = (dz_ext2 = dz0 - 1.0 - 0.927050983124841);
                    if ((c2 & 0x3) == 0x0) {
                        ++zsv_ext2;
                        --dz_ext2;
                    }
                    else {
                        ++zsv_ext1;
                        --dz_ext1;
                    }
                }
                else {
                    zsv_ext1 = (zsv_ext2 = zsb);
                    dz_ext1 = (dz_ext2 = dz0 - 0.927050983124841);
                }
                if ((c2 & 0x8) != 0x0) {
                    wsv_ext2 = wsb + 1;
                    wsv_ext1 = wsb + 2;
                    dw_ext2 = dw0 - 1.0 - 0.927050983124841;
                    dw_ext1 = dw0 - 2.0 - 0.927050983124841;
                }
                else {
                    wsv_ext1 = (wsv_ext2 = wsb);
                    dw_ext1 = (dw_ext2 = dw0 - 0.927050983124841);
                }
                xsv_ext2 = xsb + 1;
                ysv_ext3 = ysb + 1;
                zsv_ext3 = zsb + 1;
                wsv_ext3 = wsb + 1;
                dx_ext2 = dx0 - 1.0 - 0.618033988749894;
                dy_ext3 = dy0 - 1.0 - 0.618033988749894;
                dz_ext3 = dz0 - 1.0 - 0.618033988749894;
                dw_ext3 = dw0 - 1.0 - 0.618033988749894;
                if ((c3 & 0x1) == 0x0) {
                    xsv_ext2 -= 2;
                    dx_ext2 += 2.0;
                }
                else if ((c3 & 0x2) == 0x0) {
                    ysv_ext3 -= 2;
                    dy_ext3 += 2.0;
                }
                else if ((c3 & 0x4) == 0x0) {
                    zsv_ext3 -= 2;
                    dz_ext3 += 2.0;
                }
                else {
                    wsv_ext3 -= 2;
                    dw_ext3 += 2.0;
                }
            }
            final double dx20 = dx0 - 1.0 - 0.927050983124841;
            final double dy20 = dy0 - 1.0 - 0.927050983124841;
            final double dz20 = dz0 - 1.0 - 0.927050983124841;
            final double dw20 = dw0 - 0.927050983124841;
            double attn21 = 2.0 - dx20 * dx20 - dy20 * dy20 - dz20 * dz20 - dw20 * dw20;
            if (attn21 > 0.0) {
                attn21 *= attn21;
                value += attn21 * attn21 * this.extrapolate(xsb + 1, ysb + 1, zsb + 1, wsb + 0, dx20, dy20, dz20, dw20);
            }
            final double dx21 = dx20;
            final double dy21 = dy20;
            final double dz21 = dz0 - 0.927050983124841;
            final double dw21 = dw0 - 1.0 - 0.927050983124841;
            double attn22 = 2.0 - dx21 * dx21 - dy21 * dy21 - dz21 * dz21 - dw21 * dw21;
            if (attn22 > 0.0) {
                attn22 *= attn22;
                value += attn22 * attn22 * this.extrapolate(xsb + 1, ysb + 1, zsb + 0, wsb + 1, dx21, dy21, dz21, dw21);
            }
            final double dx22 = dx20;
            final double dy22 = dy0 - 0.927050983124841;
            final double dz22 = dz20;
            final double dw22 = dw21;
            double attn23 = 2.0 - dx22 * dx22 - dy22 * dy22 - dz22 * dz22 - dw22 * dw22;
            if (attn23 > 0.0) {
                attn23 *= attn23;
                value += attn23 * attn23 * this.extrapolate(xsb + 1, ysb + 0, zsb + 1, wsb + 1, dx22, dy22, dz22, dw22);
            }
            final double dx23 = dx0 - 0.927050983124841;
            final double dz23 = dz20;
            final double dy23 = dy20;
            final double dw23 = dw21;
            double attn24 = 2.0 - dx23 * dx23 - dy23 * dy23 - dz23 * dz23 - dw23 * dw23;
            if (attn24 > 0.0) {
                attn24 *= attn24;
                value += attn24 * attn24 * this.extrapolate(xsb + 0, ysb + 1, zsb + 1, wsb + 1, dx23, dy23, dz23, dw23);
            }
            final double dx14 = dx0 - 1.0 - 0.618033988749894;
            final double dy14 = dy0 - 1.0 - 0.618033988749894;
            final double dz14 = dz0 - 0.0 - 0.618033988749894;
            final double dw14 = dw0 - 0.0 - 0.618033988749894;
            double attn15 = 2.0 - dx14 * dx14 - dy14 * dy14 - dz14 * dz14 - dw14 * dw14;
            if (attn15 > 0.0) {
                attn15 *= attn15;
                value += attn15 * attn15 * this.extrapolate(xsb + 1, ysb + 1, zsb + 0, wsb + 0, dx14, dy14, dz14, dw14);
            }
            final double dx15 = dx0 - 1.0 - 0.618033988749894;
            final double dy15 = dy0 - 0.0 - 0.618033988749894;
            final double dz15 = dz0 - 1.0 - 0.618033988749894;
            final double dw15 = dw0 - 0.0 - 0.618033988749894;
            double attn16 = 2.0 - dx15 * dx15 - dy15 * dy15 - dz15 * dz15 - dw15 * dw15;
            if (attn16 > 0.0) {
                attn16 *= attn16;
                value += attn16 * attn16 * this.extrapolate(xsb + 1, ysb + 0, zsb + 1, wsb + 0, dx15, dy15, dz15, dw15);
            }
            final double dx16 = dx0 - 1.0 - 0.618033988749894;
            final double dy16 = dy0 - 0.0 - 0.618033988749894;
            final double dz16 = dz0 - 0.0 - 0.618033988749894;
            final double dw16 = dw0 - 1.0 - 0.618033988749894;
            double attn17 = 2.0 - dx16 * dx16 - dy16 * dy16 - dz16 * dz16 - dw16 * dw16;
            if (attn17 > 0.0) {
                attn17 *= attn17;
                value += attn17 * attn17 * this.extrapolate(xsb + 1, ysb + 0, zsb + 0, wsb + 1, dx16, dy16, dz16, dw16);
            }
            final double dx17 = dx0 - 0.0 - 0.618033988749894;
            final double dy17 = dy0 - 1.0 - 0.618033988749894;
            final double dz17 = dz0 - 1.0 - 0.618033988749894;
            final double dw17 = dw0 - 0.0 - 0.618033988749894;
            double attn18 = 2.0 - dx17 * dx17 - dy17 * dy17 - dz17 * dz17 - dw17 * dw17;
            if (attn18 > 0.0) {
                attn18 *= attn18;
                value += attn18 * attn18 * this.extrapolate(xsb + 0, ysb + 1, zsb + 1, wsb + 0, dx17, dy17, dz17, dw17);
            }
            final double dx18 = dx0 - 0.0 - 0.618033988749894;
            final double dy18 = dy0 - 1.0 - 0.618033988749894;
            final double dz18 = dz0 - 0.0 - 0.618033988749894;
            final double dw18 = dw0 - 1.0 - 0.618033988749894;
            double attn19 = 2.0 - dx18 * dx18 - dy18 * dy18 - dz18 * dz18 - dw18 * dw18;
            if (attn19 > 0.0) {
                attn19 *= attn19;
                value += attn19 * attn19 * this.extrapolate(xsb + 0, ysb + 1, zsb + 0, wsb + 1, dx18, dy18, dz18, dw18);
            }
            final double dx19 = dx0 - 0.0 - 0.618033988749894;
            final double dy19 = dy0 - 0.0 - 0.618033988749894;
            final double dz19 = dz0 - 1.0 - 0.618033988749894;
            final double dw19 = dw0 - 1.0 - 0.618033988749894;
            double attn20 = 2.0 - dx19 * dx19 - dy19 * dy19 - dz19 * dz19 - dw19 * dw19;
            if (attn20 > 0.0) {
                attn20 *= attn20;
                value += attn20 * attn20 * this.extrapolate(xsb + 0, ysb + 0, zsb + 1, wsb + 1, dx19, dy19, dz19, dw19);
            }
        }
        double attn_ext0 = 2.0 - dx_ext0 * dx_ext0 - dy_ext2 * dy_ext2 - dz_ext2 * dz_ext2 - dw_ext2 * dw_ext2;
        if (attn_ext0 > 0.0) {
            attn_ext0 *= attn_ext0;
            value += attn_ext0 * attn_ext0 * this.extrapolate(xsv_ext0, ysv_ext2, zsv_ext2, wsv_ext2, dx_ext0, dy_ext2, dz_ext2, dw_ext2);
        }
        double attn_ext2 = 2.0 - dx_ext3 * dx_ext3 - dy_ext1 * dy_ext1 - dz_ext1 * dz_ext1 - dw_ext1 * dw_ext1;
        if (attn_ext2 > 0.0) {
            attn_ext2 *= attn_ext2;
            value += attn_ext2 * attn_ext2 * this.extrapolate(xsv_ext3, ysv_ext1, zsv_ext1, wsv_ext1, dx_ext3, dy_ext1, dz_ext1, dw_ext1);
        }
        double attn_ext3 = 2.0 - dx_ext2 * dx_ext2 - dy_ext3 * dy_ext3 - dz_ext3 * dz_ext3 - dw_ext3 * dw_ext3;
        if (attn_ext3 > 0.0) {
            attn_ext3 *= attn_ext3;
            value += attn_ext3 * attn_ext3 * this.extrapolate(xsv_ext2, ysv_ext3, zsv_ext3, wsv_ext3, dx_ext2, dy_ext3, dz_ext3, dw_ext3);
        }
        return value / 30.0;
    }
    
    private double extrapolate(final int xsb, final int ysb, final double dx, final double dy) {
        final int index = this.perm[this.perm[xsb & 0xFF] + ysb & 0xFF] & 0xE;
        return OpenSimplexNoiseGenerator.gradients2D[index] * dx + OpenSimplexNoiseGenerator.gradients2D[index + 1] * dy;
    }
    
    private double extrapolate(final int xsb, final int ysb, final int zsb, final double dx, final double dy, final double dz) {
        final int index = this.permGradIndex3D[this.perm[this.perm[xsb & 0xFF] + ysb & 0xFF] + zsb & 0xFF];
        return OpenSimplexNoiseGenerator.gradients3D[index] * dx + OpenSimplexNoiseGenerator.gradients3D[index + 1] * dy + OpenSimplexNoiseGenerator.gradients3D[index + 2] * dz;
    }
    
    private double extrapolate(final int xsb, final int ysb, final int zsb, final int wsb, final double dx, final double dy, final double dz, final double dw) {
        final int index = this.perm[this.perm[this.perm[this.perm[xsb & 0xFF] + ysb & 0xFF] + zsb & 0xFF] + wsb & 0xFF] & 0xFC;
        return OpenSimplexNoiseGenerator.gradients4D[index] * dx + OpenSimplexNoiseGenerator.gradients4D[index + 1] * dy + OpenSimplexNoiseGenerator.gradients4D[index + 2] * dz + OpenSimplexNoiseGenerator.gradients4D[index + 3] * dw;
    }
    
    private static int fastFloor(final double x) {
        final int xi = (int)x;
        return (x < xi) ? (xi - 1) : xi;
    }
    
    static {
        OpenSimplexNoiseGenerator.gradients2D = new byte[] { 5, 2, 2, 5, -5, 2, -2, 5, 5, -2, 2, -5, -5, -2, -2, -5 };
        OpenSimplexNoiseGenerator.gradients3D = new byte[] { -11, 4, 4, -4, 11, 4, -4, 4, 11, 11, 4, 4, 4, 11, 4, 4, 4, 11, -11, -4, 4, -4, -11, 4, -4, -4, 11, 11, -4, 4, 4, -11, 4, 4, -4, 11, -11, 4, -4, -4, 11, -4, -4, 4, -11, 11, 4, -4, 4, 11, -4, 4, 4, -11, -11, -4, -4, -4, -11, -4, -4, -4, -11, 11, -4, -4, 4, -11, -4, 4, -4, -11 };
        OpenSimplexNoiseGenerator.gradients4D = new byte[] { 3, 1, 1, 1, 1, 3, 1, 1, 1, 1, 3, 1, 1, 1, 1, 3, -3, 1, 1, 1, -1, 3, 1, 1, -1, 1, 3, 1, -1, 1, 1, 3, 3, -1, 1, 1, 1, -3, 1, 1, 1, -1, 3, 1, 1, -1, 1, 3, -3, -1, 1, 1, -1, -3, 1, 1, -1, -1, 3, 1, -1, -1, 1, 3, 3, 1, -1, 1, 1, 3, -1, 1, 1, 1, -3, 1, 1, 1, -1, 3, -3, 1, -1, 1, -1, 3, -1, 1, -1, 1, -3, 1, -1, 1, -1, 3, 3, -1, -1, 1, 1, -3, -1, 1, 1, -1, -3, 1, 1, -1, -1, 3, -3, -1, -1, 1, -1, -3, -1, 1, -1, -1, -3, 1, -1, -1, -1, 3, 3, 1, 1, -1, 1, 3, 1, -1, 1, 1, 3, -1, 1, 1, 1, -3, -3, 1, 1, -1, -1, 3, 1, -1, -1, 1, 3, -1, -1, 1, 1, -3, 3, -1, 1, -1, 1, -3, 1, -1, 1, -1, 3, -1, 1, -1, 1, -3, -3, -1, 1, -1, -1, -3, 1, -1, -1, -1, 3, -1, -1, -1, 1, -3, 3, 1, -1, -1, 1, 3, -1, -1, 1, 1, -3, -1, 1, 1, -1, -3, -3, 1, -1, -1, -1, 3, -1, -1, -1, 1, -3, -1, -1, 1, -1, -3, 3, -1, -1, -1, 1, -3, -1, -1, 1, -1, -3, -1, 1, -1, -1, -3, -3, -1, -1, -1, -1, -3, -1, -1, -1, -1, -3, -1, -1, -1, -1, -3 };
    }
}
