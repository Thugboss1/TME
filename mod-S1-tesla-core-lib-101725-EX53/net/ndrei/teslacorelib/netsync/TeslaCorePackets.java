// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.netsync;

import net.minecraftforge.fml.relauncher.Side;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f" }, d2 = { "Lnet/ndrei/teslacorelib/netsync/TeslaCorePackets;", "Lnet/ndrei/teslacorelib/netsync/ITeslaCorePackets;", "channelName", "", "(Ljava/lang/String;)V", "wrapper", "Lnet/minecraftforge/fml/common/network/simpleimpl/SimpleNetworkWrapper;", "send", "", "message", "Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;", "sendToServer", "tesla-core-lib" })
public final class TeslaCorePackets implements ITeslaCorePackets
{
    private final SimpleNetworkWrapper wrapper;
    
    @Override
    public void send(@NotNull final IMessage message) {
        Intrinsics.checkParameterIsNotNull((Object)message, "message");
        if (message instanceof SimpleNBTMessage) {
            this.wrapper.sendToAllAround(message, ((SimpleNBTMessage)message).getTargetPoint());
        }
        else {
            this.wrapper.sendToAll(message);
        }
    }
    
    @Override
    public void sendToServer(@NotNull final IMessage message) {
        Intrinsics.checkParameterIsNotNull((Object)message, "message");
        this.wrapper.sendToServer(message);
    }
    
    public TeslaCorePackets(@NotNull final String channelName) {
        Intrinsics.checkParameterIsNotNull((Object)channelName, "channelName");
        (this.wrapper = new SimpleNetworkWrapper(channelName)).registerMessage((Class)SimpleNBTHandler.class, (Class)SimpleNBTMessage.class, 1, Side.CLIENT);
        this.wrapper.registerMessage((Class)SimpleNBTHandler.class, (Class)SimpleNBTMessage.class, 1, Side.SERVER);
    }
}
