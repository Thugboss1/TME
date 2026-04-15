// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

public class FastNoise
{
    public static int noise(final double x, final double y, final int nbOctave) {
        long result = 0L;
        final int frequence256 = 256;
        long sx = (long)(x * frequence256);
        long sy = (long)(y * frequence256);
        for (int octave = nbOctave; octave != 0; --octave, sx <<= 1, sy <<= 1) {
            final long bX = sx & 0xFFL;
            final long bY = sy & 0xFFL;
            final long sxp = sx >> 8;
            final long syp = sy >> 8;
            final long Y1376312589_00 = syp * 1376312589L;
            final long Y1376312589_2 = Y1376312589_00 + 1376312589L;
            final long XY1376312589_00 = sxp + Y1376312589_00;
            final long XY1376312589_2 = XY1376312589_00 + 1L;
            final long XY1376312589_3 = sxp + Y1376312589_2;
            final long XY1376312589_4 = XY1376312589_3 + 1L;
            final long XYBASE_00 = XY1376312589_00 << 13 ^ XY1376312589_00;
            final long XYBASE_2 = XY1376312589_2 << 13 ^ XY1376312589_2;
            final long XYBASE_3 = XY1376312589_3 << 13 ^ XY1376312589_3;
            final long XYBASE_4 = XY1376312589_4 << 13 ^ XY1376312589_4;
            long alt1 = XYBASE_00 * (XYBASE_00 * XYBASE_00 * 15731L + 789221L) + 1376312589L;
            long alt2 = XYBASE_2 * (XYBASE_2 * XYBASE_2 * 15731L + 789221L) + 1376312589L;
            long alt3 = XYBASE_3 * (XYBASE_3 * XYBASE_3 * 15731L + 789221L) + 1376312589L;
            long alt4 = XYBASE_4 * (XYBASE_4 * XYBASE_4 * 15731L + 789221L) + 1376312589L;
            final long grad1X = (alt1 & 0xFFL) - 128L;
            final long grad1Y = (alt1 >> 8 & 0xFFL) - 128L;
            final long grad2X = (alt2 & 0xFFL) - 128L;
            final long grad2Y = (alt2 >> 8 & 0xFFL) - 128L;
            final long grad3X = (alt3 & 0xFFL) - 128L;
            final long grad3Y = (alt3 >> 8 & 0xFFL) - 128L;
            final long grad4X = (alt4 & 0xFFL) - 128L;
            final long grad4Y = (alt4 >> 8 & 0xFFL) - 128L;
            final long sX1 = bX >> 1;
            final long sY1 = bY >> 1;
            final long sX2 = 128L - sX1;
            final long sY2 = sY1;
            final long sX3 = sX1;
            final long sY3 = 128L - sY1;
            final long sX4 = 128L - sX1;
            final long sY4 = 128L - sY1;
            alt1 = grad1X * sX1 + grad1Y * sY1 + 16384L + ((alt1 & 0xFF0000L) >> 9);
            alt2 = grad2X * sX2 + grad2Y * sY2 + 16384L + ((alt2 & 0xFF0000L) >> 9);
            alt3 = grad3X * sX3 + grad3Y * sY3 + 16384L + ((alt3 & 0xFF0000L) >> 9);
            alt4 = grad4X * sX4 + grad4Y * sY4 + 16384L + ((alt4 & 0xFF0000L) >> 9);
            final long bX2 = bX * bX >> 8;
            final long bX3 = bX2 * bX >> 8;
            final long _3bX2 = 3L * bX2;
            final long _2bX3 = 2L * bX3;
            final long alt5 = alt1 - ((_3bX2 - _2bX3) * (alt1 - alt2) >> 8);
            final long alt6 = alt3 - ((_3bX2 - _2bX3) * (alt3 - alt4) >> 8);
            final long bY2 = bY * bY >> 8;
            final long bY3 = bY2 * bY >> 8;
            final long _3bY2 = 3L * bY2;
            final long _2bY3 = 2L * bY3;
            long val = alt5 - ((_3bY2 - _2bY3) * (alt5 - alt6) >> 8);
            val *= 256L;
            result += val << octave;
        }
        return (int)(result >>> 16 + nbOctave + 1);
    }
    
