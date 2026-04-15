// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import java.util.function.DoubleBinaryOperator;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;

public class VecHelper
{
    public static Vec3d addSide(final Vec3d vec, final EnumFacing side, final double mult) {
        if (side == null) {
            return vec;
        }
        return vec.func_72441_c(side.func_82601_c() * mult, side.func_96559_d() * mult, side.func_82599_e() * mult);
    }
    
    public static Vec3d randUnitVec(final Random rand) {
        final float t = rand.nextFloat() * 3.1415927f * 2.0f;
        final float s = rand.nextFloat() * 3.1415927f * 2.0f;
        final float cs = MathHelper.func_76134_b(s);
        return new Vec3d((double)(cs * MathHelper.func_76134_b(t)), (double)(cs * MathHelper.func_76126_a(t)), (double)MathHelper.func_76126_a(s));
    }
    
    public static Vec3d lambdaCombine(final Vec3d left, final Vec3d right, final DoubleBinaryOperator lambda) {
        return new Vec3d(lambda.applyAsDouble(left.field_72450_a, right.field_72450_a), lambda.applyAsDouble(left.field_72448_b, right.field_72448_b), lambda.applyAsDouble(left.field_72449_c, right.field_72449_c));
    }
    
    public static Vec3d lambdaCombine(final Vec3d left, final double scalar, final DoubleBinaryOperator lambda) {
        return new Vec3d(lambda.applyAsDouble(left.field_72450_a, scalar), lambda.applyAsDouble(left.field_72448_b, scalar), lambda.applyAsDouble(left.field_72449_c, scalar));
    }
}
