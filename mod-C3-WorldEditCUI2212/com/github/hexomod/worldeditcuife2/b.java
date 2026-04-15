// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.awt.Color;
import net.minecraftforge.common.config.Property;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.config.Configuration;

public class b extends Configuration
{
    public static final String a = "Mod Options";
    public static final String b = "Distance renderer";
    public static final String c = "Chunk renderer";
    public static final String d = "Cui renderer";
    public static final String e = "Cui cuboid renderer";
    public static final String f = "Cui cylinder renderer";
    public static final String g = "Cui ellipsoid renderer";
    public static final String h = "Cui convex renderer";
    public static final String i = "Cui polygon renderer";
    public static final String j = "1.0";
    private static final b n;
    static boolean k;
    public static boolean l;
    public static boolean m;
    
    private b() {
        super(new File(Minecraft.func_71410_x().field_71412_D.toString() + "/config/" + "worldeditcuife2" + ".cfg"), "1.0");
    }
    
    public Property a(final String category, final String key) {
        switch (category) {
            case "Mod Options": {
                if (key.equals("enable")) {
                    return this.get(category, key, true).setLanguageKey("wecuife2.keys.cuiToggleVisibility");
                }
                if (key.equals("debug")) {
                    return this.get(category, key, false);
                }
                break;
            }
            case "Distance renderer": {
                if (key.equals("enable")) {
                    return this.get(category, key, true);
                }
                if (key.equals("mode")) {
                    return this.get(category, key, ch.a.OFF.ordinal());
                }
                break;
            }
            case "Chunk renderer": {
                if (key.equals("enable")) {
                    return this.get(category, key, true);
                }
                if (key.equals("mode")) {
                    return this.get(category, key, cf.a.OFF.ordinal());
                }
                if (key.equals("chunk.color")) {
                    return this.get(category, key, cf.b().getRGB());
                }
                if (key.equals("chunk.width")) {
                    return this.get(category, key, (double)cf.c());
                }
                if (key.equals("grid.color")) {
                    return this.get(category, key, cf.d().getRGB());
                }
                if (key.equals("grid.width")) {
                    return this.get(category, key, (double)cf.e());
                }
                if (key.equals("height.color")) {
                    return this.get(category, key, cf.f().getRGB());
                }
                if (key.equals("height.width")) {
                    return this.get(category, key, (double)cf.g());
                }
                break;
            }
            case "Cui renderer": {
                if (key.equals("enable")) {
                    return this.get(category, key, true);
                }
                break;
            }
            case "Cui cuboid renderer": {
                if (key.equals("cuboid.first.main.color")) {
                    return this.get(category, key, cg.a().getRGB());
                }
                if (key.equals("cuboid.first.outer.color")) {
                    return this.get(category, key, cg.b().getRGB());
                }
                if (key.equals("cuboid.first.width")) {
                    return this.get(category, key, (double)cg.c());
                }
                if (key.equals("cuboid.second.main.color")) {
                    return this.get(category, key, cg.d().getRGB());
                }
                if (key.equals("cuboid.second.outer.color")) {
                    return this.get(category, key, cg.e().getRGB());
                }
                if (key.equals("cuboid.second.width")) {
                    return this.get(category, key, (double)cg.f());
                }
                if (key.equals("cuboid.grid.color")) {
                    return this.get(category, key, cg.g().getRGB());
                }
                if (key.equals("cuboid.grid.width")) {
                    return this.get(category, key, (double)cg.h());
                }
                if (key.equals("cuboid.grid.edge.color")) {
                    return this.get(category, key, cg.i().getRGB());
                }
                if (key.equals("cuboid.grid.edge.width")) {
                    return this.get(category, key, (double)cg.j());
                }
                break;
            }
            case "Cui cylinder renderer": {
                if (key.equals("cylinder.center.main.color")) {
                    return this.get(category, key, cg.k().getRGB());
                }
                if (key.equals("cylinder.center.outer.color")) {
                    return this.get(category, key, cg.l().getRGB());
                }
                if (key.equals("cylinder.center.width")) {
                    return this.get(category, key, (double)cg.m());
                }
                if (key.equals("cylinder.top.color")) {
                    return this.get(category, key, cg.n().getRGB());
                }
                if (key.equals("cylinder.top.width")) {
                    return this.get(category, key, (double)cg.o());
                }
                if (key.equals("cylinder.middle.color")) {
                    return this.get(category, key, cg.p().getRGB());
                }
                if (key.equals("cylinder.middle.width")) {
                    return this.get(category, key, (double)cg.q());
                }
                if (key.equals("cylinder.bottom.color")) {
                    return this.get(category, key, cg.r().getRGB());
                }
                if (key.equals("cylinder.bottom.width")) {
                    return this.get(category, key, (double)cg.s());
                }
                break;
            }
            case "Cui ellipsoid renderer": {
                if (key.equals("ellipsoid.color")) {
                    return this.get(category, key, cg.t().getRGB());
                }
                if (key.equals("ellipsoid.width")) {
                    return this.get(category, key, (double)cg.u());
                }
                if (key.equals("ellipsoid.center.main.color")) {
                    return this.get(category, key, cg.v().getRGB());
                }
                if (key.equals("ellipsoid.center.outer.color")) {
                    return this.get(category, key, cg.w().getRGB());
                }
                if (key.equals("ellipsoid.center.width")) {
                    return this.get(category, key, (double)cg.x());
                }
                if (key.equals("ellipsoid.radx.main.color")) {
                    return this.get(category, key, cg.y().getRGB());
                }
                if (key.equals("ellipsoid.radx.outer.color")) {
                    return this.get(category, key, cg.z().getRGB());
                }
                if (key.equals("ellipsoid.radx.width")) {
                    return this.get(category, key, (double)cg.A());
                }
                if (key.equals("ellipsoid.rady.main.color")) {
                    return this.get(category, key, cg.B().getRGB());
                }
                if (key.equals("ellipsoid.rady.outer.color")) {
                    return this.get(category, key, cg.C().getRGB());
                }
                if (key.equals("ellipsoid.rady.width")) {
                    return this.get(category, key, (double)cg.D());
                }
                if (key.equals("ellipsoid.radz.main.color")) {
                    return this.get(category, key, cg.E().getRGB());
                }
                if (key.equals("ellipsoid.radz.outer.color")) {
                    return this.get(category, key, cg.F().getRGB());
                }
                if (key.equals("ellipsoid.radz.width")) {
                    return this.get(category, key, (double)cg.G());
                }
                break;
            }
            case "Cui convex renderer": {
                if (key.equals("convex.main.main.color")) {
                    return this.get(category, key, cg.H().getRGB());
                }
                if (key.equals("convex.main.outer.color")) {
                    return this.get(category, key, cg.I().getRGB());
                }
                if (key.equals("convex.main.width")) {
                    return this.get(category, key, (double)cg.J());
                }
                if (key.equals("convex.secondary.color")) {
                    return this.get(category, key, cg.K().getRGB());
                }
                if (key.equals("convex.secondary.width")) {
                    return this.get(category, key, (double)cg.L());
                }
                if (key.equals("convex.line.color")) {
                    return this.get(category, key, cg.M().getRGB());
                }
                if (key.equals("convex.line.width")) {
                    return this.get(category, key, (double)cg.N());
                }
                break;
            }
            case "Cui polygon renderer": {
                if (key.equals("polygon.color")) {
                    return this.get(category, key, cg.O().getRGB());
                }
                if (key.equals("polygon.width")) {
                    return this.get(category, key, (double)cg.P());
                }
                if (key.equals("polygon.grid.color")) {
                    return this.get(category, key, cg.Q().getRGB());
                }
                if (key.equals("polygon.grid.width")) {
                    return this.get(category, key, (double)cg.R());
                }
                break;
            }
        }
        return null;
    }
    
