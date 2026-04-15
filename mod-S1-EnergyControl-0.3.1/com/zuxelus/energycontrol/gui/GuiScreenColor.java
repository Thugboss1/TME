// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.client.FMLClientHandler;
import com.zuxelus.energycontrol.network.NetworkHelper;
import java.awt.Color;
import java.io.IOException;
import java.util.Iterator;
import net.minecraft.client.resources.I18n;
import com.zuxelus.zlib.gui.controls.GuiTextNumeric;
import java.util.ArrayList;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiBase;

@SideOnly(Side.CLIENT)
public class GuiScreenColor extends GuiBase
{
    private static final ResourceLocation PICKER;
    private GuiPanelBase parentGui;
    private int colorText;
    private int colorBack;
    private TileEntityInfoPanel panel;
    private ArrayList<GuiTextNumeric> fieldList;
    private ArrayList<GuiTextNumeric> fieldList2;
    protected GuiTextNumeric rText;
    protected GuiTextNumeric gText;
    protected GuiTextNumeric bText;
    private boolean isDarkPicker;
    protected GuiTextNumeric rText2;
    protected GuiTextNumeric gText2;
    protected GuiTextNumeric bText2;
    private boolean isDarkPicker2;
    int offset;
    
    public GuiScreenColor(final GuiPanelBase parentGui, final TileEntityInfoPanel panel) {
        super("", 234, 120, "energycontrol:textures/gui/gui_colors.png");
        this.fieldList = new ArrayList<GuiTextNumeric>();
        this.fieldList2 = new ArrayList<GuiTextNumeric>();
        this.parentGui = parentGui;
        this.panel = panel;
        this.colorBack = panel.getColorBackground();
        this.colorText = panel.getColorText();
        this.offset = 116;
    }
    
    @Override
    public void func_73866_w_() {
        super.func_73866_w_();
        this.fieldList.clear();
        (this.rText = new GuiTextNumeric(0, this.field_146289_q, 10, 18, 26, 12, 255)).func_146203_f(3);
        this.rText.func_146180_a(Integer.toString((this.colorText & 0xFF0000) >> 16));
        this.fieldList.add(this.rText);
        (this.gText = new GuiTextNumeric(0, this.field_146289_q, 46, 18, 26, 12, 255)).func_146203_f(3);
        this.gText.func_146180_a(Integer.toString((this.colorText & 0xFF00) >> 8));
        this.fieldList.add(this.gText);
        (this.bText = new GuiTextNumeric(0, this.field_146289_q, 82, 18, 26, 12, 255)).func_146203_f(3);
        this.bText.func_146180_a(Integer.toString(this.colorText & 0xFF));
        this.fieldList.add(this.bText);
        this.fieldList2.clear();
        (this.rText2 = new GuiTextNumeric(0, this.field_146289_q, 10 + this.offset, 18, 26, 12, 255)).func_146203_f(3);
        this.rText2.func_146180_a(Integer.toString((this.colorBack & 0xFF0000) >> 16));
        this.fieldList2.add(this.rText2);
        (this.gText2 = new GuiTextNumeric(0, this.field_146289_q, 46 + this.offset, 18, 26, 12, 255)).func_146203_f(3);
        this.gText2.func_146180_a(Integer.toString((this.colorBack & 0xFF00) >> 8));
        this.fieldList2.add(this.gText2);
        (this.bText2 = new GuiTextNumeric(0, this.field_146289_q, 82 + this.offset, 18, 26, 12, 255)).func_146203_f(3);
        this.bText2.func_146180_a(Integer.toString(this.colorBack & 0xFF));
        this.fieldList2.add(this.bText2);
    }
    
    @Override
    protected void drawGuiContainerForegroundLayer(final int mouseX, final int mouseY) {
        this.field_146289_q.func_78276_b(I18n.func_135052_a("msg.ec.ScreenColor", new Object[0]), 152, 6, this.colorBack);
        this.field_146289_q.func_78276_b(I18n.func_135052_a("msg.ec.TextColor", new Object[0]), 8, 6, this.colorText);
        for (final GuiTextNumeric text : this.fieldList) {
            text.func_146194_f();
        }
        for (final GuiTextNumeric text : this.fieldList2) {
            text.func_146194_f();
        }
    }
    
