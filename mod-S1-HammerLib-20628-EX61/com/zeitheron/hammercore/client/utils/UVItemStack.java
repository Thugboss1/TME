// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class UVItemStack extends UV
{
    public final ItemStack icon;
    
    public UVItemStack(final ItemStack icon) {
        super(TextureMap.field_110575_b, 0.0, 0.0, 16.0, 16.0);
        this.icon = icon;
    }
    
    @Override
    public void render(final double x, final double y) {
        GLRenderState.BLEND.captureState();
        GLRenderState.BLEND.on();
        GL11.glPushMatrix();
        GL11.glTranslated(x, y, 0.0);
        Minecraft.func_71410_x().func_175599_af().func_180450_b(this.icon, 0, 0);
        GL11.glPopMatrix();
        GLRenderState.BLEND.reset();
    }
    
    @Override
    public String toString() {
        return this.getClass().getName() + "@[item=" + this.icon + ",width=" + this.width + ",height=" + this.height + "]";
    }
}
