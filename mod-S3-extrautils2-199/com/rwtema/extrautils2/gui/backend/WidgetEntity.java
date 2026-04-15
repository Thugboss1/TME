// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.Minecraft;
import com.rwtema.extrautils2.utils.client.GLStateAttributes;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.EntityLivingBase;

public class WidgetEntity extends WidgetBase
{
    private final EntityLivingBase entityLivingBase;
    private final int scale;
    
    public WidgetEntity(final EntityLivingBase entityLivingBase, final int scale, final int x, final int y, final int w, final int h) {
        super(x, y, w, h);
        this.entityLivingBase = entityLivingBase;
        this.scale = scale;
    }
    
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        final GLStateAttributes states = GLStateAttributes.loadStates();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(DynamicContainer.texBackgroundBlack);
        gui.drawBasicBackground(guiLeft + this.getX(), guiTop + this.getY(), this.getW(), this.getH());
        final AxisAlignedBB bb = this.entityLivingBase.func_174813_aQ();
        final int h = (int)((bb.field_72337_e - bb.field_72338_b) * this.scale);
        final int posX = guiLeft + this.getX() + this.getW() / 2;
        final int posY = guiTop + this.getY() + this.getH() - (this.getH() - h) / 4;
        states.restore();
        final int i = gui.mouseX;
        final int j = gui.mouseY;
        final int v = (int)(this.scale * this.entityLivingBase.func_70047_e());
        GuiInventory.func_147046_a(posX, posY, this.scale, (float)(posX - i), (float)(posY - v - j), this.entityLivingBase);
        states.restore();
    }
}
