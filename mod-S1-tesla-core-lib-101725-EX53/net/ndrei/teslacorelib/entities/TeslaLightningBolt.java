// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.entities;

import org.jetbrains.annotations.NotNull;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.EventBus;
import net.minecraftforge.fml.common.eventhandler.Event;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.common.MinecraftForge;
import kotlin.Metadata;
import net.minecraft.entity.effect.EntityLightningBolt;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lnet/ndrei/teslacorelib/entities/TeslaLightningBolt;", "Lnet/minecraft/entity/effect/EntityLightningBolt;", "world", "Lnet/minecraft/world/World;", "pos", "Lnet/minecraft/util/math/BlockPos;", "(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)V", "state", "", "onEntityUpdate", "", "tesla-core-lib" })
public final class TeslaLightningBolt extends EntityLightningBolt
{
    private int state;
    
    public void func_70030_z() {
        super.func_70030_z();
        if (this.state == 1 && !this.field_70170_p.field_72995_K) {
            final EventBus event_BUS = MinecraftForge.EVENT_BUS;
            final World field_70170_p = this.field_70170_p;
            Intrinsics.checkExpressionValueIsNotNull((Object)field_70170_p, "this.world");
            final BlockPos func_180425_c = this.func_180425_c();
            Intrinsics.checkExpressionValueIsNotNull((Object)func_180425_c, "this.position");
            event_BUS.post((Event)new TeslaLightningStruckEvent(field_70170_p, this, func_180425_c));
        }
        this.state++;
    }
    
    public TeslaLightningBolt(@NotNull final World world, @NotNull final BlockPos pos) {
        Intrinsics.checkParameterIsNotNull((Object)world, "world");
        Intrinsics.checkParameterIsNotNull((Object)pos, "pos");
        super(world, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), false);
    }
}
