// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api;

import java.util.HashMap;
import java.util.Map;

public class EnergyUnit
{
    private static final Map<String, EnergyUnit> UNITS;
    public static final EnergyUnit RF;
    public static final EnergyUnit FE;
    public static final EnergyUnit TESLA;
    public static final EnergyUnit EU;
    public static final EnergyUnit EMC;
    public final double toRF;
    
    public static EnergyUnit getUnit(final String id, final double toRF) {
        if (EnergyUnit.UNITS.containsKey(id)) {
            return EnergyUnit.UNITS.get(id);
        }
        return new EnergyUnit(id, toRF);
    }
    
    public EnergyUnit(final String id, final double toRF) {
        EnergyUnit.UNITS.put(id, this);
        this.toRF = toRF;
    }
    
    public double getInRF(final double x) {
        return x * this.toRF;
    }
    
    public double getFromRF(final double rf) {
        return rf / this.toRF;
    }
    
    public double convertTo(final double x, final EnergyUnit targetUnit) {
        return targetUnit.getFromRF(this.getInRF(x));
    }
    
    public double convertFrom(final double x, final EnergyUnit sourceUnit) {
        return sourceUnit.convertTo(x, this);
    }
    
    static {
        UNITS = new HashMap<String, EnergyUnit>();
        RF = getUnit("rf", 1.0);
        FE = getUnit("fe", 1.0);
        TESLA = getUnit("tesla", 1.0);
        EU = getUnit("eu", 4.0);
        EMC = getUnit("emc", 125.0);
    }
}