    public static int noiseInt(final double x, final double y, final int nbOctave) {
        int result = 0;
        final int frequence256 = 256;
        for (int sx = (int)(x * frequence256), sy = (int)(y * frequence256), octave = nbOctave; octave != 0; --octave, sx <<= 1, sy <<= 1) {
            final int bX = sx & 0xFF;
            final int bY = sy & 0xFF;
            final int sxp = sx >> 8;
            final int syp = sy >> 8;
            final int Y1376312589_00 = syp * 1376312589;
            final int Y1376312589_2 = Y1376312589_00 + 1376312589;
            final int XY1376312589_00 = sxp + Y1376312589_00;
            final int XY1376312589_2 = XY1376312589_00 + 1;
            final int XY1376312589_3 = sxp + Y1376312589_2;
            final int XY1376312589_4 = XY1376312589_3 + 1;
            final int XYBASE_00 = XY1376312589_00 << 13 ^ XY1376312589_00;
            final int XYBASE_2 = XY1376312589_2 << 13 ^ XY1376312589_2;
            final int XYBASE_3 = XY1376312589_3 << 13 ^ XY1376312589_3;
            final int XYBASE_4 = XY1376312589_4 << 13 ^ XY1376312589_4;
            int alt1 = XYBASE_00 * (XYBASE_00 * XYBASE_00 * 15731 + 789221) + 1376312589;
            int alt2 = XYBASE_2 * (XYBASE_2 * XYBASE_2 * 15731 + 789221) + 1376312589;
            int alt3 = XYBASE_3 * (XYBASE_3 * XYBASE_3 * 15731 + 789221) + 1376312589;
            int alt4 = XYBASE_4 * (XYBASE_4 * XYBASE_4 * 15731 + 789221) + 1376312589;
            final int grad1X = (alt1 & 0xFF) - 128;
            final int grad1Y = (alt1 >> 8 & 0xFF) - 128;
            final int grad2X = (alt2 & 0xFF) - 128;
            final int grad2Y = (alt2 >> 8 & 0xFF) - 128;
            final int grad3X = (alt3 & 0xFF) - 128;
            final int grad3Y = (alt3 >> 8 & 0xFF) - 128;
            final int grad4X = (alt4 & 0xFF) - 128;
            final int grad4Y = (alt4 >> 8 & 0xFF) - 128;
            final int sX1 = bX >> 1;
            final int sY1 = bY >> 1;
            final int sX2 = 128 - sX1;
            final int sY2 = sY1;
            final int sX3 = sX1;
            final int sY3 = 128 - sY1;
            final int sX4 = 128 - sX1;
            final int sY4 = 128 - sY1;
            alt1 = grad1X * sX1 + grad1Y * sY1 + 16384 + ((alt1 & 0xFF0000) >> 9);
            alt2 = grad2X * sX2 + grad2Y * sY2 + 16384 + ((alt2 & 0xFF0000) >> 9);
            alt3 = grad3X * sX3 + grad3Y * sY3 + 16384 + ((alt3 & 0xFF0000) >> 9);
            alt4 = grad4X * sX4 + grad4Y * sY4 + 16384 + ((alt4 & 0xFF0000) >> 9);
            final int bX2 = bX * bX >> 8;
            final int bX3 = bX2 * bX >> 8;
            final int _3bX2 = 3 * bX2;
            final int _2bX3 = 2 * bX3;
            final int alt5 = alt1 - ((_3bX2 - _2bX3) * (alt1 - alt2) >> 8);
            final int alt6 = alt3 - ((_3bX2 - _2bX3) * (alt3 - alt4) >> 8);
            final int bY2 = bY * bY >> 8;
            final int bY3 = bY2 * bY >> 8;
            final int _3bY2 = 3 * bY2;
            final int _2bY3 = 2 * bY3;
            int val = alt5 - ((_3bY2 - _2bY3) * (alt5 - alt6) >> 8);
            val *= 256;
            result += val << octave;
        }
        return result >>> 16 + nbOctave + 1;
    }
}
