// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

public class UnitDisplayUtils
{
    public static String getDisplay(double value, final ElectricUnit unit, final int decimalPlaces, final boolean isShort) {
        String unitName = unit.name;
        String prefix = "";
        if (value < 0.0) {
            value = Math.abs(value);
            prefix = "-";
        }
        if (isShort) {
            unitName = unit.symbol;
        }
        else if (value > 1.0) {
            unitName = unit.getPlural();
        }
        if (value == 0.0) {
            return value + " " + unitName;
        }
        for (int i = 0; i < MeasurementUnit.values().length; ++i) {
            final MeasurementUnit lowerMeasure = MeasurementUnit.values()[i];
            if (lowerMeasure.below(value) && lowerMeasure.ordinal() == 0) {
                return prefix + roundDecimals(lowerMeasure.process(value), decimalPlaces) + " " + lowerMeasure.getName(isShort) + unitName;
            }
            if (lowerMeasure.ordinal() + 1 >= MeasurementUnit.values().length) {
                return prefix + roundDecimals(lowerMeasure.process(value), decimalPlaces) + " " + lowerMeasure.getName(isShort) + unitName;
            }
            final MeasurementUnit upperMeasure = MeasurementUnit.values()[i + 1];
            if ((lowerMeasure.above(value) && upperMeasure.below(value)) || lowerMeasure.value == value) {
                return prefix + roundDecimals(lowerMeasure.process(value), decimalPlaces) + " " + lowerMeasure.getName(isShort) + unitName;
            }
        }
        return prefix + roundDecimals(value, decimalPlaces) + " " + unitName;
    }
    
    public static String getDisplayShort(final double value, final ElectricUnit unit) {
        return getDisplay(value, unit, 2, true);
    }
    
    public static String getDisplayShort(final double value, final ElectricUnit unit, final int decimalPlaces) {
        return getDisplay(value, unit, decimalPlaces, true);
    }
    
    public static String getDisplaySimple(final double value, final ElectricUnit unit, final int decimalPlaces) {
        if (value > 1.0) {
            if (decimalPlaces < 1) {
                return (int)value + " " + unit.getPlural();
            }
            return roundDecimals(value, decimalPlaces) + " " + unit.getPlural();
        }
        else {
            if (decimalPlaces < 1) {
                return (int)value + " " + unit.name;
            }
            return roundDecimals(value, decimalPlaces) + " " + unit.name;
        }
    }
    
    public static String getDisplay(final double T, final TemperatureUnit unit, final int decimalPlaces, final boolean shift, final boolean isShort) {
        String unitName = unit.name;
        String prefix = "";
        double value = unit.convertFromK(T, shift);
        if (value < 0.0) {
            value = Math.abs(value);
            prefix = "-";
        }
        if (isShort) {
            unitName = unit.symbol;
        }
        if (value == 0.0) {
            return value + (isShort ? "" : " ") + unitName;
        }
        for (int i = 0; i < MeasurementUnit.values().length; ++i) {
            final MeasurementUnit lowerMeasure = MeasurementUnit.values()[i];
            if (lowerMeasure.below(value) && lowerMeasure.ordinal() == 0) {
                return prefix + roundDecimals(lowerMeasure.process(value), decimalPlaces) + (isShort ? "" : " ") + lowerMeasure.getName(isShort) + unitName;
            }
            if (lowerMeasure.ordinal() + 1 >= MeasurementUnit.values().length) {
                return prefix + roundDecimals(lowerMeasure.process(value), decimalPlaces) + (isShort ? "" : " ") + lowerMeasure.getName(isShort) + unitName;
            }
            final MeasurementUnit upperMeasure = MeasurementUnit.values()[i + 1];
            if ((lowerMeasure.above(value) && upperMeasure.below(value)) || lowerMeasure.value == value) {
                return prefix + roundDecimals(lowerMeasure.process(value), decimalPlaces) + (isShort ? "" : " ") + lowerMeasure.getName(isShort) + unitName;
            }
        }
        return prefix + roundDecimals(value, decimalPlaces) + (isShort ? "" : " ") + unitName;
    }
    
