// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl.smooth;

import com.zeitheron.hammercore.client.utils.RenderUtil;
import net.minecraft.util.math.MathHelper;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiBrewingStand;

public class GuiBrewingStandSmooth extends GuiBrewingStand
{
    private static final ResourceLocation BREWING_STAND_GUI_TEXTURE;
    private static final double[] BUBBLELENGTH;
    private final InventoryPlayer inv;
    private final IInventory bs;
    
    public GuiBrewingStandSmooth(final InventoryPlayer playerInv, final IInventory bs) {
        super(playerInv, bs);
        this.inv = playerInv;
        this.bs = bs;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.bindTexture("minecraft", "textures/gui/container/brewing_stand.png");
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        final int k = this.field_147013_v.func_174887_a_(1);
        final float l = MathHelper.func_76131_a(18 * k / 20.0f, 0.0f, 18.0f);
        if (l > 0.0f) {
            RenderUtil.drawTexturedModalRect(i + 60, j + 44, 176.0, 29.0, l, 4.0);
        }
        final int i2 = this.field_147013_v.func_174887_a_(0);
        if (i2 > 0) {
            float j2 = 28.0f * (1.0f - i2 / 400.0f);
            if (j2 > 0.0f) {
                RenderUtil.drawTexturedModalRect(i + 97, j + 16, 176.0, 0.0, 9.0, j2);
            }
            j2 = (float)GuiBrewingStandSmooth.BUBBLELENGTH[i2 / 2 % 7];
            if (j2 > 0.0f) {
                RenderUtil.drawTexturedModalRect(i + 63, j + 14 + 29 - j2, 185.0, 29.0f - j2, 12.0, j2);
            }
        }
    }
    
    static {
        BREWING_STAND_GUI_TEXTURE = new ResourceLocation("textures/gui/container/brewing_stand.png");
        BUBBLELENGTH = new double[] { 29.0, 24.0, 20.0, 16.0, 11.0, 6.0, 0.0 };
    }
}
