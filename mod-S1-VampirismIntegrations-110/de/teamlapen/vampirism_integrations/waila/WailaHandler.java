// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.waila;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaDataAccessor;
import de.teamlapen.vampirism.blocks.BlockGarlicBeacon;
import mcp.mobius.waila.api.IWailaDataProvider;
import de.teamlapen.vampirism.blocks.BlockWeaponTable;
import de.teamlapen.vampirism.tileentity.TileBloodContainer;
import de.teamlapen.vampirism.tileentity.TileAltarInspiration;
import net.minecraft.entity.player.EntityPlayer;
import mcp.mobius.waila.api.IWailaEntityProvider;
import net.minecraft.entity.EntityCreature;
import mcp.mobius.waila.api.IWailaRegistrar;

public class WailaHandler
{
    public static void onRegister(final IWailaRegistrar registrar) {
        registrar.addConfig("vampirism", getShowCreatureInfoConf(), true);
        registrar.addConfig("vampirism", getShowPlayerInfoConf(), true);
        registrar.registerBodyProvider((IWailaEntityProvider)new CreatureDataProvider(), (Class)EntityCreature.class);
        registrar.registerBodyProvider((IWailaEntityProvider)new PlayerDataProvider(), (Class)EntityPlayer.class);
        final IWailaDataProvider tankDataProvider = (IWailaDataProvider)new TankDataProvider();
        registrar.registerBodyProvider(tankDataProvider, (Class)TileAltarInspiration.class);
        registrar.registerBodyProvider(tankDataProvider, (Class)TileBloodContainer.class);
        final StackProviderIgnoreMeta stackProviderIgnoreMeta = new StackProviderIgnoreMeta();
        registrar.registerStackProvider((IWailaDataProvider)stackProviderIgnoreMeta, (Class)BlockWeaponTable.class);
        final GarlicBeaconProvider garlicBeaconProvider = new GarlicBeaconProvider();
        registrar.registerBodyProvider((IWailaDataProvider)garlicBeaconProvider, (Class)BlockGarlicBeacon.class);
        registrar.registerStackProvider((IWailaDataProvider)garlicBeaconProvider, (Class)BlockGarlicBeacon.class);
    }
    
    static String getShowCreatureInfoConf() {
        return "vampirism_integrations.showCreatureInfo";
    }
    
    static String getShowPlayerInfoConf() {
        return "vampirism_integrations.showPlayerInfo";
    }
    
    private static class StackProviderIgnoreMeta implements IWailaDataProvider
    {
        @Nonnull
        public ItemStack getWailaStack(final IWailaDataAccessor accessor, final IWailaConfigHandler config) {
            final ItemStack stack = accessor.getStack();
            stack.func_77964_b(0);
            return stack;
        }
    }
}
