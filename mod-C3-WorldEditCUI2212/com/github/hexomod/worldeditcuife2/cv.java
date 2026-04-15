// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;

public class cv extends ct
{
    private bV a;
    
    public cv() {
        this.a = new bV();
    }
    
    @Override
    public cz a() {
        return cz.CYLINDER;
    }
    
    @Override
    public void a(final ci cmd) {
        cB.a("Cylinder command :" + cmd.b().toString());
        if (cmd instanceof cj) {
            final cj cmdCyl = (cj)cmd;
            final double x = cmdCyl.d();
            final double y = cmdCyl.e();
            final double z = cmdCyl.f();
            final double radX = cmdCyl.g();
            final double radZ = cmdCyl.h();
            this.a(x, y, z);
            this.a(radX, radZ);
        }
        if (cmd instanceof cl) {
            final cl cmdMinMax = (cl)cmd;
            final int min = cmdMinMax.d();
            final int max = cmdMinMax.e();
            this.a(min, max);
        }
    }
    
    public bV b() {
        return this.a;
    }
    
    public void a(final double x, final double y, final double z) {
        this.a.a(new BlockPos(x, y, z));
    }
    
    public void a(final double radX, final double radZ) {
        this.a.a(radX, radZ);
    }
    
    public void a(final int min, final int max) {
        this.a.a(min, max);
    }
    
    @Override
    public void a(final bI viewPos) {
        this.a.a(viewPos);
    }
}
