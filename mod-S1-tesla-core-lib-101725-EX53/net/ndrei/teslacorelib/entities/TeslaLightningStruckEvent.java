// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.entities;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.World;
import kotlin.Metadata;
import net.minecraftforge.fml.common.eventhandler.Event;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/entities/TeslaLightningStruckEvent;", "Lnet/minecraftforge/fml/common/eventhandler/Event;", "world", "Lnet/minecraft/world/World;", "entity", "Lnet/ndrei/teslacorelib/entities/TeslaLightningBolt;", "pos", "Lnet/minecraft/util/math/BlockPos;", "(Lnet/minecraft/world/World;Lnet/ndrei/teslacorelib/entities/TeslaLightningBolt;Lnet/minecraft/util/math/BlockPos;)V", "getEntity", "()Lnet/ndrei/teslacorelib/entities/TeslaLightningBolt;", "getPos", "()Lnet/minecraft/util/math/BlockPos;", "getWorld", "()Lnet/minecraft/world/World;", "tesla-core-lib" })
public final class TeslaLightningStruckEvent extends Event
{
    @NotNull
    private final World world;
    @NotNull
    private final TeslaLightningBolt entity;
    @NotNull
    private final BlockPos pos;
    
    @NotNull
    public final World getWorld() {
        return this.world;
    }
    
    @NotNull
    public final TeslaLightningBolt getEntity() {
        return this.entity;
    }
    
    @NotNull
    public final BlockPos getPos() {
        return this.pos;
    }
    
    public TeslaLightningStruckEvent(@NotNull final World world, @NotNull final TeslaLightningBolt entity, @NotNull final BlockPos pos) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        this.world = world;
        this.entity = entity;
        this.pos = pos;
    }
}
