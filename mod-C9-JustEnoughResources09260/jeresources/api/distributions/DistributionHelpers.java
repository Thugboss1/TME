// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.api.distributions;

import java.util.Set;
import java.util.Collection;
import java.util.Collections;
import java.util.TreeSet;

public class DistributionHelpers
{
    public static final float PI = 3.1415927f;
    
    public static float[] getTriangularDistribution(final int midY, final int range, final float maxChance) {
        return getTriangularDistribution(midY - range, range, range, maxChance);
    }
    
    public static float[] getTriangularDistribution(final int minY, final int rand1, final int rand2, final float maxChance) {
        final float[] triangle = new float[rand1 + rand2 + 1];
        final float modChance = maxChance / Math.min(rand1, rand2);
        for (int i = 0; i < rand1; ++i) {
            for (int j = 0; j < rand2; ++j) {
                final float[] array = triangle;
                final int n = i + j;
                array[n] += modChance;
            }
        }
        final float[] result = new float[256];
        for (int k = 0; k < triangle.length; ++k) {
            final int mapToPos = k + minY;
            if (mapToPos >= 0) {
                if (mapToPos == result.length) {
                    break;
                }
                result[mapToPos] = triangle[k];
            }
        }
        return result;
    }
    
    public static float[] getSquareDistribution(final int minY, final int maxY, final float chance) {
        final float[] result = new float[256];
        for (int i = minY; i <= maxY; ++i) {
            result[i] = chance;
        }
        return result;
    }
    
    public static float[] getRoundedSquareDistribution(final int min0, final int minY, final int maxY, final int max0, final float chance) {
        final float[] result = new float[256];
        addDistribution(result, getRampDistribution(min0, minY, chance), min0);
        addDistribution(result, getSquareDistribution(minY, maxY, chance));
        addDistribution(result, getRampDistribution(max0, maxY, chance), maxY);
        return result;
    }
    
    public static float[] getUnderwaterDistribution(final float chance) {
        final float[] result = getTriangularDistribution(47, 8, chance / 7.0f);
        addDistribution(result, getRampDistribution(57, 62, chance), 57);
        result[62] = chance;
        addDistribution(result, getTriangularDistribution(55, 4, chance / 3.0f));
        return result;
    }
    
    public static float[] getRampDistribution(final int minY, final int maxY, final float minChance, final float maxChance) {
        if (minY == maxY) {
            return new float[0];
        }
        if (minY > maxY) {
            return reverse(getRampDistribution(maxY, minY, minChance, maxChance));
        }
        final int range = maxY - minY;
        final float chanceDiff = maxChance - minChance;
        final float[] result = new float[range + 1];
        for (int i = 0; i < range; ++i) {
            result[i] = minChance + chanceDiff * i / range;
        }
        return result;
    }
    
    public static float[] getRampDistribution(final int minY, final int maxY, final float maxChance) {
        return getRampDistribution(minY, maxY, 0.0f, maxChance);
    }
    
    public static float[] getOverworldSurfaceDistribution(final int oreDiameter) {
        final float[] result = new float[256];
        final float[] triangularDist = getOverworldSurface();
        final float chance = oreDiameter / 256.0f;
        for (int i = 0; i < result.length - oreDiameter && i != triangularDist.length; ++i) {
            if (triangularDist[i] != 0.0f) {
                for (int j = 0; j < oreDiameter; ++j) {
                    final float[] array = result;
                    final int n = i + j;
                    array[n] += triangularDist[i] * chance;
                }
            }
        }
        return result;
    }
    
    public static float[] getOverworldSurface() {
        return getTriangularDistribution(69, 5, 0.09090909f);
    }
    
    public static float[] addDistribution(final float[] base, final float[] add) {
        return addDistribution(base, add, 0);
    }
    
    public static DistributionBase addDistribution(final DistributionBase base, final DistributionBase add) {
        return new DistributionCustom(addDistribution(base.getDistribution(), add.getDistribution()));
    }
    
    public static float[] addDistribution(final float[] base, final float[] add, final int offset) {
        int addCount = 0;
        for (int i = offset; i < Math.min(base.length, add.length + offset); ++i) {
            final int n = i;
            base[n] += add[addCount++];
        }
        return base;
    }
    
    public static float[] reverse(final float[] array) {
        final float[] result = new float[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[array.length - 1 - i] = array[i];
        }
        return result;
    }
    
    @Deprecated
    public static int calculateMeanLevel(final float[] distribution, final int mid, final int oldMid, final float difference) {
        return calculateMeanLevel(distribution, mid);
    }
    
    public static int calculateMeanLevel(final float[] distribution, int mid) {
        float adjacent = 0.0f;
        float maxAdjacent = 0.0f;
        int consecutive = 0;
        mid = 0;
        for (int i = 0; i < 4 && i < distribution.length; ++i) {
            adjacent += distribution[i];
        }
        for (int i = 0; i < distribution.length - 4; ++i) {
            adjacent -= distribution[i] - distribution[i + 4];
            if (adjacent > maxAdjacent) {
                mid = i + 2;
                maxAdjacent = adjacent + 1.0E-5f;
                consecutive = 0;
            }
            else if (adjacent > maxAdjacent - 2.0E-5f) {
                ++consecutive;
            }
            else {
                mid += consecutive / 2;
                consecutive = 0;
            }
        }
        return mid;
    }
    
    public static float[] divideArray(final float[] array, final float num) {
        final float[] result = new float[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i] / num;
        }
        return result;
    }
    
    public static float[] multiplyArray(final float[] array, final float num) {
        final float[] result = new float[array.length];
        for (int i = 0; i < array.length; ++i) {
            result[i] = array[i] * num;
        }
        return result;
    }
    
    public static float[] maxJoinArray(final float[] array1, final float[] array2) {
        final float[] result = new float[array1.length];
        if (array1.length != array2.length) {
            return result;
        }
        for (int i = 0; i < array1.length; ++i) {
            result[i] = Math.max(array1[i], array2[i]);
        }
        return result;
    }
    
    public static float sum(final float[] distribution) {
        float result = 0.0f;
        for (final float val : distribution) {
            result += val;
        }
        return result;
    }
    
    public static float calculateChance(final int veinCount, final int veinSize, final int minY, final int maxY) {
        return veinCount * (float)veinSize / ((maxY - minY + 1) * 256);
    }
    
    public static float[] getDistributionFromPoints(OrePoint... points) {
        final Set<OrePoint> set = new TreeSet<OrePoint>();
        Collections.addAll(set, points);
        points = set.toArray(new OrePoint[set.size()]);
        final float[] array = new float[256];
        addDistribution(array, getRampDistribution(0, points[0].level, points[0].chance));
        for (int i = 1; i < points.length; ++i) {
            OrePoint min;
            OrePoint max;
            if (points[i - 1].chance <= points[i].chance) {
                min = points[i - 1];
                max = points[i];
            }
            else {
                max = points[i - 1];
                min = points[i];
            }
            final float[] ramp = getRampDistribution(min.level, max.level, min.chance, max.chance);
            addDistribution(array, ramp, points[i - 1].level);
            array[points[i - 1].level] = points[i - 1].chance;
            array[points[i].level] = points[i].chance;
        }
        return array;
    }
    
    public static class OrePoint implements Comparable<OrePoint>
    {
        private final int level;
        private final float chance;
        
        public OrePoint(final int level, final float chance) {
            this.level = level;
            this.chance = chance;
        }
        
        @Override
        public int compareTo(final OrePoint o) {
            return this.level - o.level;
        }
    }
}
