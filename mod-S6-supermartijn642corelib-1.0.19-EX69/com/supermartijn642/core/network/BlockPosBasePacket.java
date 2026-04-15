// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.network;

import net.minecraft.network.PacketBuffer;
import net.minecraft.util.math.BlockPos;

public abstract class BlockPosBasePacket implements BasePacket
{
    public BlockPos pos;
    
    public BlockPosBasePacket() {
    }
    
    public BlockPosBasePacket(final BlockPos pos) {
        this.pos = pos;
    }
    
    @Override
    public void write(final PacketBuffer buffer) {
        buffer.func_179255_a(this.pos);
    }
    
    @Override
    public void read(final PacketBuffer buffer) {
        this.pos = buffer.func_179259_c();
    }
    
    @Override
    public void handle(final PacketContext context) {
        this.handle(this.pos, context);
    }
    
    protected abstract void handle(final BlockPos p0, final PacketContext p1);
}
