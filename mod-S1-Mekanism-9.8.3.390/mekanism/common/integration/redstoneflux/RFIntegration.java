// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.redstoneflux;

import mekanism.common.util.MekanismUtils;
import mekanism.common.config.MekanismConfig;

public class RFIntegration
{
    public static double fromRF(final int rf) {
        return rf * MekanismConfig.current().general.FROM_RF.val();
    }
    
    public static double fromRF(final double rf) {
        return rf * MekanismConfig.current().general.FROM_RF.val();
    }
    
    public static int toRF(final double joules) {
        return MekanismUtils.clampToInt(joules * MekanismConfig.current().general.TO_RF.val());
    }
    
    public static long toRFAsLong(final double joules) {
        return Math.round(joules * MekanismConfig.current().general.TO_RF.val());
    }
    
    public static double toRFAsDouble(final double joules) {
        return joules * MekanismConfig.current().general.TO_RF.val();
    }
}
