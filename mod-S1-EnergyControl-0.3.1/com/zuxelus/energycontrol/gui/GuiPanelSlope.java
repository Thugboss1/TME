// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.FMLClientHandler;
import java.io.IOException;
import com.zuxelus.energycontrol.network.NetworkHelper;
import com.zuxelus.energycontrol.tileentities.TileEntityAdvancedInfoPanel;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiBase;

@SideOnly(Side.CLIENT)
public class GuiPanelSlope extends GuiBase
{
    private GuiPanelBase parentGui;
    private TileEntityAdvancedInfoPanel panel;
    
    public GuiPanelSlope(final GuiPanelBase parentGui, final TileEntityAdvancedInfoPanel panel) {
        super("", 171, 94, "energycontrol:textures/gui/gui_slope.png");
        this.parentGui = parentGui;
        this.panel = panel;
    }
    
    protected void func_73864_a(int mouseX, int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        mouseX -= this.guiLeft;
        mouseY -= this.guiTop;
        if (mouseY >= 23 && mouseY <= 89) {
            int amount = (87 - mouseY + 2) / 4;
            int offset = 0;
            if (mouseX >= 21 && mouseX <= 34) {
                offset = 100;
                if (amount < 1) {
                    amount = 1;
                }
            }
            else if (mouseX >= 79 && mouseX <= 92) {
                offset = 200;
                if (amount < 0) {
                    amount = 0;
                }
            }
            else if (mouseX >= 137 && mouseX <= 150) {
                offset = 300;
                if (amount < 0) {
                    amount = 0;
                }
            }
            NetworkHelper.updateSeverTileEntity(this.panel.func_174877_v(), 10, offset + amount);
            this.panel.setValues(offset + amount);
        }
    }
    
    public void drawGuiContainerBackgroundLayer(final float partialTicks, final int mouseX, final int mouseY) {
        super.drawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
        final int textureHeight = 4 * (16 - this.panel.thickness);
        this.func_73729_b(this.guiLeft + 21, this.guiTop + 25, 172, 0, 14, textureHeight);
        this.func_73729_b(this.guiLeft + 79, this.guiTop + 25 + ((this.panel.rotateHor < 0) ? (32 + this.panel.rotateHor * 4 / 7) : 32), 186, 0, 14, Math.abs(this.panel.rotateHor * 4 / 7));
        this.func_73729_b(this.guiLeft + 137, this.guiTop + 25 + ((this.panel.rotateVert < 0) ? (32 + this.panel.rotateVert * 4 / 7) : 32), 186, 0, 14, Math.abs(this.panel.rotateVert * 4 / 7));
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            FMLClientHandler.instance().getClient().func_147108_a((GuiScreen)this.parentGui);
        }
        else {
            super.func_73869_a(typedChar, keyCode);
        }
    }
}
