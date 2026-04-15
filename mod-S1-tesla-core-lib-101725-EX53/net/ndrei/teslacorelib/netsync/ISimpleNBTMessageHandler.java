// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.netsync;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import net.minecraft.entity.player.EntityPlayerMP;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0003H&J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u0003H&¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/netsync/ISimpleNBTMessageHandler;", "", "handleClientMessage", "Lnet/ndrei/teslacorelib/netsync/SimpleNBTMessage;", "player", "Lnet/minecraft/entity/player/EntityPlayerMP;", "message", "handleServerMessage", "tesla-core-lib" })
public interface ISimpleNBTMessageHandler
{
    @Nullable
    SimpleNBTMessage handleClientMessage(@Nullable final EntityPlayerMP p0, @NotNull final SimpleNBTMessage p1);
    
    @Nullable
    SimpleNBTMessage handleServerMessage(@NotNull final SimpleNBTMessage p0);
}
