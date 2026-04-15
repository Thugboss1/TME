// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration;

import net.minecraft.server.MinecraftServer;
import net.minecraftforge.fml.common.eventhandler.Event;
import ic2.api.energy.event.EnergyTileLoadEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.FMLCommonHandler;
import ic2.api.energy.tile.IEnergyTile;
import net.minecraft.world.World;

public class IntegrationIC2EventHandlerHelper
{
    public static void fireLoadEvent(final World world, final IEnergyTile tileEnergyInputHatch) {
        final MinecraftServer ms = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (ms != null) {
            ms.func_152344_a(() -> {
                if (!world.field_72995_K) {
                    MinecraftForge.EVENT_BUS.post((Event)new EnergyTileLoadEvent(tileEnergyInputHatch));
                }
            });
        }
    }
}
