// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.RenderItem;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.Minecraft;

public class ClientUtils
{
    public static Minecraft getMinecraft() {
        return Minecraft.func_71410_x();
    }
    
    public static TextureManager getTextureManager() {
        return getMinecraft().func_110434_K();
    }
    
    public static FontRenderer getFontRenderer() {
        return getMinecraft().field_71466_p;
    }
    
    public static EntityPlayer getPlayer() {
        return (EntityPlayer)getMinecraft().field_71439_g;
    }
    
    public static World getWorld() {
        return (World)getMinecraft().field_71441_e;
    }
    
    public static BlockRendererDispatcher getBlockRenderer() {
        return getMinecraft().func_175602_ab();
    }
    
    public static RenderItem getItemRenderer() {
        return getMinecraft().func_175599_af();
    }
    
    public static float getPartialTicks() {
        return getMinecraft().func_184121_ak();
    }
    
    public static void closeScreen() {
        getPlayer().func_71053_j();
    }
    
    public static void queueTask(final Runnable task) {
        getMinecraft().func_152344_a(task);
    }
    
    public static String translate(final String translationKey, final Object... args) {
        return I18n.func_135052_a(translationKey, args);
    }
    
    public static void displayScreen(final GuiScreen screen) {
        getMinecraft().func_147108_a(screen);
    }
}
