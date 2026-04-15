// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class bl
{
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    
    public bl(final int x, final int y, final int w, final int h) {
        this.a = x;
        this.b = y;
        this.c = w;
        this.d = h;
    }
    
    public bl a(final int xd, final int yd) {
        return new bl(this.a + xd, this.b + yd, this.c, this.d);
    }
}
