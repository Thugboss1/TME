// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;

public class StrPos extends BlockPos
{
    public StrPos(final int x, final int y, final int z) {
        super(x, y, z);
    }
    
    public String toString() {
        return toStr(this);
    }
    
    public static String toStr(final BlockPos pos) {
        return pos.func_177958_n() + "/" + pos.func_177956_o() + "/" + pos.func_177952_p();
    }
    
    public static BlockPos fromStr(final String str) {
        final String[] pars = str.split("/");
        return new BlockPos(Integer.parseInt(pars[0]), Integer.parseInt(pars[1]), Integer.parseInt(pars[2]));
    }
}
