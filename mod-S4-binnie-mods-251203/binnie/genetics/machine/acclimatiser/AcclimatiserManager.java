// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

import binnie.genetics.api.acclimatiser.IToleranceType;
import forestry.api.genetics.IChromosomeType;
import binnie.genetics.api.acclimatiser.IAcclimatiserManager;

public class AcclimatiserManager implements IAcclimatiserManager
{
    @Override
    public void addTolerance(final IChromosomeType chromosome, final IToleranceType type) {
        Acclimatiser.addTolerance(chromosome, type);
    }
    
    @Override
    public IToleranceType getTemperatureToleranceType() {
        return ToleranceType.Temperature;
    }
    
    @Override
    public IToleranceType getHumidityToleranceType() {
        return ToleranceType.Humidity;
    }
}
