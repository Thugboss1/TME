// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib;

import org.lwjgl.input.Keyboard;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.color.BlockColors;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.Minecraft;

public final class Client$
{
    public static final Client$ MODULE$;
    
    static {
        new Client$();
    }
    
    public Minecraft minecraft() {
        return Minecraft.func_71410_x();
    }
    
    public FontRenderer fontRenderer() {
        return Minecraft.func_71410_x().field_71466_p;
    }
    
    public TextureManager renderEngine() {
        return Minecraft.func_71410_x().field_71446_o;
    }
    
    public WorldClient world() {
        return Minecraft.func_71410_x().field_71441_e;
    }
    
    public EntityPlayerSP player() {
        return Minecraft.func_71410_x().field_71439_g;
    }
    
    public TextureManager textureManager() {
        return Minecraft.func_71410_x().func_110434_K();
    }
    
    public TextureMap textureMapBlocks() {
        return Minecraft.func_71410_x().func_147117_R();
    }
    
    public BlockColors blockColors() {
        return Minecraft.func_71410_x().func_184125_al();
    }
    
    public ItemColors itemColors() {
        return Minecraft.func_71410_x().getItemColors();
    }
    
    public TextureAtlasSprite missingIcon() {
        return this.textureMapBlocks().func_110572_b("missingno");
    }
    
    public boolean shiftDown() {
        return Keyboard.isKeyDown(42) || Keyboard.isKeyDown(54);
    }
    
    private Client$() {
        MODULE$ = this;
    }
}
