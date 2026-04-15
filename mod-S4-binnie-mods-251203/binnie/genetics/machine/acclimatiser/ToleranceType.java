// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.machine.acclimatiser;

import net.minecraft.item.ItemStack;
import binnie.genetics.api.acclimatiser.IToleranceType;

public enum ToleranceType implements IToleranceType
{
    Temperature, 
    Humidity;
    
    @Override
    public float getEffect(final ItemStack stack) {
        switch (this) {
            case Temperature: {
                return Acclimatiser.getTemperatureEffect(stack);
            }
            case Humidity: {
                return Acclimatiser.getHumidityEffect(stack);
            }
            default: {
                return 0.0f;
            }
        }
    }
}
