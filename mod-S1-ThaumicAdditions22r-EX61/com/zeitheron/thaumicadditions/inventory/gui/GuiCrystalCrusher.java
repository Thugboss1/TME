// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.gui;

import com.zeitheron.hammercore.client.utils.RenderUtil;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import com.zeitheron.hammercore.client.gui.GuiWidgets;
import java.util.Iterator;
import net.minecraft.inventory.Slot;
import com.zeitheron.hammercore.client.utils.texture.gui.GuiTexBakery;
import net.minecraft.inventory.Container;
import com.zeitheron.thaumicadditions.inventory.container.ContainerCrystalCrusher;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.hammercore.client.utils.texture.gui.DynGuiTex;
import com.zeitheron.thaumicadditions.tiles.TileCrystalCrusher;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiCrystalCrusher extends GuiContainer
{
    public TileCrystalCrusher t;
    DynGuiTex tex;
    
    public GuiCrystalCrusher(final EntityPlayer player, final TileCrystalCrusher t) {
        super((Container)new ContainerCrystalCrusher(player, t));
        this.t = t;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final GuiTexBakery b = GuiTexBakery.start();
        b.body(0, 0, this.field_146999_f, this.field_147000_g);
        for (final Slot slot : this.field_147002_h.field_75151_b) {
            b.slot(slot.field_75223_e - 1, slot.field_75221_f - 1);
        }
        this.tex = b.bake();
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.tex.render(this.field_147003_i, this.field_147009_r);
        GuiWidgets.drawFurnaceArrow((float)(this.field_147003_i + 76), (float)(this.field_147009_r + 32), (double)(this.t.craftTime / 100.0f));
        final int rgb = GuiTheme.current().slotColor;
        UtilsFX.bindTexture("thaumadditions", "textures/slots/crystal.png");
        GL11.glPushMatrix();
        GL11.glTranslatef((float)(this.field_147003_i + 62 - 18), (float)(this.field_147009_r + 32), 0.0f);
        GL11.glScalef(0.0625f, 0.0625f, 1.0f);
        GL11.glColor4f(ColorHelper.getRed(rgb), ColorHelper.getGreen(rgb), ColorHelper.getBlue(rgb), 1.0f);
        RenderUtil.drawTexturedModalRect(0.0, 0.0, 0.0, 0.0, 256.0, 256.0);
        GL11.glPopMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.func_146276_q_();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
}
