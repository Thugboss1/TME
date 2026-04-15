// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl.smooth;

import com.zeitheron.hammercore.client.gui.GuiWidgets;
import net.minecraft.tileentity.TileEntityFurnace;
import com.zeitheron.hammercore.client.utils.RenderUtil;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.utils.color.ColorHelper;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.gui.inventory.GuiFurnace;

public class GuiFurnaceSmooth extends GuiFurnace
{
    private static final ResourceLocation FURNACE_GUI_TEXTURE;
    private final InventoryPlayer inv;
    private final IInventory furn;
    
    public GuiFurnaceSmooth(final InventoryPlayer playerInv, final IInventory furnaceInv) {
        super(playerInv, furnaceInv);
        this.inv = playerInv;
        this.furn = furnaceInv;
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final String s = this.field_147086_v.func_145748_c_().func_150260_c();
        this.field_146289_q.func_78276_b(s, this.field_146999_f / 2 - this.field_146289_q.func_78256_a(s) / 2, 6, GuiTheme.current().textShadeColor);
        this.field_146289_q.func_78276_b(this.field_175383_v.func_145748_c_().func_150260_c(), 8, this.field_147000_g - 96 + 2, GuiTheme.current().textShadeColor);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.bindTexture("minecraft", "textures/gui/container/furnace.png");
        final int i = (this.field_146294_l - this.field_146999_f) / 2;
        final int j = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(i, j, 0, 0, this.field_146999_f, this.field_147000_g);
        UtilsFX.bindTexture("textures/gui/def_widgets.png");
        final int col = GuiTheme.current().slotColor;
        GL11.glColor4f(ColorHelper.getRed(col), ColorHelper.getGreen(col), ColorHelper.getBlue(col), 1.0f);
        RenderUtil.drawTexturedModalRect(this.field_147003_i + 57, this.field_147009_r + 37, 43.0, 0.0, 13.0, 13.0);
        if (TileEntityFurnace.func_174903_a(this.furn)) {
            final double k = this.burnLeftScaled(13.0);
            RenderUtil.drawTexturedModalRect(this.field_147003_i + 57, this.field_147009_r + 36, 14.0, 0.0, 14.0, 14.0);
            GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
            RenderUtil.drawTexturedModalRect(this.field_147003_i + 56, this.field_147009_r + 37 + 12 - k, 0.0, 12.0 - k, 14.0, k + 1.0);
        }
        GuiWidgets.drawFurnaceArrow((float)(this.field_147003_i + 81), (float)(this.field_147009_r + 34), this.cookProgressScaled(1.0));
    }
    
    private double cookProgressScaled(final double pixels) {
        final double i = this.furn.func_174887_a_(2);
        final double j = this.furn.func_174887_a_(3);
        return (j != 0.0 && i != 0.0) ? (i * pixels / j) : 0.0;
    }
    
    private double burnLeftScaled(final double pixels) {
        double i = this.furn.func_174887_a_(1);
        if (i == 0.0) {
            i = 200.0;
        }
        return this.furn.func_174887_a_(0) * pixels / i;
    }
    
    static {
        FURNACE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/furnace.png");
    }
}
