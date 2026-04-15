// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.Minecraft;

public class ch
{
    public static boolean a;
    public static a b;
    
    public static boolean a() {
        ch.a = !ch.a;
        com.github.hexomod.worldeditcuife2.b.b();
        return ch.a;
    }
    
    public static void a(final float partialTicks) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (ch.a && ch.b != ch.a.OFF && (mc.field_71415_G || (mc.field_71462_r != null && mc.field_71462_r instanceof GuiChat)) && !mc.field_71474_y.field_74330_P) {
            final String distanceString = b();
            final ScaledResolution res = new ScaledResolution(mc);
            final int width = res.func_78326_a();
            final int height = res.func_78328_b();
            final int distanceStringWidth = mc.field_71466_p.func_78256_a(distanceString);
            mc.field_71466_p.func_175063_a(distanceString, (float)(width / 2 - distanceStringWidth / 2), (float)(height / 2 - 10), 16777215);
        }
    }
    
    protected static String b() {
        final Minecraft mc = Minecraft.func_71410_x();
        final RayTraceResult objectMouseOver = mc.field_71439_g.func_174822_a(300.0, 1.0f);
        if (objectMouseOver == null || objectMouseOver.field_72313_a != RayTraceResult.Type.BLOCK) {
            return TextFormatting.GOLD + "[" + bd.a("worldeditcuife2", "distance.renderer.far") + "]";
        }
        if (ch.b == ch.a.SIMPLE) {
            final double playerX = mc.field_71439_g.field_70165_t;
            final double playerY = mc.field_71439_g.field_70163_u + mc.field_71439_g.func_70047_e();
            final double playerZ = mc.field_71439_g.field_70161_v;
            final double blockX = objectMouseOver.field_72307_f.field_72450_a;
            final double blockY = objectMouseOver.field_72307_f.field_72448_b;
            final double blockZ = objectMouseOver.field_72307_f.field_72449_c;
            double deltaX;
            if (playerX < blockX) {
                deltaX = blockX - playerX;
            }
            else if (playerX > blockX + 0.5) {
                deltaX = playerX - blockX;
            }
            else {
                deltaX = playerX - blockX;
            }
            double deltaY;
            if (playerY < blockY) {
                deltaY = blockY - playerY;
            }
            else if (playerY > blockY) {
                deltaY = playerY - blockY;
            }
            else {
                deltaY = playerY - blockY;
            }
            double deltaZ;
            if (playerZ < blockZ) {
                deltaZ = blockZ - playerZ;
            }
            else if (playerZ > blockZ) {
                deltaZ = playerZ - blockZ;
            }
            else {
                deltaZ = playerZ - blockZ;
            }
            final double farthestHorizontalDistance = Math.max(Math.abs(deltaX), Math.abs(deltaZ));
            final double farthestDistance = Math.max(Math.abs(deltaY), farthestHorizontalDistance);
            return TextFormatting.GOLD + "[" + String.format("%1$,.1f", farthestDistance) + "]";
        }
        if (ch.b == ch.a.COORDINATE) {
            final BlockPos pos = objectMouseOver.func_178782_a();
            return TextFormatting.GOLD + "[" + pos.func_177958_n() + ", " + pos.func_177956_o() + ", " + pos.func_177952_p() + "]";
        }
        return TextFormatting.GOLD + "[???]";
    }
    
    public enum a
    {
        OFF(bd.a("worldeditcuife2", "distance.renderer.mode.off")), 
        SIMPLE(bd.a("worldeditcuife2", "distance.renderer.mode.simple")), 
        COORDINATE(bd.a("worldeditcuife2", "distance.renderer.mode.complex"));
        
        private String name;
        
        private a(final String name) {
            this.name = name;
        }
        
        public static a a() {
            return ch.b = ((ch.b.ordinal() < values().length - 1) ? values()[ch.b.ordinal() + 1] : values()[0]);
        }
        
        public String b() {
            return this.name;
        }
    }
}
