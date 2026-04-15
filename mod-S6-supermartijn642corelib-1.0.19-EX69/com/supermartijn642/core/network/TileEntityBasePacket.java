// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.network;

import com.supermartijn642.core.CoreSide;
import net.minecraft.network.PacketBuffer;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.DimensionType;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityBasePacket<T extends TileEntity> extends BlockPosBasePacket
{
    public DimensionType dimension;
    
    public TileEntityBasePacket() {
    }
    
    public TileEntityBasePacket(final DimensionType dimension, final BlockPos pos) {
        super(pos);
        this.dimension = dimension;
    }
    
    public TileEntityBasePacket(final World world, final BlockPos pos) {
        this((world == null) ? null : world.field_73011_w.func_186058_p(), pos);
    }
    
    public TileEntityBasePacket(final BlockPos pos) {
        this((DimensionType)null, pos);
    }
    
    @Override
    public void write(final PacketBuffer buffer) {
        super.write(buffer);
        buffer.writeBoolean(this.dimension != null);
        if (this.dimension != null) {
            buffer.writeInt(this.dimension.func_186068_a());
        }
    }
    
    @Override
    public void read(final PacketBuffer buffer) {
        super.read(buffer);
        if (buffer.readBoolean()) {
            this.dimension = DimensionType.func_186069_a(buffer.readInt());
        }
    }
    
    @Override
    protected void handle(final BlockPos pos, final PacketContext context) {
        final T tile = this.getTileEntity(context);
        if (tile != null) {
            this.handle(tile, context);
        }
    }
    
    protected abstract void handle(final T p0, final PacketContext p1);
    
    private T getTileEntity(final PacketContext context) {
        final World world = (World)((this.dimension == null) ? context.getWorld() : ((context.getHandlingSide() == CoreSide.CLIENT) ? ((context.getWorld().field_73011_w.func_186058_p() == this.dimension) ? context.getWorld() : null) : context.getWorld().func_73046_m().func_71218_a(this.dimension.func_186068_a())));
        if (world == null) {
            return null;
        }
        final TileEntity tile = world.func_175625_s(this.pos);
        if (tile == null) {
            return null;
        }
        try {
            return (T)tile;
        }
        catch (final ClassCastException ex) {
            return null;
        }
    }
}
