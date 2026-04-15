// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.netsync;

import net.minecraft.world.WorldProvider;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.common.network.NetworkRegistry$TargetPoint;
import net.ndrei.teslacorelib.TeslaCoreLib;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import kotlin.Metadata;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B#\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\fJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0016R(\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\r\u001a\u0004\u0018\u00010\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b@BX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0016\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\r\u001a\u0004\u0018\u00010\t@BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u001c8F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e¨\u0006$" }, d2 = { "Lnet/ndrei/teslacorelib/netsync/SimpleNBTMessage;", "Lnet/minecraftforge/fml/common/network/simpleimpl/IMessage;", "()V", "entity", "Lnet/minecraft/tileentity/TileEntity;", "compound", "Lnet/minecraft/nbt/NBTTagCompound;", "(Lnet/minecraft/tileentity/TileEntity;Lnet/minecraft/nbt/NBTTagCompound;)V", "pos", "Lnet/minecraft/util/math/BlockPos;", "dimension", "", "(Lnet/minecraft/util/math/BlockPos;Ljava/lang/Integer;Lnet/minecraft/nbt/NBTTagCompound;)V", "<set-?>", "getCompound", "()Lnet/minecraft/nbt/NBTTagCompound;", "setCompound", "(Lnet/minecraft/nbt/NBTTagCompound;)V", "getDimension", "()Ljava/lang/Integer;", "setDimension", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPos", "()Lnet/minecraft/util/math/BlockPos;", "setPos", "(Lnet/minecraft/util/math/BlockPos;)V", "targetPoint", "Lnet/minecraftforge/fml/common/network/NetworkRegistry$TargetPoint;", "getTargetPoint", "()Lnet/minecraftforge/fml/common/network/NetworkRegistry$TargetPoint;", "fromBytes", "", "buf", "Lio/netty/buffer/ByteBuf;", "toBytes", "tesla-core-lib" })
public final class SimpleNBTMessage implements IMessage
{
    @Nullable
    private NBTTagCompound compound;
    @Nullable
    private BlockPos pos;
    @Nullable
    private Integer dimension;
    
    @Nullable
    public final NBTTagCompound getCompound() {
        return this.compound;
    }
    
    private final void setCompound(final NBTTagCompound <set-?>) {
        this.compound = <set-?>;
    }
    
    @Nullable
    public final BlockPos getPos() {
        return this.pos;
    }
    
    private final void setPos(final BlockPos <set-?>) {
        this.pos = <set-?>;
    }
    
    @Nullable
    public final Integer getDimension() {
        return this.dimension;
    }
    
    private final void setDimension(final Integer <set-?>) {
        this.dimension = <set-?>;
    }
    
    public void fromBytes(@NotNull final ByteBuf buf) {
        Intrinsics.checkParameterIsNotNull((Object)buf, "buf");
        final NBTTagCompound pos = ByteBufUtils.readTag(buf);
        if (pos != null) {
            this.pos = new BlockPos(pos.func_74762_e("x"), pos.func_74762_e("y"), pos.func_74762_e("z"));
            this.dimension = pos.func_74762_e("dim");
        }
        else {
            TeslaCoreLib.INSTANCE.getLogger().warn("Network package received with missing BlockPos information.");
            this.pos = new BlockPos(0, 0, 0);
            this.dimension = 0;
        }
        NBTTagCompound tag;
        if ((tag = ByteBufUtils.readTag(buf)) == null) {
            tag = new NBTTagCompound();
        }
        this.compound = tag;
    }
    
    public void toBytes(@NotNull final ByteBuf buf) {
        Intrinsics.checkParameterIsNotNull((Object)buf, "buf");
        final NBTTagCompound pos = new NBTTagCompound();
        if (this.pos != null) {
            final NBTTagCompound nbtTagCompound = pos;
            final String s = "x";
            final BlockPos pos2 = this.pos;
            if (pos2 == null) {
                Intrinsics.throwNpe();
            }
            nbtTagCompound.func_74768_a(s, pos2.func_177958_n());
            final NBTTagCompound nbtTagCompound2 = pos;
            final String s2 = "y";
            final BlockPos pos3 = this.pos;
            if (pos3 == null) {
                Intrinsics.throwNpe();
            }
            nbtTagCompound2.func_74768_a(s2, pos3.func_177956_o());
            final NBTTagCompound nbtTagCompound3 = pos;
            final String s3 = "z";
            final BlockPos pos4 = this.pos;
            if (pos4 == null) {
                Intrinsics.throwNpe();
            }
            nbtTagCompound3.func_74768_a(s3, pos4.func_177952_p());
        }
        if (this.dimension != null) {
            final NBTTagCompound nbtTagCompound4 = pos;
            final String s4 = "dim";
            final Integer dimension = this.dimension;
            if (dimension == null) {
                Intrinsics.throwNpe();
            }
            nbtTagCompound4.func_74768_a(s4, (int)dimension);
        }
        ByteBufUtils.writeTag(buf, pos);
        if (this.compound != null) {
            ByteBufUtils.writeTag(buf, this.compound);
        }
    }
    
    @Nullable
    public final NetworkRegistry$TargetPoint getTargetPoint() {
        NetworkRegistry$TargetPoint networkRegistry$TargetPoint;
        if (this.dimension != null && this.pos != null) {
            final NetworkRegistry$TargetPoint networkRegistry$TargetPoint2;
            networkRegistry$TargetPoint = networkRegistry$TargetPoint2;
            final Integer dimension = this.dimension;
            if (dimension == null) {
                Intrinsics.throwNpe();
            }
            final int intValue = dimension;
            final BlockPos pos = this.pos;
            if (pos == null) {
                Intrinsics.throwNpe();
            }
            final double n = pos.func_177958_n();
            final BlockPos pos2 = this.pos;
            if (pos2 == null) {
                Intrinsics.throwNpe();
            }
            final double n2 = pos2.func_177956_o();
            final BlockPos pos3 = this.pos;
            if (pos3 == null) {
                Intrinsics.throwNpe();
            }
            networkRegistry$TargetPoint2 = new NetworkRegistry$TargetPoint(intValue, n, n2, (double)pos3.func_177952_p(), 64.0);
        }
        else {
            networkRegistry$TargetPoint = null;
        }
        return networkRegistry$TargetPoint;
    }
    
    public SimpleNBTMessage(@Nullable final BlockPos pos, @Nullable final Integer dimension, @Nullable final NBTTagCompound compound) {
        this.pos = pos;
        this.dimension = dimension;
        this.compound = compound;
    }
    
    public SimpleNBTMessage() {
        this(null, null, null);
    }
    
    public SimpleNBTMessage(@NotNull final TileEntity entity, @NotNull final NBTTagCompound compound) {
        Intrinsics.checkParameterIsNotNull((Object)entity, "entity");
        Intrinsics.checkParameterIsNotNull((Object)compound, "compound");
        final BlockPos func_174877_v = entity.func_174877_v();
        final WorldProvider field_73011_w = entity.func_145831_w().field_73011_w;
        Intrinsics.checkExpressionValueIsNotNull((Object)field_73011_w, "entity.world.provider");
        this(func_174877_v, field_73011_w.getDimension(), compound);
    }
}
