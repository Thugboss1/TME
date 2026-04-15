// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.compat.waila;

import WayofTime.bloodmagic.tile.TileMimic;
import WayofTime.bloodmagic.compat.waila.provider.DataProviderMimic;
import WayofTime.bloodmagic.tile.TileAlchemyArray;
import WayofTime.bloodmagic.compat.waila.provider.DataProviderAlchemyArray;
import WayofTime.bloodmagic.tile.TileBloodTank;
import WayofTime.bloodmagic.compat.waila.provider.DataProviderBloodTank;
import WayofTime.bloodmagic.tile.TileImperfectRitualStone;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import WayofTime.bloodmagic.compat.waila.provider.DataProviderRitualController;
import WayofTime.bloodmagic.tile.TileTeleposer;
import WayofTime.bloodmagic.compat.waila.provider.DataProviderTeleposer;
import WayofTime.bloodmagic.tile.TileAltar;
import WayofTime.bloodmagic.compat.waila.provider.DataProviderBloodAltar;
import mcp.mobius.waila.api.IWailaRegistrar;
import mcp.mobius.waila.api.WailaPlugin;
import mcp.mobius.waila.api.IWailaPlugin;

@WailaPlugin
public class BloodMagicHwylaPlugin implements IWailaPlugin
{
    public void register(final IWailaRegistrar registrar) {
        registrar.registerBodyProvider(DataProviderBloodAltar.INSTANCE, (Class)TileAltar.class);
        registrar.registerNBTProvider(DataProviderBloodAltar.INSTANCE, (Class)TileAltar.class);
        registrar.addConfig("bloodmagic", "bloodmagic.bloodAltar", true);
        registrar.registerBodyProvider(DataProviderTeleposer.INSTANCE, (Class)TileTeleposer.class);
        registrar.registerNBTProvider(DataProviderTeleposer.INSTANCE, (Class)TileTeleposer.class);
        registrar.addConfig("bloodmagic", "bloodmagic.teleposer", true);
        registrar.registerBodyProvider(DataProviderRitualController.INSTANCE, (Class)TileMasterRitualStone.class);
        registrar.registerNBTProvider(DataProviderRitualController.INSTANCE, (Class)TileMasterRitualStone.class);
        registrar.registerBodyProvider(DataProviderRitualController.INSTANCE, (Class)TileImperfectRitualStone.class);
        registrar.registerNBTProvider(DataProviderRitualController.INSTANCE, (Class)TileImperfectRitualStone.class);
        registrar.addConfig("bloodmagic", "bloodmagic.ritualController", true);
        registrar.registerBodyProvider(DataProviderBloodTank.INSTANCE, (Class)TileBloodTank.class);
        registrar.registerNBTProvider(DataProviderBloodTank.INSTANCE, (Class)TileBloodTank.class);
        registrar.addConfig("bloodmagic", "bloodmagic.bloodTank", true);
        registrar.registerStackProvider(DataProviderAlchemyArray.INSTANCE, (Class)TileAlchemyArray.class);
        registrar.registerBodyProvider(DataProviderAlchemyArray.INSTANCE, (Class)TileAlchemyArray.class);
        registrar.registerNBTProvider(DataProviderAlchemyArray.INSTANCE, (Class)TileAlchemyArray.class);
        registrar.addConfig("bloodmagic", "bloodmagic.array", true);
        registrar.registerStackProvider(DataProviderMimic.INSTANCE, (Class)TileMimic.class);
        registrar.registerNBTProvider(DataProviderMimic.INSTANCE, (Class)TileMimic.class);
    }
}
