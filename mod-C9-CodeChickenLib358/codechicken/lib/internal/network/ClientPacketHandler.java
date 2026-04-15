// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.internal.network;

import net.minecraft.block.state.IBlockState;
import codechicken.lib.vec.Vector3;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.configuration.ConfigSyncManager;
import net.minecraft.world.World;
import codechicken.lib.render.particle.CustomParticleHandler;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.client.Minecraft;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class ClientPacketHandler implements ICustomPacketHandler.IClientPacketHandler
{
    @Override
    public void handlePacket(final PacketCustom packet, final Minecraft mc, final INetHandlerPlayClient handler) {
        switch (packet.getType()) {
            case 1: {
                final BlockPos pos = packet.readPos();
                final Vector3 vec = packet.readVector();
                final int numParticles = packet.readInt();
                final IBlockState state = mc.field_71441_e.func_180495_p(pos);
                CustomParticleHandler.addLandingEffects((World)mc.field_71441_e, pos, state, vec, numParticles);
                break;
            }
            case 20: {
                ConfigSyncManager.readSyncPacket(packet);
                break;
            }
        }
    }
}
