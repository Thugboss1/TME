// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.network;

import net.minecraft.entity.Entity;
import codechicken.lib.vec.Vector3;
import codechicken.lib.packet.PacketCustom;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PacketDispatcher
{
    public static String NET_CHANNEL;
    
    public static void dispatchLandingEffects(final World world, final BlockPos pos, final EntityLivingBase entity, final int numParticles) {
        final PacketCustom packet = new PacketCustom(PacketDispatcher.NET_CHANNEL, 1);
        packet.writePos(pos);
        packet.writeVector(Vector3.fromEntity((Entity)entity));
        packet.writeInt(numParticles);
        packet.sendToChunk(world, pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
    }
    
    static {
        PacketDispatcher.NET_CHANNEL = "CCL_INTERNAL";
    }
}
