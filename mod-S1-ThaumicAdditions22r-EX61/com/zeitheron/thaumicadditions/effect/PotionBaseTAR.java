// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.effect;

import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;

public class PotionBaseTAR extends Potion
{
    public int tx;
    public int ty;
    
    public PotionBaseTAR(final boolean bad, final int color, final String name, final int tx, final int ty) {
        super(bad, color);
        this.tx = tx;
        this.ty = ty;
        this.func_76390_b("potion.thaumadditions:" + name);
        this.setRegistryName("thaumadditions", name);
    }
    
    public String getTex() {
        final int x = this.tx / 14;
        final int y = this.ty / 14;
        return "textures/gui/potion_sheets/" + x + "_" + y + ".png";
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUDEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc, final float alpha) {
        this.render(x - 3, y - 3, effect, mc, alpha);
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc) {
        this.render(x, y, effect, mc, 1.0f);
    }
    
    @SideOnly(Side.CLIENT)
    protected void render(final int x, final int y, final PotionEffect effect, final Minecraft mc, final float alpha) {
        drawPotionIcon(this.tx / 8, this.ty / 8, this.tx % 8 * 18, this.ty % 8 * 18, x, y, 32, 32);
    }
    
    @SideOnly(Side.CLIENT)
    private static void drawPotionIcon(final int sx, final int sy, final int tx, final int ty, final int x, final int y, final int width, final int height) {
        UtilsFX.bindTexture("thaumadditions", "textures/gui/potion_sheets/" + sx + "_" + sy + ".png");
        GL11.glPushMatrix();
        GL11.glTranslatef((float)(x + 6), (float)(y + 6), 0.0f);
        GL11.glScalef(18.0f / width, 18.0f / height, 1.0f);
        RenderUtil.drawTexturedModalRect(0.0, 0.0, (double)tx, (double)ty, (double)width, (double)height);
        GL11.glPopMatrix();
    }
}