    private void c() {
        com.github.hexomod.worldeditcuife2.b.k = true;
        this.addCustomCategoryComment("Mod Options", "Settings relative to WorldEditCui.");
        this.addCustomCategoryComment("Distance renderer", "Settings relative to the distance renderer.");
        this.addCustomCategoryComment("Chunk renderer", "Settings relative to the chunk renderer.");
        this.addCustomCategoryComment("Cui renderer", "Settings relative to CUI selections.");
        this.addCustomCategoryComment("Cui cuboid renderer", "Settings relative to CUI cuboid selections.");
        this.addCustomCategoryComment("Cui cylinder renderer", "Settings relative to CUI cylinder selections.");
        this.addCustomCategoryComment("Cui ellipsoid renderer", "Settings relative to CUI ellipsoid selections.");
        this.addCustomCategoryComment("Cui convex renderer", "Settings relative to CUI convex selections.");
        this.addCustomCategoryComment("Cui polygon renderer", "Settings relative to CUI polygon selections.");
        com.github.hexomod.worldeditcuife2.b.l = this.a("Mod Options", "enable").getBoolean();
        com.github.hexomod.worldeditcuife2.b.m = this.a("Mod Options", "debug").getBoolean();
        ch.a = this.a("Distance renderer", "enable").getBoolean();
        ch.b = ch.a.values()[this.a("Distance renderer", "mode").getInt()];
        cf.a = this.a("Chunk renderer", "enable").getBoolean();
        cf.b = cf.a.values()[this.a("Chunk renderer", "mode").getInt()];
        cf.a(new Color(this.a("Chunk renderer", "chunk.color").getInt(), true));
        cf.a((float)this.a("Chunk renderer", "chunk.width").getDouble());
        cf.b(new Color(this.a("Chunk renderer", "grid.color").getInt(), true));
        cf.b((float)this.a("Chunk renderer", "grid.width").getDouble());
        cf.c(new Color(this.a("Chunk renderer", "height.color").getInt(), true));
        cf.c((float)this.a("Chunk renderer", "height.width").getDouble());
        cg.a = this.a("Cui renderer", "enable").getBoolean();
        cg.a(new Color(this.a("Cui cuboid renderer", "cuboid.first.main.color").getInt(), true));
        cg.b(new Color(this.a("Cui cuboid renderer", "cuboid.first.outer.color").getInt(), true));
        cg.a((float)this.a("Cui cuboid renderer", "cuboid.first.width").getDouble());
        cg.c(new Color(this.a("Cui cuboid renderer", "cuboid.second.main.color").getInt(), true));
        cg.d(new Color(this.a("Cui cuboid renderer", "cuboid.second.outer.color").getInt(), true));
        cg.b((float)this.a("Cui cuboid renderer", "cuboid.second.width").getDouble());
        cg.e(new Color(this.a("Cui cuboid renderer", "cuboid.grid.color").getInt(), true));
        cg.c((float)this.a("Cui cuboid renderer", "cuboid.grid.width").getDouble());
        cg.f(new Color(this.a("Cui cuboid renderer", "cuboid.grid.edge.color").getInt(), true));
        cg.d((float)this.a("Cui cuboid renderer", "cuboid.grid.edge.width").getDouble());
        cg.g(new Color(this.a("Cui cylinder renderer", "cylinder.center.main.color").getInt(), true));
        cg.h(new Color(this.a("Cui cylinder renderer", "cylinder.center.outer.color").getInt(), true));
        cg.e((float)this.a("Cui cylinder renderer", "cylinder.center.width").getDouble());
        cg.i(new Color(this.a("Cui cylinder renderer", "cylinder.top.color").getInt(), true));
        cg.f((float)this.a("Cui cylinder renderer", "cylinder.top.width").getDouble());
        cg.j(new Color(this.a("Cui cylinder renderer", "cylinder.middle.color").getInt(), true));
        cg.g((float)this.a("Cui cylinder renderer", "cylinder.middle.width").getDouble());
        cg.k(new Color(this.a("Cui cylinder renderer", "cylinder.bottom.color").getInt(), true));
        cg.h((float)this.a("Cui cylinder renderer", "cylinder.bottom.width").getDouble());
        cg.l(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.color").getInt(), true));
        cg.i((float)this.a("Cui ellipsoid renderer", "ellipsoid.width").getDouble());
        cg.m(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.center.main.color").getInt(), true));
        cg.n(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.center.outer.color").getInt(), true));
        cg.j((float)this.a("Cui ellipsoid renderer", "ellipsoid.center.width").getDouble());
        cg.o(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.radx.main.color").getInt(), true));
        cg.p(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.radx.outer.color").getInt(), true));
        cg.k((float)this.a("Cui ellipsoid renderer", "ellipsoid.radx.width").getDouble());
        cg.q(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.rady.main.color").getInt(), true));
        cg.r(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.rady.outer.color").getInt(), true));
        cg.l((float)this.a("Cui ellipsoid renderer", "ellipsoid.rady.width").getDouble());
        cg.s(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.radz.main.color").getInt(), true));
        cg.t(new Color(this.a("Cui ellipsoid renderer", "ellipsoid.radz.outer.color").getInt(), true));
        cg.m((float)this.a("Cui ellipsoid renderer", "ellipsoid.radz.width").getDouble());
        cg.u(new Color(this.a("Cui convex renderer", "convex.main.main.color").getInt(), true));
        cg.v(new Color(this.a("Cui convex renderer", "convex.main.outer.color").getInt(), true));
        cg.n((float)this.a("Cui convex renderer", "convex.main.width").getDouble());
        cg.w(new Color(this.a("Cui convex renderer", "convex.secondary.color").getInt(), true));
        cg.o((float)this.a("Cui convex renderer", "convex.secondary.width").getDouble());
        cg.x(new Color(this.a("Cui convex renderer", "convex.line.color").getInt(), true));
        cg.p((float)this.a("Cui convex renderer", "convex.line.width").getDouble());
        cg.y(new Color(this.a("Cui polygon renderer", "polygon.color").getInt(), true));
        cg.q((float)this.a("Cui polygon renderer", "polygon.width").getDouble());
        cg.z(new Color(this.a("Cui polygon renderer", "polygon.grid.color").getInt(), true));
        cg.r((float)this.a("Cui polygon renderer", "polygon.grid.width").getDouble());
        com.github.hexomod.worldeditcuife2.b.k = false;
        if (this.hasChanged()) {
            this.d();
        }
    }
    
    private void d() {
        if (com.github.hexomod.worldeditcuife2.b.k) {
            return;
        }
        this.a("Mod Options", "enable").set(com.github.hexomod.worldeditcuife2.b.l);
        this.a("Mod Options", "enable").setComment("Enable or disable WorldEditCUI mod.");
        this.a("Mod Options", "debug").set(com.github.hexomod.worldeditcuife2.b.m);
        this.a("Mod Options", "debug").setComment("Enable or disable the debug mode.");
        this.a("Distance renderer", "enable").set(ch.a);
        this.a("Distance renderer", "enable").setComment("");
        this.a("Distance renderer", "mode").set(ch.b.ordinal());
        this.a("Distance renderer", "mode").setComment("");
        this.a("Chunk renderer", "enable").set(cf.a);
        this.a("Chunk renderer", "enable").setComment("");
        this.a("Chunk renderer", "mode").set(cf.b.ordinal());
        this.a("Chunk renderer", "mode").setComment("");
        this.a("Chunk renderer", "chunk.color").set(cf.b().getRGB());
        this.a("Chunk renderer", "chunk.color").setComment("");
        this.a("Chunk renderer", "chunk.width").set((double)cf.c());
        this.a("Chunk renderer", "chunk.width").setComment("");
        this.a("Chunk renderer", "grid.color").set(cf.d().getRGB());
        this.a("Chunk renderer", "grid.color").setComment("");
        this.a("Chunk renderer", "grid.width").set((double)cf.e());
        this.a("Chunk renderer", "grid.width").setComment("");
        this.a("Chunk renderer", "height.color").set(cf.f().getRGB());
        this.a("Chunk renderer", "height.color").setComment("");
        this.a("Chunk renderer", "height.width").set((double)cf.g());
        this.a("Chunk renderer", "height.width").setComment("");
        this.a("Cui renderer", "enable").set(cg.a);
        this.a("Cui renderer", "enable").setComment("");
        this.a("Cui cuboid renderer", "cuboid.first.main.color").set(cg.a().getRGB());
        this.a("Cui cuboid renderer", "cuboid.first.main.color").setComment("");
        this.a("Cui cuboid renderer", "cuboid.first.outer.color").set(cg.b().getRGB());
        this.a("Cui cuboid renderer", "cuboid.first.outer.color").setComment("");
        this.a("Cui cuboid renderer", "cuboid.first.width").set((double)cg.c());
        this.a("Cui cuboid renderer", "cuboid.first.width").setComment("");
        this.a("Cui cuboid renderer", "cuboid.second.main.color").set(cg.d().getRGB());
        this.a("Cui cuboid renderer", "cuboid.second.main.color").setComment("");
        this.a("Cui cuboid renderer", "cuboid.second.outer.color").set(cg.e().getRGB());
        this.a("Cui cuboid renderer", "cuboid.second.outer.color").setComment("");
        this.a("Cui cuboid renderer", "cuboid.second.width").set((double)cg.f());
        this.a("Cui cuboid renderer", "cuboid.second.width").setComment("");
        this.a("Cui cuboid renderer", "cuboid.grid.color").set(cg.g().getRGB());
        this.a("Cui cuboid renderer", "cuboid.grid.color").setComment("");
        this.a("Cui cuboid renderer", "cuboid.grid.width").set((double)cg.h());
        this.a("Cui cuboid renderer", "cuboid.grid.width").setComment("");
        this.a("Cui cuboid renderer", "cuboid.grid.edge.color").set(cg.i().getRGB());
        this.a("Cui cuboid renderer", "cuboid.grid.edge.color").setComment("");
        this.a("Cui cuboid renderer", "cuboid.grid.edge.width").set((double)cg.j());
        this.a("Cui cuboid renderer", "cuboid.grid.edge.width").setComment("");
        this.a("Cui cylinder renderer", "cylinder.center.main.color").set(cg.k().getRGB());
        this.a("Cui cylinder renderer", "cylinder.center.main.color").setComment("");
        this.a("Cui cylinder renderer", "cylinder.center.outer.color").set(cg.l().getRGB());
        this.a("Cui cylinder renderer", "cylinder.center.outer.color").setComment("");
        this.a("Cui cylinder renderer", "cylinder.center.width").set((double)cg.m());
        this.a("Cui cylinder renderer", "cylinder.center.width").setComment("");
        this.a("Cui cylinder renderer", "cylinder.top.color").set(cg.n().getRGB());
        this.a("Cui cylinder renderer", "cylinder.top.color").setComment("");
        this.a("Cui cylinder renderer", "cylinder.top.width").set((double)cg.o());
        this.a("Cui cylinder renderer", "cylinder.top.width").setComment("");
        this.a("Cui cylinder renderer", "cylinder.middle.color").set(cg.p().getRGB());
        this.a("Cui cylinder renderer", "cylinder.middle.color").setComment("");
        this.a("Cui cylinder renderer", "cylinder.middle.width").set((double)cg.q());
        this.a("Cui cylinder renderer", "cylinder.middle.width").setComment("");
        this.a("Cui cylinder renderer", "cylinder.bottom.color").set(cg.r().getRGB());
        this.a("Cui cylinder renderer", "cylinder.bottom.color").setComment("");
        this.a("Cui cylinder renderer", "cylinder.bottom.width").set((double)cg.s());
        this.a("Cui cylinder renderer", "cylinder.bottom.width").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.color").set(cg.t().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.width").set((double)cg.u());
        this.a("Cui ellipsoid renderer", "ellipsoid.width").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.center.main.color").set(cg.v().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.center.main.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.center.outer.color").set(cg.w().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.center.outer.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.center.width").set((double)cg.x());
        this.a("Cui ellipsoid renderer", "ellipsoid.center.width").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.radx.main.color").set(cg.y().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.radx.main.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.radx.outer.color").set(cg.z().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.radx.outer.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.radx.width").set((double)cg.A());
        this.a("Cui ellipsoid renderer", "ellipsoid.radx.width").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.rady.main.color").set(cg.B().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.rady.main.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.rady.outer.color").set(cg.C().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.rady.outer.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.rady.width").set((double)cg.D());
        this.a("Cui ellipsoid renderer", "ellipsoid.rady.width").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.radz.main.color").set(cg.E().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.radz.main.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.radz.outer.color").set(cg.F().getRGB());
        this.a("Cui ellipsoid renderer", "ellipsoid.radz.outer.color").setComment("");
        this.a("Cui ellipsoid renderer", "ellipsoid.radz.width").set((double)cg.G());
        this.a("Cui ellipsoid renderer", "ellipsoid.radz.width").setComment("");
        this.a("Cui convex renderer", "convex.main.main.color").set(cg.H().getRGB());
        this.a("Cui convex renderer", "convex.main.main.color").setComment("");
        this.a("Cui convex renderer", "convex.main.outer.color").set(cg.I().getRGB());
        this.a("Cui convex renderer", "convex.main.outer.color").setComment("");
        this.a("Cui convex renderer", "convex.main.width").set((double)cg.J());
        this.a("Cui convex renderer", "convex.main.width").setComment("");
        this.a("Cui convex renderer", "convex.secondary.color").set(cg.K().getRGB());
        this.a("Cui convex renderer", "convex.secondary.color").setComment("");
        this.a("Cui convex renderer", "convex.secondary.width").set((double)cg.L());
        this.a("Cui convex renderer", "convex.secondary.width").setComment("");
        this.a("Cui convex renderer", "convex.line.color").set(cg.M().getRGB());
        this.a("Cui convex renderer", "convex.line.color").setComment("");
        this.a("Cui convex renderer", "convex.line.width").set((double)cg.N());
        this.a("Cui convex renderer", "convex.line.width").setComment("");
        this.a("Cui polygon renderer", "polygon.color").set(cg.H().getRGB());
        this.a("Cui polygon renderer", "polygon.color").setComment("");
        this.a("Cui polygon renderer", "polygon.width").set((double)cg.J());
        this.a("Cui polygon renderer", "polygon.width").setComment("");
        this.a("Cui polygon renderer", "polygon.grid.color").set(cg.K().getRGB());
        this.a("Cui polygon renderer", "polygon.grid.color").setComment("");
        this.a("Cui polygon renderer", "polygon.grid.width").set((double)cg.L());
        this.a("Cui polygon renderer", "polygon.grid.width").setComment("");
        if (this.hasChanged()) {
            this.save();
        }
    }
    
    public static void a() {
        com.github.hexomod.worldeditcuife2.b.n.c();
    }
    
    public static void b() {
        com.github.hexomod.worldeditcuife2.b.n.d();
    }
    
    static {
        (n = new b()).c();
        com.github.hexomod.worldeditcuife2.b.k = false;
    }
}
