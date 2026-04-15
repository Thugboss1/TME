// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import forestry.core.climate.ClimateStateHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.api.climate.IWorldClimateHolder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketClimatePlayer;
import forestry.api.climate.ClimateManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import forestry.api.climate.IClimateState;
import forestry.core.utils.TickHelper;

public class ClimateHandlerServer
{
    private static final TickHelper tickHelper;
    private static IClimateState previousState;
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side != Side.SERVER) {
            return;
        }
        final EntityPlayer player = event.player;
        final World world = player.field_70170_p;
        final BlockPos pos = player.func_180425_c();
        final IWorldClimateHolder worldClimateHolder = ClimateManager.climateRoot.getWorldClimate(world);
        final IClimateState climateState = worldClimateHolder.getState(pos);
        ClimateHandlerServer.tickHelper.onTick();
        if (ClimateHandlerServer.tickHelper.updateOnInterval(100) && !climateState.equals(ClimateHandlerServer.previousState)) {
            ClimateHandlerServer.previousState = climateState;
            NetworkUtil.sendToPlayer(new PacketClimatePlayer(climateState), player);
        }
    }
    
    static {
        tickHelper = new TickHelper();
        ClimateHandlerServer.previousState = ClimateStateHelper.INSTANCE.absent();
    }
}