    public static String getDisplayShort(final double value, final TemperatureUnit unit) {
        return getDisplayShort(value, true, unit);
    }
    
    public static String getDisplayShort(final double value, final boolean shift, final TemperatureUnit unit) {
        return getDisplayShort(value, unit, shift, 2);
    }
    
    public static String getDisplayShort(final double value, final TemperatureUnit unit, final boolean shift, final int decimalPlaces) {
        return getDisplay(value, unit, decimalPlaces, shift, true);
    }
    
    public static double roundDecimals(final double d, final int decimalPlaces) {
        final int j = (int)(d * Math.pow(10.0, decimalPlaces));
        return j / Math.pow(10.0, decimalPlaces);
    }
    
    public static double roundDecimals(final double d) {
        return roundDecimals(d, 2);
    }
    
    public enum ElectricUnit
    {
        JOULES("Joule", "J"), 
        REDSTONE_FLUX("Redstone Flux", "RF"), 
        TESLA("Tesla", "T"), 
        ELECTRICAL_UNITS("Electrical Unit", "EU");
        
        public String name;
        public String symbol;
        
        private ElectricUnit(final String s, final String s1) {
            this.name = s;
            this.symbol = s1;
        }
        
        public String getPlural() {
            return (this == ElectricUnit.REDSTONE_FLUX) ? this.name : (this.name + "s");
        }
    }
    
    public enum TemperatureUnit
    {
        KELVIN("Kelvin", "K", 0.0, 1.0), 
        CELSIUS("Celsius", "°C", 273.15, 1.0), 
        RANKINE("Rankine", "R", 0.0, 1.8), 
        FAHRENHEIT("Fahrenheit", "°F", 459.67, 1.8), 
        AMBIENT("Ambient", "+STP", 300.0, 1.0);
        
        public String name;
        public String symbol;
        public double zeroOffset;
        public double intervalSize;
        
        private TemperatureUnit(final String s, final String s1, final double offset, final double size) {
            this.name = s;
            this.symbol = s1;
            this.zeroOffset = offset;
            this.intervalSize = size;
        }
        
        public double convertFromK(final double T, final boolean shift) {
            return T * this.intervalSize - (shift ? this.zeroOffset : 0.0);
        }
        
        public double convertToK(final double T, final boolean shift) {
            return (T + (shift ? this.zeroOffset : 0.0)) / this.intervalSize;
        }
    }
    
    public enum MeasurementUnit
    {
        FEMTO("Femto", "f", 1.0E-15), 
        PICO("Pico", "p", 1.0E-12), 
        NANO("Nano", "n", 1.0E-9), 
        MICRO("Micro", "u", 1.0E-6), 
        MILLI("Milli", "m", 0.001), 
        BASE("", "", 1.0), 
        KILO("Kilo", "k", 1000.0), 
        MEGA("Mega", "M", 1000000.0), 
        GIGA("Giga", "G", 1.0E9), 
        TERA("Tera", "T", 1.0E12), 
        PETA("Peta", "P", 1.0E15), 
        EXA("Exa", "E", 1.0E18), 
        ZETTA("Zetta", "Z", 1.0E21), 
        YOTTA("Yotta", "Y", 1.0E24);
        
        public String name;
        public String symbol;
        public double value;
        
        private MeasurementUnit(final String s, final String s1, final double v) {
            this.name = s;
            this.symbol = s1;
            this.value = v;
        }
        
        public String getName(final boolean getShort) {
            if (getShort) {
                return this.symbol;
            }
            return this.name;
        }
        
        public double process(final double d) {
            return d / this.value;
        }
        
        public boolean above(final double d) {
            return d > this.value;
        }
        
        public boolean below(final double d) {
            return d < this.value;
        }
    }
    
    public enum EnergyType
    {
        J, 
        RF, 
        EU, 
        T;
    }
    
    public enum TempType
    {
        K, 
        C, 
        R, 
        F, 
        STP;
    }
}
