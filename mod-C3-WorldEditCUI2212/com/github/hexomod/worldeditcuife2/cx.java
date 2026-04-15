// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

public class cx extends ct
{
    private cc a;
    
    public cx() {
        this.a = new cc();
    }
    
    @Override
    public cz a() {
        return cz.POLYGON;
    }
    
    @Override
    public void a(final ci cmd) {
        cB.a("Polygon command :" + cmd.b().toString());
        if (cmd instanceof cn) {
            final cn cmdPoint2D = (cn)cmd;
            final int id = cmdPoint2D.d();
            final int x = cmdPoint2D.e();
            final int z = cmdPoint2D.f();
            this.a(id, x, z);
        }
        if (cmd instanceof cl) {
            final cl cmdMinMax = (cl)cmd;
            final int min = cmdMinMax.d();
            final int max = cmdMinMax.e();
            this.a(min, max);
        }
    }
    
    public cc b() {
        return this.a;
    }
    
    public void a(final int id, final int x, final int z) {
        this.a.a(id, x, z);
    }
    
    public void a(final int min, final int max) {
        this.a.a(min, max);
    }
    
    @Override
    public void a(final bI viewPos) {
        this.a.a(viewPos);
    }
}
