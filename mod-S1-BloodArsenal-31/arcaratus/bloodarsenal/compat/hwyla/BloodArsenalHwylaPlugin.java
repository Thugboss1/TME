// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.compat.hwyla;

import arcaratus.bloodarsenal.tile.TileBloodCapacitor;
import arcaratus.bloodarsenal.compat.hwyla.provider.DataProviderBloodCapacitor;
import arcaratus.bloodarsenal.tile.TileStasisPlate;
import arcaratus.bloodarsenal.compat.hwyla.provider.DataProviderStasisPlate;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import mcp.mobius.waila.api.IWailaPlugin;

@WailaPlugin
public class BloodArsenalHwylaPlugin implements IWailaPlugin
{
    public void register(final IWailaRegistrar registrar) {
        registrar.registerBodyProvider(DataProviderStasisPlate.INSTANCE, (Class)TileStasisPlate.class);
        registrar.registerNBTProvider(DataProviderStasisPlate.INSTANCE, (Class)TileStasisPlate.class);
        registrar.addConfig("bloodarsenal", "bloodarsenal.stasis_plate", true);
        registrar.registerBodyProvider(DataProviderBloodCapacitor.INSTANCE, (Class)TileBloodCapacitor.class);
        registrar.registerNBTProvider(DataProviderBloodCapacitor.INSTANCE, (Class)TileBloodCapacitor.class);
        registrar.addConfig("bloodarsenal", "bloodarsenal.blood_capacitor", true);
    }
}
