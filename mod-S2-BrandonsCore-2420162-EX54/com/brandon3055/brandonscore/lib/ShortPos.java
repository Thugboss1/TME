// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.math.BlockPos;

public class ShortPos
{
    private BlockPos relativeTo;
    
    public ShortPos(final BlockPos relativeTo) {
        this.relativeTo = relativeTo;
    }
    
    public void setRelativeTo(final BlockPos relativeTo) {
        this.relativeTo = relativeTo;
    }
    
    public BlockPos getRelativeTo() {
        return this.relativeTo;
    }
    
    public int getIntPos(final BlockPos pos) {
        return getIntPos(pos, this.relativeTo);
    }
    
    public int getIntPos(final Vec3D pos) {
        return getIntPos(pos, this.relativeTo);
    }
    
    public BlockPos getActualPos(final int intPos) {
        return getBlockPos(intPos, this.relativeTo);
    }
    
    public static int getIntPos(BlockPos position, final BlockPos relativeTo) {
        if (position.func_177956_o() > 255) {
            position = new BlockPos(position.func_177958_n(), 255, position.func_177956_o());
        }
        else if (position.func_177956_o() < 0) {
            position = new BlockPos(position.func_177958_n(), 0, position.func_177956_o());
        }
        final int xp = position.func_177958_n() - relativeTo.func_177958_n() + 2048;
        final int yp = position.func_177956_o();
        final int zp = position.func_177952_p() - relativeTo.func_177952_p() + 2048;
        return yp << 24 | xp << 12 | zp;
    }
    
    public static int getIntPos(final Vec3D position, final BlockPos relativeTo) {
        if (position.y > 255.0) {
            position.y = 255.0;
        }
        else if (position.y < 0.0) {
            position.y = 0.0;
        }
        final int xp = position.floorX() - relativeTo.func_177958_n() + 2048;
        final int yp = position.floorY();
        final int zp = position.floorZ() - relativeTo.func_177952_p() + 2048;
        return yp << 24 | xp << 12 | zp;
    }
    
    public static BlockPos getBlockPos(final int intPos, final BlockPos relativeTo) {
        final int yp = intPos >> 24 & 0xFF;
        final int xp = (intPos >> 12 & 0xFFF) - 2048;
        final int zp = (intPos & 0xFFF) - 2048;
        return new BlockPos(relativeTo.func_177958_n() + xp, yp, relativeTo.func_177952_p() + zp);
    }
}
