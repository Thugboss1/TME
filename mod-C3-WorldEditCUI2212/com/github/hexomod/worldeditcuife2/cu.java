// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cu extends ct
{
    private bP a;
    
    public cu() {
        this.a = new bP();
    }
    
    @Override
    public cz a() {
        return cz.CUBOID;
    }
    
    @Override
    public void a(final ci cmd) {
        cB.a("Cuboid command :" + cmd.b().toString());
        if (cmd instanceof cm) {
            final cm cmdPoint = (cm)cmd;
            final int id = cmdPoint.d();
            final double x = cmdPoint.e();
            final double y = cmdPoint.f();
            final double z = cmdPoint.g();
            this.a(id, x, y, z);
        }
    }
    
    public bP b() {
        return this.a;
    }
    
    public void a(final int id, final double x, final double y, final double z) {
        if (id == 0) {
            this.a.a(new bB(x, y, z));
        }
        else if (id == 1) {
            this.a.b(new bB(x, y, z));
        }
    }
    
    @Override
    public void a(final bI viewPos) {
        this.a.a(viewPos);
    }
}