    @Override
    protected void drawGuiContainerBackgroundLayer(final float partialTicks, final int mouseX, final int mouseY) {
        super.drawGuiContainerBackgroundLayer(partialTicks, mouseX, mouseY);
        this.field_146297_k.func_110434_K().func_110577_a(GuiScreenColor.PICKER);
        func_146110_a(this.guiLeft + 20, this.guiTop + 34, this.isDarkPicker ? 80.0f : 0.0f, 0.0f, 80, 80, 160.0f, 80.0f);
        func_146110_a(this.guiLeft + 20 + this.offset, this.guiTop + 34, this.isDarkPicker2 ? 80.0f : 0.0f, 0.0f, 80, 80, 160.0f, 80.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.texture);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (mouseButton == 0) {
            for (final GuiTextNumeric text : this.fieldList) {
                text.func_146192_a(mouseX - this.guiLeft, mouseY - this.guiTop, mouseButton);
            }
            for (final GuiTextNumeric text : this.fieldList2) {
                text.func_146192_a(mouseX - this.guiLeft, mouseY - this.guiTop, mouseButton);
            }
            this.checkColorPicker(mouseX - this.guiLeft, mouseY - this.guiTop);
            this.checkColorPicker2(mouseX - this.guiLeft, mouseY - this.guiTop);
        }
    }
    
    private void checkColorPicker(final int mouseX, final int mouseY) {
        if (this.isInside(mouseX, mouseY, 10, 40, 8, 8)) {
            this.isDarkPicker = false;
            return;
        }
        if (this.isInside(mouseX, mouseY, 100, 40, 8, 8)) {
            this.isDarkPicker = true;
            return;
        }
        if (this.isInside(mouseX, mouseY, 20, 34, 80, 80)) {
            final int x = mouseX - 20 - 40;
            final int y = mouseY - 34 - 40;
            final float saturation = (float)Math.sqrt(x * x + y * y) / 36.0f;
            if (saturation > 1.0f) {
                return;
            }
            int hue = (int)((x == 0) ? 0L : Math.round(Math.toDegrees(Math.atan(Math.abs(y / x)))));
            if (x <= 0 && y >= 0) {
                hue = 180 - hue;
            }
            else if (x <= 0 && y <= 0) {
                hue += 180;
            }
            else if (x >= 0 && y <= 0) {
                hue = 360 - hue;
            }
            if (hue > 360) {
                hue = 359;
            }
            final Color c = this.isDarkPicker ? this.getColorFromHSV(hue, 1.0f, saturation) : this.getColorFromHSV(hue, saturation, 1.0f);
            this.setColorText(c);
            this.fieldList.get(0).func_146180_a(Integer.toString(c.getRed()));
            this.fieldList.get(1).func_146180_a(Integer.toString(c.getGreen()));
            this.fieldList.get(2).func_146180_a(Integer.toString(c.getBlue()));
        }
    }
    
    private void checkColorPicker2(final int mouseX, final int mouseY) {
        if (this.isInside(mouseX, mouseY, 10 + this.offset, 40, 8, 8)) {
            this.isDarkPicker2 = false;
            return;
        }
        if (this.isInside(mouseX, mouseY, 100 + this.offset, 40, 8, 8)) {
            this.isDarkPicker2 = true;
            return;
        }
        if (this.isInside(mouseX, mouseY, 20 + this.offset, 34, 80, 80)) {
            final int x = mouseX - 20 - 40 - this.offset;
            final int y = mouseY - 34 - 40;
            final float saturation = (float)Math.sqrt(x * x + y * y) / 36.0f;
            if (saturation > 1.0f) {
                return;
            }
            int hue = (int)((x == 0) ? 0L : Math.round(Math.toDegrees(Math.atan(Math.abs(y / x)))));
            if (x <= 0 && y >= 0) {
                hue = 180 - hue;
            }
            else if (x <= 0 && y <= 0) {
                hue += 180;
            }
            else if (x >= 0 && y <= 0) {
                hue = 360 - hue;
            }
            if (hue > 360) {
                hue = 359;
            }
            final Color c = this.isDarkPicker2 ? this.getColorFromHSV(hue, 1.0f, saturation) : this.getColorFromHSV(hue, saturation, 1.0f);
            this.setColorBackground(c);
            this.fieldList2.get(0).func_146180_a(Integer.toString(c.getRed()));
            this.fieldList2.get(1).func_146180_a(Integer.toString(c.getGreen()));
            this.fieldList2.get(2).func_146180_a(Integer.toString(c.getBlue()));
        }
    }
    
