// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;

public class cw extends ct
{
    private bZ a;
    
    public cw() {
        this.a = new bZ();
    }
    
    @Override
    public cz a() {
        return cz.ELLIPSOID;
    }
    
    @Override
    public void a(final ci cmd) {
        cB.a("Ellipsoid command :" + cmd.b().toString());
        if (cmd instanceof ck) {
            final ck cmdEll = (ck)cmd;
            final int id = cmdEll.d();
            final double x = cmdEll.e();
            final double y = cmdEll.f();
            final double z = cmdEll.g();
            if (id == 0) {
                this.a(x, y, z);
            }
            else if (id == 1) {
                this.b(x, y, z);
            }
        }
    }
    
    public bZ b() {
        return this.a;
    }
    
    public void a(final double x, final double y, final double z) {
        this.a.a(new BlockPos(x, y, z));
    }
    
    public void b(final double radX, final double radY, final double radZ) {
        this.a.a(new Vec3d(radX, radY, radZ));
    }
    
    @Override
    public void a(final bI viewPos) {
        this.a.a(viewPos);
    }
}
