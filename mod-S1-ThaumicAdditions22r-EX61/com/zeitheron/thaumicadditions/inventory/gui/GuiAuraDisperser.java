// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.inventory.Container;
import com.zeitheron.thaumicadditions.inventory.container.ContainerAuraDisperser;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;
import com.zeitheron.thaumicadditions.api.utils.IChangeListener;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiAuraDisperser extends GuiContainer implements IChangeListener
{
    TileAuraDisperser t;
    public int hit;
    public int prevHit;
    
    public GuiAuraDisperser(final EntityPlayer player, final TileAuraDisperser t) {
        super((Container)new ContainerAuraDisperser(player, t));
        this.t = t;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.t.listeners.addListener(this);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        UtilsFX.bindTexture("thaumadditions", "textures/gui/aura_disperser.png");
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final float progress = this.t.tickTimer / (float)(this.t.secondsPerSalt * 20);
        if (this.t.aspects != null) {
            int rgb = AspectUtil.getColor(this.t.aspects, true);
            final int red = ColorHelper.interpolate(rgb, 16711680, 0.5f);
            final float hit = this.prevHit + (this.hit - this.prevHit) * partialTicks;
            if (hit > 6.0f) {
                rgb = ColorHelper.interpolate(rgb, red, 1.0f - (hit - 6.0f) / 2.0f);
            }
            else if (hit > 0.0f) {
                rgb = ColorHelper.interpolate(rgb, red, hit / 6.0f);
            }
            final float r = ColorHelper.getRed(rgb);
            final float g = ColorHelper.getGreen(rgb);
            final float b = ColorHelper.getBlue(rgb);
            GL11.glColor4f(r, g, b, 1.0f);
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 38), (double)(this.field_147009_r + 13 + 50 - 50.0f * progress), 176.0, 0.0, 8.0, (double)(50.0f * progress));
            RenderUtil.drawTexturedModalRect((double)(this.field_147003_i + 38), (double)(this.field_147009_r + 13 + 50 - 50.0f * progress), 248.0, (double)((this.t.ticksExisted + partialTicks) % 256.0f), 8.0, (double)(50.0f * progress));
        }
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_73729_b(this.field_147003_i + 35, this.field_147009_r + 7, 190, 0, 15, 62);
    }
    
    public void update(final int id) {
        if (id == 11 && this.hit == 0) {
            final int n = 8;
            this.hit = n;
            this.prevHit = n;
        }
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.prevHit = this.hit;
        if (this.hit > 0) {
            --this.hit;
        }
    }
    
    public boolean valid() {
        return Minecraft.func_71410_x().field_71462_r == this;
    }
}
