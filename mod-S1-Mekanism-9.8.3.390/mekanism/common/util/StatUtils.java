// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.Random;

public class StatUtils
{
    public static Random rand;
    
    public static int inversePoisson(final double mean) {
        final double r = StatUtils.rand.nextDouble() * Math.exp(mean);
        int m = 0;
        for (double p = 1.0, stirlingValue = mean * 2.718281828459045, stirlingCoeff = 1.0 / Math.sqrt(6.283185307179586); p < r && m < 3.0 * Math.ceil(mean); ++m, p += stirlingCoeff / Math.sqrt(m) * Math.pow(stirlingValue / m, m)) {}
        return m;
    }
    
    static {
        StatUtils.rand = new Random();
    }
}
