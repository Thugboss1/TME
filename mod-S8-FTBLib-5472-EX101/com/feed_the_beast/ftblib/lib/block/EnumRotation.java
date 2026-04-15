// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.block;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IStringSerializable;

public enum EnumRotation implements IStringSerializable
{
    NORMAL("normal"), 
    FACING_DOWN("down"), 
    UPSIDE_DOWN("upside_down"), 
    FACING_UP("up");
    
    public static final EnumRotation[] VALUES;
    private final String name;
    
    private EnumRotation(final String n) {
        this.name = n;
    }
    
    public int getModelRotationIndexFromFacing(final EnumFacing facing) {
        return this.ordinal() << 2 | facing.func_176734_d().func_176736_b();
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public static EnumRotation getRotationFromEntity(final BlockPos pos, final EntityLivingBase placer) {
        if (MathHelper.func_76135_e((float)(placer.field_70165_t - pos.func_177958_n())) < 2.0f && MathHelper.func_76135_e((float)(placer.field_70161_v - pos.func_177952_p())) < 2.0f) {
            final double d = placer.field_70163_u + placer.func_70047_e();
            if (d - pos.func_177956_o() > 2.0) {
                return EnumRotation.FACING_UP;
            }
            if (pos.func_177956_o() - d > 0.0) {
                return EnumRotation.FACING_DOWN;
            }
        }
        return EnumRotation.NORMAL;
    }
    
    static {
        VALUES = values();
    }
}
