// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import net.minecraft.nbt.NBTBase;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagIntArray;
import net.minecraftforge.common.util.INBTSerializable;

public class Ping implements INBTSerializable<NBTTagIntArray>
{
    private IBlockAccess world;
    private IBuffer buffer;
    private BlockPos pos;
    private EnumFacing direction;
    private BlockPos home;
    private EnumFacing homeDirection;
    
    public Ping() {
        this.pos = null;
    }
    
    public boolean needsInit() {
        return this.world == null || this.home == null || this.homeDirection == null || this.buffer == null;
    }
    
    public void init(final IBlockAccess world, final BlockPos home, final EnumFacing homeDirection, final IBuffer buffer) {
        this.world = world;
        this.home = home;
        this.homeDirection = homeDirection;
        this.buffer = buffer;
    }
    
    public BlockPos getPos() {
        if (this.pos == null) {
            this.resetPosition();
        }
        return this.pos;
    }
    
    public EnumFacing getDirection() {
        if (this.direction == null) {
            this.resetPosition();
        }
        return this.direction;
    }
    
    public void resetPosition() {
        this.pos = this.getDefaultPos();
        this.direction = this.getDefaultSide();
    }
    
    protected EnumFacing getDefaultSide() {
        return this.homeDirection;
    }
    
    protected BlockPos getDefaultPos() {
        return this.home;
    }
    
    public void advanceSearch(final IPipe pipe) {
        if (pipe == null) {
            this.resetPosition();
            return;
        }
        final boolean mayHavePriorities = pipe.mayHavePriorities();
        GrocketPipeFilter.Priority found = null;
        BlockPos newPos = null;
        EnumFacing newDirection = null;
        for (final EnumFacing facing : FacingHelper.getRandomFaceOrder()) {
            if (facing == this.direction.func_176734_d()) {
                continue;
            }
            if (!pipe.canOutput(this.world, this.pos, facing, this.buffer)) {
                continue;
            }
            final BlockPos offset = this.pos.func_177972_a(facing);
            if (!TransferHelper.isInputtingPipe(this.world, offset, facing.func_176734_d())) {
                continue;
            }
            if (mayHavePriorities) {
                final GrocketPipeFilter.Priority priority = pipe.getPriority(this.world, this.pos, facing);
                if (found != null && priority.ordinal() >= found.ordinal()) {
                    continue;
                }
                found = priority;
            }
            if (!mayHavePriorities || found == GrocketPipeFilter.Priority.HIGH) {
                this.pos = offset;
                this.direction = facing;
                return;
            }
            newPos = offset;
            newDirection = facing;
        }
        if (found != null) {
            this.pos = newPos;
            this.direction = newDirection;
            return;
        }
        this.resetPosition();
    }
    
    public NBTTagIntArray serializeNBT() {
        if (this.pos == null || this.direction == null) {
            return new NBTTagIntArray(new int[] { 0, 0, 0, 0 });
        }
        return new NBTTagIntArray(new int[] { this.pos.func_177958_n(), this.pos.func_177956_o(), this.pos.func_177952_p(), this.direction.ordinal() });
    }
    
    public void deserializeNBT(final NBTTagIntArray nbt) {
        final int[] ints = nbt.func_150302_c();
        if (ints.length != 4) {
            return;
        }
        final int i = ints[3];
        if (i < 0 || i >= 6) {
            return;
        }
        this.direction = EnumFacing.values()[i];
        this.pos = new BlockPos(ints[0], ints[1], ints[2]);
    }
}
