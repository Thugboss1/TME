// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public class WritablePos extends BlockPos
{
    public WritablePos(final int x, final int y, final int z) {
        super(x, y, z);
    }
    
    public WritablePos(final double x, final double y, final double z) {
        super(x, y, z);
    }
    
    public WritablePos(final Entity source) {
        super(source);
    }
    
    public WritablePos(final Vec3d vec) {
        super(vec);
    }
    
    public WritablePos(final Vec3i source) {
        super(source);
    }
    
    public WritablePos(final String str) {
        this(str.split(","));
    }
    
    WritablePos(final String[] pars) {
        super(Integer.parseInt(pars[0]), Integer.parseInt(pars[1]), Integer.parseInt(pars[2]));
    }
    
    public String toString() {
        return toStr(this);
    }
    
    public static String toStr(final BlockPos pos) {
        return pos.func_177958_n() + "," + pos.func_177956_o() + "," + pos.func_177952_p();
    }
    
    public static String toStr(final Vec3i pos) {
        return pos.func_177958_n() + "," + pos.func_177956_o() + "," + pos.func_177952_p();
    }
    
    public static BlockPos fromStr(final String str) {
        return new WritablePos(str);
    }
}
