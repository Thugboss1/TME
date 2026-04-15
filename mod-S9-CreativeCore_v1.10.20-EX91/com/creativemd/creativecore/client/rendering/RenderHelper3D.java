// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.rendering;

import net.minecraft.util.EnumFacing;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class RenderHelper3D
{
    public static Minecraft mc;
    
    public static void renderBlock(final double x, final double y, final double z, final double width, final double height, final double length, final double rotateX, final double rotateY, final double rotateZ, final double red, final double green, final double blue, final double alpha) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179091_B();
        GlStateManager.func_179114_b((float)rotateX, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b((float)rotateY, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b((float)rotateZ, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179139_a(width, height, length);
        GlStateManager.func_179131_c((float)red, (float)green, (float)blue, (float)alpha);
        GlStateManager.func_187447_r(9);
        GlStateManager.func_187432_a(0.0f, 1.0f, 0.0f);
        GlStateManager.func_187435_e(-0.5f, 0.5f, 0.5f);
        GlStateManager.func_187435_e(0.5f, 0.5f, 0.5f);
        GlStateManager.func_187435_e(0.5f, 0.5f, -0.5f);
        GlStateManager.func_187435_e(-0.5f, 0.5f, -0.5f);
        GlStateManager.func_187437_J();
        GL11.glBegin(9);
        GlStateManager.func_187432_a(0.0f, 0.0f, 1.0f);
        GlStateManager.func_187435_e(0.5f, -0.5f, 0.5f);
        GlStateManager.func_187435_e(0.5f, 0.5f, 0.5f);
        GlStateManager.func_187435_e(-0.5f, 0.5f, 0.5f);
        GlStateManager.func_187435_e(-0.5f, -0.5f, 0.5f);
        GlStateManager.func_187437_J();
        GL11.glBegin(9);
        GlStateManager.func_187432_a(1.0f, 0.0f, 0.0f);
        GlStateManager.func_187435_e(0.5f, 0.5f, -0.5f);
        GlStateManager.func_187435_e(0.5f, 0.5f, 0.5f);
        GlStateManager.func_187435_e(0.5f, -0.5f, 0.5f);
        GlStateManager.func_187435_e(0.5f, -0.5f, -0.5f);
        GlStateManager.func_187437_J();
        GL11.glBegin(9);
        GlStateManager.func_187432_a(-1.0f, 0.0f, 0.0f);
        GlStateManager.func_187435_e(-0.5f, -0.5f, 0.5f);
        GlStateManager.func_187435_e(-0.5f, 0.5f, 0.5f);
        GlStateManager.func_187435_e(-0.5f, 0.5f, -0.5f);
        GlStateManager.func_187435_e(-0.5f, -0.5f, -0.5f);
        GlStateManager.func_187437_J();
        GL11.glBegin(9);
        GlStateManager.func_187432_a(0.0f, -1.0f, 0.0f);
        GlStateManager.func_187435_e(0.5f, -0.5f, 0.5f);
        GlStateManager.func_187435_e(-0.5f, -0.5f, 0.5f);
        GlStateManager.func_187435_e(-0.5f, -0.5f, -0.5f);
        GlStateManager.func_187435_e(0.5f, -0.5f, -0.5f);
        GlStateManager.func_187437_J();
        GL11.glBegin(9);
        GlStateManager.func_187432_a(0.0f, 0.0f, -1.0f);
        GlStateManager.func_187435_e(0.5f, 0.5f, -0.5f);
        GlStateManager.func_187435_e(0.5f, -0.5f, -0.5f);
        GlStateManager.func_187435_e(-0.5f, -0.5f, -0.5f);
        GlStateManager.func_187435_e(-0.5f, 0.5f, -0.5f);
        GlStateManager.func_187437_J();
        GlStateManager.func_179121_F();
    }
    
    public static void applyDirection(final EnumFacing direction) {
        int rotation = 0;
        switch (direction) {
            case EAST: {
                rotation = 0;
                break;
            }
            case NORTH: {
                rotation = 90;
                break;
            }
            case SOUTH: {
                rotation = 270;
                break;
            }
            case WEST: {
                rotation = 180;
                break;
            }
            case UP: {
                GL11.glRotated(90.0, 1.0, 0.0, 0.0);
                GL11.glRotated(-90.0, 0.0, 0.0, 1.0);
                break;
            }
            case DOWN: {
                GL11.glRotated(-90.0, 1.0, 0.0, 0.0);
                GL11.glRotated(-90.0, 0.0, 0.0, 1.0);
                break;
            }
        }
        GL11.glRotated((double)rotation, 0.0, 1.0, 0.0);
    }
    
    static {
        RenderHelper3D.mc = Minecraft.func_71410_x();
    }
}
