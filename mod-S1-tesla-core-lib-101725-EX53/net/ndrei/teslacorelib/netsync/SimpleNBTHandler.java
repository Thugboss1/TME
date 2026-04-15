// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.netsync;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.world.WorldServer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.client.Minecraft;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import org.jetbrains.annotations.Nullable;
import kotlin.Metadata;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/netsync/SimpleNBTHandler;", "Lnet/minecraftforge/fml/common/network/simpleimpl/IMessageHandler;", "Lnet/ndrei/teslacorelib/netsync/SimpleNBTMessage;", "()V", "onMessage", "message", "ctx", "Lnet/minecraftforge/fml/common/network/simpleimpl/MessageContext;", "tesla-core-lib" })
public final class SimpleNBTHandler implements IMessageHandler<SimpleNBTMessage, SimpleNBTMessage>
{
    @Nullable
    public SimpleNBTMessage onMessage(@Nullable final SimpleNBTMessage message, @NotNull final MessageContext ctx) {
        Intrinsics.checkParameterIsNotNull((Object)ctx, "ctx");
        final Side side = ctx.side;
        Intrinsics.checkExpressionValueIsNotNull((Object)side, "ctx.side");
        if (side.isClient()) {
            if (message != null && message.getPos() != null && Minecraft.func_71410_x().field_71441_e != null) {
                final WorldClient field_71441_e = Minecraft.func_71410_x().field_71441_e;
                final BlockPos pos = message.getPos();
                if (pos == null) {
                    Intrinsics.throwNpe();
                }
                final TileEntity entity = field_71441_e.func_175625_s(pos);
                if (entity != null && entity instanceof ISimpleNBTMessageHandler) {
                    return ((ISimpleNBTMessageHandler)entity).handleServerMessage(message);
                }
            }
        }
        else if (message != null && message.getDimension() != null && message.getPos() != null) {
            final Integer dimension = message.getDimension();
            if (dimension == null) {
                Intrinsics.throwNpe();
            }
            final WorldServer world = DimensionManager.getWorld((int)dimension);
            if (world != null) {
                world.func_152344_a((Runnable)new SimpleNBTHandler$onMessage.SimpleNBTHandler$onMessage$1(world, message, ctx));
            }
            return null;
        }
        return null;
    }
}
