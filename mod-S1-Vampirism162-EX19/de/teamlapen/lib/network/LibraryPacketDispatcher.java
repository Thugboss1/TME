// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.network;

import net.minecraftforge.fml.relauncher.Side;
import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;

public class LibraryPacketDispatcher extends AbstractPacketDispatcher
{
    public LibraryPacketDispatcher() {
        super("teamlapen-lib");
    }
    
    @Override
    public void registerPackets() {
        this.registerMessage(UpdateEntityPacket.Handler.class, UpdateEntityPacket.class, Side.CLIENT);
        this.registerMessage(RequestPlayerUpdatePacket.Handler.class, RequestPlayerUpdatePacket.class, Side.SERVER);
        this.registerMessage(SpawnCustomParticlePacket.Handler.class, SpawnCustomParticlePacket.class, Side.CLIENT);
    }
}
