// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.network;

import net.minecraftforge.fml.relauncher.Side;
import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;

public class ModPacketDispatcher extends AbstractPacketDispatcher
{
    public ModPacketDispatcher() {
        super("vampirism");
    }
    
    @Override
    public void registerPackets() {
        this.registerMessage(InputEventPacket.Handler.class, InputEventPacket.class, Side.SERVER);
        this.registerMessage(SyncConfigPacket.Handler.class, SyncConfigPacket.class, Side.CLIENT);
    }
}
