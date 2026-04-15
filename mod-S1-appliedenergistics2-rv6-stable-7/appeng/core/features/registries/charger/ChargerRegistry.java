// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries.charger;

import javax.annotation.Nonnegative;
import com.google.common.base.Preconditions;
import javax.annotation.Nonnull;
import java.util.IdentityHashMap;
import net.minecraft.item.Item;
import java.util.Map;
import appeng.api.features.IChargerRegistry;

public class ChargerRegistry implements IChargerRegistry
{
    private static final double DEFAULT_CHARGE_RATE = 160.0;
    private static final double CAPPED_CHARGE_RATE = 16000.0;
    private final Map<Item, Double> chargeRates;
    
    public ChargerRegistry() {
        this.chargeRates = new IdentityHashMap<Item, Double>();
    }
    
    @Nonnegative
    @Override
    public double getChargeRate(@Nonnull final Item item) {
        Preconditions.checkNotNull((Object)item);
        return this.chargeRates.getOrDefault(item, 160.0);
    }
    
    @Override
    public void addChargeRate(@Nonnull final Item item, @Nonnegative final double value) {
        Preconditions.checkNotNull((Object)item);
        Preconditions.checkArgument(value > 0.0);
        final double cappedValue = Math.min(value, 16000.0);
        this.chargeRates.put(item, cappedValue);
    }
    
    @Override
    public void removeChargeRate(@Nonnull final Item item) {
        Preconditions.checkNotNull((Object)item);
        this.chargeRates.remove(item);
    }
}
