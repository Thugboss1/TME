// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import forestry.core.climate.ClimateStateHelper;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.render.ParticleRender;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import forestry.api.climate.IClimateState;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClimateHandlerClient
{
    private static IClimateState currentState;
    
    public static void setCurrentState(final IClimateState currentState) {
        ClimateHandlerClient.currentState = currentState;
    }
    
    @SubscribeEvent
    public void onPlayerTick(final TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || event.side != Side.CLIENT) {
            return;
        }
        final EntityPlayer player = event.player;
        final World world = player.field_70170_p;
        final BlockPos pos = player.func_180425_c();
        if (ClimateHandlerClient.currentState.isPresent()) {
            final int x = world.field_73012_v.nextInt(11) - 5;
            final int y = world.field_73012_v.nextInt(5) - 1;
            final int z = world.field_73012_v.nextInt(11) - 5;
            ParticleRender.addClimateParticles(world, pos.func_177982_a(x, y, z), world.field_73012_v, ClimateHandlerClient.currentState.getTemperatureEnum(), ClimateHandlerClient.currentState.getHumidityEnum());
        }
    }
    
    static {
        ClimateHandlerClient.currentState = ClimateStateHelper.INSTANCE.absent();
    }
}