    private Color getColorFromHSV(final int hue, final float saturation, final float value) {
        final float c = saturation * value;
        final float x = c * (1.0f - Math.abs(hue / 60.0f % 2.0f - 1.0f));
        final float m = value - c;
        if (hue < 60) {
            return new Color(c + m, x + m, m);
        }
        if (hue < 120) {
            return new Color(x + m, c + m, m);
        }
        if (hue < 180) {
            return new Color(m, c + m, x + m);
        }
        if (hue < 240) {
            return new Color(m, x + m, c + m);
        }
        if (hue < 300) {
            return new Color(x + m, m, c + m);
        }
        return new Color(c + m, m, x + m);
    }
    
    private void setColorText(final Color c) {
        this.colorText = c.getRGB();
        NetworkHelper.updateSeverTileEntity(this.panel.func_174877_v(), 7, this.colorText);
        this.panel.setColorText(this.colorText);
    }
    
    private void setColorBackground(final Color c) {
        this.colorBack = c.getRGB();
        NetworkHelper.updateSeverTileEntity(this.panel.func_174877_v(), 6, this.colorBack);
        this.panel.setColorBackground(this.colorBack);
    }
    
    private int getScreenColor(final int mouseX, final int mouseY) {
        if (!this.isInside(mouseX, mouseY, 160, 23, 52, 46)) {
            return -1;
        }
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 5; ++j) {
                if (this.isInside(mouseX, mouseY, 160 + j * 14, 23 + i * 14, 8, 8)) {
                    return i * 4 + j;
                }
            }
        }
        return -1;
    }
    
    private boolean isInside(final int mouseX, final int mouseY, final int x, final int y, final int width, final int height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        for (final GuiTextNumeric text : this.fieldList) {
            text.func_146178_a();
        }
        for (final GuiTextNumeric text : this.fieldList2) {
            text.func_146178_a();
        }
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (keyCode == 1) {
            FMLClientHandler.instance().getClient().func_147108_a((GuiScreen)this.parentGui);
        }
        else if (keyCode == 15) {
            if (this.fieldList.get(0).func_146206_l()) {
                this.fieldList.get(0).func_146195_b(false);
                this.fieldList.get(1).func_146195_b(true);
            }
            else if (this.fieldList.get(1).func_146206_l()) {
                this.fieldList.get(1).func_146195_b(false);
                this.fieldList.get(2).func_146195_b(true);
            }
            else if (this.fieldList.get(2).func_146206_l()) {
                this.fieldList.get(2).func_146195_b(false);
                this.fieldList2.get(0).func_146195_b(true);
            }
            else if (this.fieldList2.get(0).func_146206_l()) {
                this.fieldList2.get(0).func_146195_b(false);
                this.fieldList2.get(1).func_146195_b(true);
            }
            else if (this.fieldList2.get(1).func_146206_l()) {
                this.fieldList2.get(1).func_146195_b(false);
                this.fieldList2.get(2).func_146195_b(true);
            }
            else if (this.fieldList2.get(2).func_146206_l()) {
                this.fieldList2.get(2).func_146195_b(false);
                this.fieldList.get(0).func_146195_b(true);
            }
        }
        else {
            for (final GuiTextNumeric text : this.fieldList) {
                final String value = text.func_146179_b();
                text.func_146201_a(typedChar, keyCode);
                if (!value.equals(text.func_146179_b())) {
                    final Color c = new Color(this.getColotInt(0), this.getColotInt(1), this.getColotInt(2));
                    this.setColorText(c);
                }
            }
            for (final GuiTextNumeric text : this.fieldList2) {
                final String value = text.func_146179_b();
                text.func_146201_a(typedChar, keyCode);
                if (!value.equals(text.func_146179_b())) {
                    final Color c = new Color(this.getColotInt2(0), this.getColotInt2(1), this.getColotInt2(2));
                    this.setColorBackground(c);
                }
            }
        }
    }
    
    private int getColotInt(final int id) {
        final String text = this.fieldList.get(id).func_146179_b();
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(text);
    }
    
    private int getColotInt2(final int id) {
        final String text = this.fieldList2.get(id).func_146179_b();
        if (text == null || text.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(text);
    }
    
    static {
        PICKER = new ResourceLocation("energycontrol:textures/gui/gui_color_picker.png");
    }
}
