// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.blocks;

import com.rwtema.extrautils2.backend.model.BoxSingleQuad;
import com.rwtema.extrautils2.backend.model.BoxModel;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.backend.model.Textures;
import java.util.function.DoubleBinaryOperator;
import net.minecraft.util.math.Vec3d;
import com.rwtema.extrautils2.backend.XUBlockTESR;

public class BlockKlein extends XUBlockTESR
{
    static final double STEM_WIDTH = 0.1;
    static final double STEM_HEIGHT = 0.7;
    static final double LOOP_RADIUS = 0.30000000000000004;
    static final double OFFSET = 0.35;
    static final double OFFSET2 = 0.65;
    static final double OFFSET3 = 0.1;
    
    public static double getStemRadius(double t) {
        if (t < 0.0) {
            t = (t + 10.0) % 1.0;
        }
        else if (t > 1.0) {
            t %= 1.0;
        }
        if (t < 0.35) {
            return getBulbWidth(t / 0.35);
        }
        if (t < 0.44999999999999996) {
            double v = (t - 0.35) / 0.1;
            v = (1.0 + Math.cos(v * 3.141592653589793)) / 2.0;
            return (1.0 - v) * 0.1 + v * getBulbWidth(1.0);
        }
        if (t > 0.9 && t < 1.0) {
            double v = (t - 0.9) / 0.1;
            if (v > 1.0) {
                v = 1.0;
            }
            v = Math.sqrt(1.0 - v * v);
            return (1.0 - v) * 0.1 + v * getBulbWidth(0.0);
        }
        return 0.1;
    }
    
    public static double getBulbWidth(final double t) {
        final double a = 0.1 + 0.2 * circle(-1.0 + t * 3.0);
        final double v2 = 0.8 * (1.0 - t) + t * 0.1;
        return t * v2 + (1.0 - t) * a;
    }
    
    public static Vec3d getStemNormal(double t) {
        if (t < 0.0) {
            t = (t + 10.0) % 1.0;
        }
        boolean isReturning;
        if (t > 1.0) {
            isReturning = true;
            t %= 1.0;
        }
        else {
            isReturning = false;
        }
        double x;
        double y;
        if (t < 0.35) {
            x = -1.0;
            y = 0.0;
        }
        else if (t < 0.65) {
            final double k = (t - 0.35) / 0.30000000000000004 * 3.141592653589793;
            x = -Math.cos(k);
            y = Math.sin(k);
        }
        else {
            final double k = (t - 0.65) / 0.35;
            y = -Math.sin(k * 3.141592653589793);
            final double v = x = 1.0 / Math.sqrt(1.0 + y * y);
            y *= v;
        }
        if (isReturning) {
            x *= -1.0;
            y *= -1.0;
        }
        return new Vec3d(x, y, 0.0);
    }
    
    public static Vec3d getStemPos(double t) {
        if (t < 0.0) {
            t = (t + 10.0) % 1.0;
        }
        else if (t > 1.0) {
            t %= 1.0;
        }
        double x;
        double y;
        if (t < 0.35) {
            x = 0.0;
            y = t / 0.35 * 0.7;
        }
        else if (t < 0.65) {
            final double k = (t - 0.35) / 0.30000000000000004 * 3.141592653589793;
            x = 0.30000000000000004 - 0.30000000000000004 * Math.cos(k);
            y = 0.7 + 0.30000000000000004 * Math.sin(k);
        }
        else {
            final double k = (t - 0.65) / 0.35;
            x = 0.30000000000000004 + 0.30000000000000004 * Math.cos(k * 3.141592653589793);
            y = 0.7 * (1.0 - k);
        }
        return new Vec3d(0.34455 + x, -0.05 + y, 0.5);
    }
    
    public static double circle(final double t) {
        if (t < -1.0) {
            return 0.0;
        }
        if (t > 1.0) {
            return 0.0;
        }
        return Math.sqrt(1.0 - t * t);
    }
    
    public static Vec3d apply(final Vec3d a, final Vec3d b, final DoubleBinaryOperator f) {
        return new Vec3d(f.applyAsDouble(a.field_72450_a, b.field_72450_a), f.applyAsDouble(a.field_72448_b, b.field_72448_b), f.applyAsDouble(a.field_72449_c, b.field_72449_c));
    }
    
    @Override
    public void registerTextures() {
        Textures.register("klein_lighting");
    }
    
    @Override
    public BoxModel getWorldModel(@Nullable final ItemStack stack, final IBlockState state, final float timer) {
        final BoxModel model = new BoxModel();
        model.addBoxI(0, 0, 0, 16, 16, 16);
        return model;
    }
    
    @Override
    public BoxModel getRenderModel(@Nullable final ItemStack stack, final IBlockState state, final float timer) {
        final BoxModel model = new BoxModel();
        final double time = timer / 30.0f % 4.0f;
        final double offset = 0.05;
        final int angle_n = 8;
        final int height_n = 10;
        final double[] ca = new double[8];
        final double[] sa = new double[8];
        for (int i = 0; i < 8; ++i) {
            final double t = i * 3.141592653589793 * 2.0 / 8.0;
            ca[i] = Math.cos(t);
            sa[i] = Math.sin(t);
        }
        final double r = 0.95;
        for (int z = -1; z <= 1; z += 2) {
            int j = 0;
            while (true) {
                if (z == 1) {
                    if (j >= 10) {
                        break;
                    }
                }
                else if (j <= -10) {
                    break;
                }
                final double tA = time + 0.05 * j;
                final double tB = time + 0.05 * (j + 1);
                final Vec3d stemPosA = getStemPos(tA).func_178786_a(0.5, 0.5, 0.5).func_186678_a(0.95).func_72441_c(0.5, 0.5, 0.5);
                final Vec3d stemPosB = getStemPos(tB).func_178786_a(0.5, 0.5, 0.5).func_186678_a(0.95).func_72441_c(0.5, 0.5, 0.5);
                final double radA = getStemRadius(tA) * 0.95;
                final double radB = getStemRadius(tB) * 0.95;
                final Vec3d normA = getStemNormal(tA);
                final Vec3d normB = getStemNormal(tB);
                for (int k = 0; k < 8; ++k) {
                    final int j2 = (k + 1) % 8;
                    final float u0 = k / 8.0f;
                    final float u2 = (k + 1) / 8.0f;
                    final float v0 = (1.0f + j / 10.0f) / 2.0f;
                    final float v2 = (1.0f + (j + 1) / 10.0f) / 2.0f;
                    model.add(new BoxSingleQuad(stemPosA.func_178787_e(normA.func_186678_a(radA * ca[k])).func_72441_c(0.0, 0.0, radA * sa[k]), u0, v0, stemPosB.func_178787_e(normB.func_186678_a(radB * ca[k])).func_72441_c(0.0, 0.0, radB * sa[k]), u0, v2, stemPosB.func_178787_e(normB.func_186678_a(radB * ca[j2])).func_72441_c(0.0, 0.0, radB * sa[j2]), u2, v2, stemPosA.func_178787_e(normA.func_186678_a(radA * ca[j2])).func_72441_c(0.0, 0.0, radA * sa[j2]), u2, v0).setDoubleSided(false).setTexture("klein_lighting"));
                }
                j += z;
            }
        }
        return model;
    }
    
    interface dubFunc
    {
        double apply(final double p0, final double p1);
    }
}
