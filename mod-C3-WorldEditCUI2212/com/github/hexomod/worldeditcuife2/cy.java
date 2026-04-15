// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cy extends ct
{
    private bL a;
    
    public cy() {
        this.a = new bL();
    }
    
    @Override
    public cz a() {
        return cz.POLYHEDRON;
    }
    
    @Override
    public void a(final ci cmd) {
        cB.a("Polyhedron command :" + cmd.b().toString());
        if (cmd instanceof cm) {
            final cm cmdPoint = (cm)cmd;
            final int id = cmdPoint.d();
            final double x = cmdPoint.e();
            final double y = cmdPoint.f();
            final double z = cmdPoint.g();
            this.a(id, x, y, z);
        }
    }
    
    public bL b() {
        return this.a;
    }
    
    public void a(final int id, final double x, final double y, final double z) {
        this.a.a(id, (int)x, (int)y, (int)z);
    }
    
    @Override
    public void a(final bI viewPos) {
        this.a.a(viewPos);
    }
}
