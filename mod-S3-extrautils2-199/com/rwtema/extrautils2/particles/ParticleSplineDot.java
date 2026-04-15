// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.particles;

import com.rwtema.extrautils2.utils.helpers.SplineHelper;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;

public class ParticleSplineDot extends ParticleDot
{
    Vec3d startPos;
    Vec3d endPos;
    Vec3d startVel;
    Vec3d endVel;
    double[] xParam;
    double[] yParam;
    double[] zParam;
    
    public ParticleSplineDot(final World world, final Vec3d startPos, final Vec3d endPos, final Vec3d startVel, final Vec3d endVel, final float r, final float g, final float b, final int age) {
        super(world, startPos.field_72450_a, startPos.field_72448_b, startPos.field_72449_c, r, g, b);
        this.startPos = startPos;
        this.endPos = endPos;
        this.startVel = startVel;
        this.endVel = endVel;
        this.xParam = SplineHelper.splineParams(startPos.field_72450_a, endPos.field_72450_a, startVel.field_72450_a, endVel.field_72450_a);
        this.yParam = SplineHelper.splineParams(startPos.field_72448_b, endPos.field_72448_b, startVel.field_72448_b, endVel.field_72448_b);
        this.zParam = SplineHelper.splineParams(startPos.field_72449_c, endPos.field_72449_c, startVel.field_72449_c, endVel.field_72449_c);
        this.field_70547_e = age;
    }
    
    public void func_187110_a(final double x, final double y, final double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(x, y, z));
        this.func_187118_j();
    }
    
    @Override
    public void func_189213_a() {
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        final double h = this.field_70546_d / (double)this.field_70547_e;
        this.field_187126_f = SplineHelper.evalSpline(h, this.xParam);
        this.field_187127_g = SplineHelper.evalSpline(h, this.yParam);
        this.field_187128_h = SplineHelper.evalSpline(h, this.zParam);
        this.field_187129_i = SplineHelper.evalSpline(h, this.xParam) - this.field_187123_c;
        this.field_187130_j = SplineHelper.evalSpline(h, this.yParam) - this.field_187124_d;
        this.field_187131_k = SplineHelper.evalSpline(h, this.zParam) - this.field_187125_e;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
    }
}
