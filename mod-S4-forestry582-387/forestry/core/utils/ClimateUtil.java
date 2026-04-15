// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.utils;

import java.util.Collection;
import forestry.core.errors.EnumErrorCode;
import forestry.api.genetics.AlleleManager;
import forestry.api.core.IErrorState;
import java.util.Set;
import java.util.Locale;
import java.util.ArrayList;
import forestry.api.genetics.EnumTolerance;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.IClimateHelper;

public class ClimateUtil implements IClimateHelper
{
    @Override
    public boolean isWithinLimits(final EnumTemperature temperature, final EnumHumidity humidity, final EnumTemperature baseTemp, final EnumTolerance tolTemp, final EnumHumidity baseHumid, final EnumTolerance tolHumid) {
        return this.getToleratedTemperature(baseTemp, tolTemp).contains(temperature) && this.getToleratedHumidity(baseHumid, tolHumid).contains(humidity);
    }
    
    @Override
    public boolean isWithinLimits(final EnumTemperature temperature, final EnumTemperature baseTemp, final EnumTolerance tolTemp) {
        return this.getToleratedTemperature(baseTemp, tolTemp).contains(temperature);
    }
    
    @Override
    public boolean isWithinLimits(final EnumHumidity humidity, final EnumHumidity baseHumid, final EnumTolerance tolHumid) {
        return this.getToleratedHumidity(baseHumid, tolHumid).contains(humidity);
    }
    
    @Override
    public ArrayList<EnumHumidity> getToleratedHumidity(final EnumHumidity prefered, final EnumTolerance tolerance) {
        final ArrayList<EnumHumidity> tolerated = new ArrayList<EnumHumidity>();
        tolerated.add(prefered);
        switch (tolerance) {
            case BOTH_5:
            case BOTH_4:
            case BOTH_3:
            case BOTH_2: {
                if (prefered.ordinal() + 2 < EnumHumidity.VALUES.length) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() + 2]);
                }
                if (prefered.ordinal() - 2 >= 0) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() - 2]);
                }
            }
            case BOTH_1: {
                if (prefered.ordinal() + 1 < EnumHumidity.VALUES.length) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() + 1]);
                }
                if (prefered.ordinal() - 1 >= 0) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() - 1]);
                }
                return tolerated;
            }
            case UP_5:
            case UP_4:
            case UP_3:
            case UP_2: {
                if (prefered.ordinal() + 2 < EnumHumidity.VALUES.length) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() + 2]);
                }
            }
            case UP_1: {
                if (prefered.ordinal() + 1 < EnumHumidity.VALUES.length) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() + 1]);
                }
                return tolerated;
            }
            case DOWN_5:
            case DOWN_4:
            case DOWN_3:
            case DOWN_2: {
                if (prefered.ordinal() - 2 >= 0) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() - 2]);
                }
            }
            case DOWN_1: {
                if (prefered.ordinal() - 1 >= 0) {
                    tolerated.add(EnumHumidity.VALUES[prefered.ordinal() - 1]);
                }
                return tolerated;
            }
            default: {
                return tolerated;
            }
        }
    }
    
    @Override
    public ArrayList<EnumTemperature> getToleratedTemperature(final EnumTemperature prefered, final EnumTolerance tolerance) {
        final ArrayList<EnumTemperature> tolerated = new ArrayList<EnumTemperature>();
        tolerated.add(prefered);
        switch (tolerance) {
            case BOTH_5: {
                if (prefered.ordinal() + 5 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 5]);
                }
                if (prefered.ordinal() - 5 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 5]);
                }
            }
            case BOTH_4: {
                if (prefered.ordinal() + 4 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 4]);
                }
                if (prefered.ordinal() - 4 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 4]);
                }
            }
            case BOTH_3: {
                if (prefered.ordinal() + 3 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 3]);
                }
                if (prefered.ordinal() - 3 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 3]);
                }
            }
            case BOTH_2: {
                if (prefered.ordinal() + 2 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 2]);
                }
                if (prefered.ordinal() - 2 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 2]);
                }
            }
            case BOTH_1: {
                if (prefered.ordinal() + 1 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 1]);
                }
                if (prefered.ordinal() - 1 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 1]);
                }
                return tolerated;
            }
            case UP_5: {
                if (prefered.ordinal() + 5 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 5]);
                }
            }
            case UP_4: {
                if (prefered.ordinal() + 4 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 4]);
                }
            }
            case UP_3: {
                if (prefered.ordinal() + 3 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 3]);
                }
            }
            case UP_2: {
                if (prefered.ordinal() + 2 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 2]);
                }
            }
            case UP_1: {
                if (prefered.ordinal() + 1 < EnumTemperature.VALUES.length) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() + 1]);
                }
                return tolerated;
            }
            case DOWN_5: {
                if (prefered.ordinal() - 5 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 5]);
                }
            }
            case DOWN_4: {
                if (prefered.ordinal() - 4 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 4]);
                }
            }
            case DOWN_3: {
                if (prefered.ordinal() - 3 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 3]);
                }
            }
            case DOWN_2: {
                if (prefered.ordinal() - 2 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 2]);
                }
            }
            case DOWN_1: {
                if (prefered.ordinal() - 1 >= 0) {
                    tolerated.add(EnumTemperature.VALUES[prefered.ordinal() - 1]);
                }
                return tolerated;
            }
            default: {
                return tolerated;
            }
        }
    }
    
    @Override
    public String toDisplay(final EnumTemperature temperature) {
        return Translator.translateToLocal("for.gui." + temperature.toString().toLowerCase(Locale.ENGLISH));
    }
    
    @Override
    public String toDisplay(final EnumHumidity humidity) {
        return Translator.translateToLocal("for.gui." + humidity.toString().toLowerCase(Locale.ENGLISH));
    }
    
    public static void addClimateErrorStates(final EnumTemperature temperature, final EnumHumidity humidity, final EnumTemperature baseTemp, final EnumTolerance tolTemp, final EnumHumidity baseHumid, final EnumTolerance tolHumid, final Set<IErrorState> errorStates) {
        if (!AlleleManager.climateHelper.isWithinLimits(temperature, baseTemp, tolTemp)) {
            if (baseTemp.ordinal() > temperature.ordinal()) {
                errorStates.add(EnumErrorCode.TOO_COLD);
            }
            else {
                errorStates.add(EnumErrorCode.TOO_HOT);
            }
        }
        if (!AlleleManager.climateHelper.isWithinLimits(humidity, baseHumid, tolHumid)) {
            if (baseHumid.ordinal() > humidity.ordinal()) {
                errorStates.add(EnumErrorCode.TOO_ARID);
            }
            else {
                errorStates.add(EnumErrorCode.TOO_HUMID);
            }
        }
    }
    
    public static int getColor(final EnumTemperature temperature) {
        switch (temperature) {
            case ICY: {
                return 15132410;
            }
            case COLD: {
                return 3238282;
            }
            case NORMAL: {
                return 15788492;
            }
            case WARM: {
                return 13474589;
            }
            case HOT: {
                return 14635310;
            }
            case HELLISH: {
                return 10240830;
            }
            case NONE: {
                return 73547;
            }
            default: {
                return 16777215;
            }
        }
    }
}
