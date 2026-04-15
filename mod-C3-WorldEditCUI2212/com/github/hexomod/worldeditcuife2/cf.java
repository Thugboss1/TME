// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.Minecraft;
import java.awt.Color;

public class cf
{
    public static boolean a;
    public static a b;
    private static bu c;
    private static Color d;
    private static float e;
    private static Color f;
    private static float g;
    private static Color h;
    private static float i;
    
    public static boolean a() {
        cf.a = !cf.a;
        com.github.hexomod.worldeditcuife2.b.b();
        return cf.a;
    }
    
    public static void a(final Color color) {
        cf.d = color;
        cf.c.e().b().a(color);
        com.github.hexomod.worldeditcuife2.b.b();
    }
    
    public static Color b() {
        return cf.d;
    }
    
    public static void a(final float width) {
        cf.e = width;
        cf.c.e().b().a(width);
        com.github.hexomod.worldeditcuife2.b.b();
    }
    
    public static float c() {
        return cf.e;
    }
    
    public static void b(final Color color) {
        cf.f = color;
        cf.c.g().b().a(color);
        com.github.hexomod.worldeditcuife2.b.b();
    }
    
    public static Color d() {
        return cf.f;
    }
    
    public static void b(final float width) {
        cf.g = width;
        cf.c.g().b().a(width);
        com.github.hexomod.worldeditcuife2.b.b();
    }
    
    public static float e() {
        return cf.g;
    }
    
    public static void c(final Color color) {
        cf.h = color;
        cf.c.i().b().a(color);
        com.github.hexomod.worldeditcuife2.b.b();
    }
    
    public static Color f() {
        return cf.h;
    }
    
    public static void c(final float width) {
        cf.i = width;
        cf.c.i().b().a(width);
        com.github.hexomod.worldeditcuife2.b.b();
    }
    
    public static float g() {
        return cf.i;
    }
    
    public static void d(final float partialTicks) {
        if (!cf.a) {
            return;
        }
        if (cf.b == cf.a.OFF) {
            return;
        }
        final bI viewPos = new bI(Minecraft.func_71410_x().func_175606_aa(), partialTicks);
        if (cf.b == cf.a.SURROUND) {
            cf.c.d(true).e(false).f(false).a(viewPos);
        }
        else if (cf.b == cf.a.COMPLETE) {
            cf.c.d(true).e(true).f(true).a(viewPos);
        }
    }
    
    static {
        cf.c = new bu();
        cf.d = cf.c.e().b().b();
        cf.e = cf.c.e().b().a();
        cf.f = cf.c.g().b().b();
        cf.g = cf.c.g().b().a();
        cf.h = cf.c.i().b().b();
        cf.i = cf.c.i().b().a();
    }
    
    public enum a
    {
        OFF(bd.a("Chunk.renderer.mode.off")), 
        SURROUND(bd.a("Chunk.renderer.mode.surround")), 
        COMPLETE(bd.a("Chunk.renderer.mode.complete"));
        
        private String name;
        
        private a(final String name) {
            this.name = name;
        }
        
        public static a a() {
            return cf.b = ((cf.b.ordinal() < values().length - 1) ? values()[cf.b.ordinal() + 1] : values()[0]);
        }
        
        public String b() {
            return this.name;
        }
    }
}
