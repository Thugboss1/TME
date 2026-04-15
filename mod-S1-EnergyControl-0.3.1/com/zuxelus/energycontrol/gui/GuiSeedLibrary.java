// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import java.io.IOException;
import java.util.Iterator;
import org.lwjgl.opengl.GL11;
import com.zuxelus.energycontrol.utils.SeedLibraryFilter;
import net.minecraft.client.resources.I18n;
import com.zuxelus.energycontrol.network.NetworkHelper;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.Container;
import com.zuxelus.zlib.gui.controls.GuiButtonGeneral;
import net.minecraft.client.gui.GuiButton;
import com.zuxelus.energycontrol.containers.ContainerSeedLibrary;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiSeedLibrary extends GuiContainer
{
    private static final ResourceLocation TEXTURE;
    public static final String BLACK = "§0";
    public static final String DARK_BLUE = "§1";
    public static final String DARK_GREEN = "§2";
    public static final String DARK_AQUA = "§3";
    public static final String DARK_RED = "§4";
    public static final String DARK_PURPLE = "§5";
    public static final String GOLD = "§6";
    public static final String GRAY = "§7";
    public static final String DARK_GRAY = "§8";
    public static final String BLUE = "§9";
    public static final String GREEN = "§A";
    public static final String AQUA = "§B";
    public static final String RED = "§C";
    public static final String LIGHT_PURPLE = "§D";
    public static final String YELLOW = "§E";
    public static final String WHITE = "§F";
    private ContainerSeedLibrary container;
    public int lastMouseX;
    public int lastMouseY;
    String tooltip;
    private boolean rightClick;
    private GuiButton rightSelect;
    public static final int BORDER = 4;
    public int main_width;
    public int main_height;
    public int left;
    public int top;
    public int center;
    public int middle;
    public int right;
    public int bottom;
    public int sliders_x;
    public int sliders_y;
    public int sliders_spacing;
    public int current_slider;
    public int drag_start_x;
    public int drag_start_value;
    public GuiButtonGeneral unk_type_button;
    public GuiButtonGeneral unk_ggr_button;
    
    public GuiSeedLibrary(final ContainerSeedLibrary container) {
        super((Container)container);
        this.lastMouseX = -1;
        this.lastMouseY = -1;
        this.current_slider = -1;
        this.container = container;
        this.field_147000_g = 222;
        this.main_width = this.field_146999_f - 8;
        this.main_height = this.field_147000_g - 96 - 8 - 36;
        this.left = 4;
        this.top = 4;
        this.center = this.left + this.main_width / 2;
        this.middle = this.top + this.main_height / 2;
        this.right = this.left + this.main_width;
        this.bottom = this.top + this.main_height;
        this.sliders_x = this.center + this.main_width / 4 - 31;
        this.sliders_y = this.top + 2 + 9 - 1;
        this.sliders_spacing = 20;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        final GuiButtonGeneral importButton = new GuiButtonGeneral(0, this.field_147003_i + 132, this.field_147009_r + 88, 18, 20, GuiSeedLibrary.TEXTURE, 176, 0, 21);
        importButton.tooltip = "Import seeds";
        this.func_189646_b((GuiButton)importButton);
        final GuiButtonGeneral exportButton = new GuiButtonGeneral(1, this.field_147003_i + 151, this.field_147009_r + 88, 18, 20, GuiSeedLibrary.TEXTURE, 176, 42, 21);
        exportButton.tooltip = "Export seeds";
        this.func_189646_b((GuiButton)exportButton);
        this.func_189646_b((GuiButton)(this.unk_type_button = new GuiButtonGeneral(2, this.field_147003_i + this.left + this.main_width / 8 - 9, this.field_147009_r + this.middle + 20, 18, 20, GuiSeedLibrary.TEXTURE, 176, 84, 21)));
        this.func_189646_b((GuiButton)(this.unk_ggr_button = new GuiButtonGeneral(3, this.field_147003_i + this.left + this.main_width * 3 / 8 - 9, this.field_147009_r + this.middle + 20, 18, 20, GuiSeedLibrary.TEXTURE, 176, 84, 21)));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146284_a(final GuiButton button) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", 1);
        tag.func_74768_a("button", button.field_146127_k);
        tag.func_74757_a("click", this.rightClick);
        NetworkHelper.updateSeverTileEntity(((TileEntitySeedLibrary)this.container.te).func_174877_v(), tag);
    }
    
    public void drawCenteredString(final String s, final int x, final int y, final int color) {
        this.field_146289_q.func_78276_b(s, x - this.field_146289_q.func_78256_a(s) / 2, y, color);
    }
    
    public void drawRightString(final String s, final int x, final int y, final int color) {
        this.field_146289_q.func_78276_b(s, x - this.field_146289_q.func_78256_a(s), y, color);
    }
    
    public void draw3DRect(final int left, final int top, final int right, final int bottom) {
        func_73734_a(left, top, right, bottom, -13158601);
        func_73734_a(left + 1, top + 1, right, bottom, -1);
        func_73734_a(left + 1, top + 1, right - 1, bottom - 1, -3750202);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final SeedLibraryFilter filter = ((TileEntitySeedLibrary)this.container.te).getGUIFilter();
        this.drawCenteredString("Seed Type", this.left + this.main_width / 4, this.top + 2, 4210752);
        this.drawCenteredString(I18n.func_135052_a(filter.getCropName(), new Object[0]), this.left + this.main_width / 4, this.top + 2 + 8 + 1 + 18 + 2, 4210752);
        String count;
        if (((TileEntitySeedLibrary)this.container.te).seeds_available >= 65535) {
            count = "MANY";
        }
        else {
            count = ((TileEntitySeedLibrary)this.container.te).seeds_available + "";
        }
        this.drawCenteredString(count, 108, 90, 4210752);
        this.drawCenteredString("Seeds", 108, 99, 4210752);
        this.drawCenteredString("Missing info", this.left + this.main_width / 4, this.middle + 2, 4210752);
        this.drawCenteredString("Type", this.left + this.main_width / 8, this.middle + 11, 4210752);
        this.drawCenteredString("GGR", this.left + this.main_width * 3 / 8, this.middle + 11, 4210752);
        if (filter.unknown_type == 0) {
            this.unk_type_button.setTextureTop(168);
            this.unk_type_button.tooltip = "Seeds with unknown type §Cexcluded";
        }
        else if (filter.unknown_type == 1) {
            this.unk_type_button.setTextureTop(84);
            this.unk_type_button.tooltip = "Seeds with unknown type included";
        }
        else {
            this.unk_type_button.setTextureTop(126);
            this.unk_type_button.tooltip = "Seeds with unknown type §Aonly";
        }
        if (filter.unknown_ggr == 0) {
            this.unk_ggr_button.setTextureTop(168);
            this.unk_ggr_button.tooltip = "Seeds with unknown GGR §Cexcluded";
        }
        else if (filter.unknown_ggr == 1) {
            this.unk_ggr_button.setTextureTop(84);
            this.unk_ggr_button.tooltip = "Seeds with unknown GGR included";
        }
        else {
            this.unk_ggr_button.setTextureTop(126);
            this.unk_ggr_button.tooltip = "Seeds with unknown GGR §Aonly";
        }
        if (!((TileEntitySeedLibrary)this.container.te).getActive()) {
            func_73734_a(this.left, this.top, this.right, this.bottom + 22, -16777216);
            this.drawCenteredString("Out of power.", this.center, this.middle - 3, 4210752);
            this.drawCenteredString("Connect to LV power", this.center, this.middle + 6, 4210752);
            this.drawCenteredString("or insert a battery.", this.center, this.middle + 15, 4210752);
            this.field_146297_k.field_71446_o.func_110577_a(GuiSeedLibrary.TEXTURE);
            this.func_73729_b(this.left + 5, this.bottom + 2, 178, 44, 14, 16);
            this.field_146289_q.func_78276_b("Battery slot", this.left + 23, this.bottom + 5, 4210752);
        }
        this.field_146289_q.func_78276_b("Inventory", 8, this.field_147000_g - 96 + 4, 4210752);
        if (this.lastMouseX != mouseX || this.lastMouseY != mouseY) {
            this.onMouseMoved(mouseX, mouseY);
        }
        if (this.tooltip != null && this.tooltip.length() > 0) {
            this.func_146279_a(this.tooltip, mouseX - this.field_147003_i, mouseY - this.field_147009_r);
        }
        super.func_146979_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        this.field_146297_k.field_71446_o.func_110577_a(GuiSeedLibrary.TEXTURE);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glPushMatrix();
        GL11.glTranslatef((float)this.field_147003_i, (float)this.field_147009_r, 0.0f);
        this.func_73729_b(0, 0, 0, 0, this.field_146999_f, this.field_147000_g);
        this.func_73729_b(this.left + this.main_width / 4 - 9, this.top + 11, 194, 0, 18, 18);
        final SeedLibraryFilter filter = ((TileEntitySeedLibrary)this.container.te).getGUIFilter();
        this.drawSlider(0, filter.min_growth, filter.max_growth);
        this.drawSlider(1, filter.min_gain, filter.max_gain);
        this.drawSlider(2, filter.min_resistance, filter.max_resistance);
        this.drawSlider(3, filter.min_total / 3, filter.max_total / 3);
        GL11.glPopMatrix();
    }
    
    private void drawSlider(final int index, final int min, final int max) {
        final int pre_size = min * 2;
        final int in_size = (max - min) * 2 + 1;
        final int post_size = (31 - max) * 2;
        final int x = this.sliders_x;
        final int y = this.sliders_y + 1 + this.sliders_spacing * index;
        GL11.glColor4f(0.0f, 0.0f, 0.0f, 1.0f);
        this.func_73729_b(x, y, 0, 224, pre_size, 7);
        GL11.glColor4f(0.0f, 0.5f, 0.0f, 1.0f);
        this.func_73729_b(x + pre_size, y, pre_size, 224, in_size, 7);
        GL11.glColor4f(0.0f, 0.0f, 0.0f, 1.0f);
        this.func_73729_b(x + pre_size + in_size, y, pre_size + in_size, 224, post_size, 7);
        GL11.glColor4f(0.0f, 0.5f, 0.0f, 1.0f);
        this.func_73729_b(x + pre_size - 2, y - 1, 0, 232, 3, 9);
        this.func_73729_b(x + pre_size + in_size - 1, y - 1, 3, 232, 3, 9);
        GL11.glColor4f(0.0f, 0.5f, 0.0f, 0.25f);
        this.func_73729_b(x + pre_size - 2, y - 1, 6, 232, 3, 9);
        this.func_73729_b(x + pre_size + in_size - 1, y - 1, 9, 232, 3, 9);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        super.func_73864_a(mouseX, mouseY, mouseButton);
        if (!((TileEntitySeedLibrary)this.container.te).getActive()) {
            this.current_slider = -1;
            return;
        }
        if (mouseButton == 1) {
            this.rightClick = true;
            for (final GuiButton guibutton : this.field_146292_n) {
                if (guibutton.field_146127_k >= 4) {
                    if (guibutton.field_146127_k > 9) {
                        continue;
                    }
                    if (!guibutton.func_146116_c(this.field_146297_k, mouseX, mouseY)) {
                        continue;
                    }
                    this.func_146284_a(this.rightSelect = guibutton);
                }
            }
            this.rightClick = false;
        }
        if (mouseButton == 0) {
            this.current_slider = this.getSliderAt(mouseX, mouseY);
            if (this.current_slider != -1) {
                this.drag_start_x = mouseX;
                this.drag_start_value = ((TileEntitySeedLibrary)this.container.te).getSliderValue(this.current_slider);
            }
        }
    }
    
    public int getSliderAt(int x, int y) {
        x -= this.field_147003_i;
        y -= this.field_147009_r;
        if (x < this.sliders_x - 2 || y < this.sliders_y) {
            return -1;
        }
        x -= this.sliders_x;
        y -= this.sliders_y;
        final int bar = y / this.sliders_spacing;
        final int remainder = y % this.sliders_spacing;
        if (bar > 3 || remainder >= 10) {
            return -1;
        }
        final int min = ((TileEntitySeedLibrary)this.container.te).getSliderValue(bar * 2);
        final int max = ((TileEntitySeedLibrary)this.container.te).getSliderValue(bar * 2 + 1);
        if (x < min * 2 - 2) {
            return -1;
        }
        if (x <= min * 2) {
            return bar * 2;
        }
        if (x < max * 2) {
            return -1;
        }
        if (x <= max * 2 + 2) {
            return bar * 2 + 1;
        }
        return -1;
    }
    
    public String getSliderName(final int slider) {
        final int bar = slider / 2;
        final int arrow = slider % 2;
        String name;
        if (arrow == 0) {
            name = "Minimum ";
        }
        else {
            name = "Maximum ";
        }
        if (bar == 0) {
            name += "§2Growth";
        }
        else if (bar == 1) {
            name += "§6Gain";
        }
        else if (bar == 2) {
            name += "§BResistance";
        }
        else {
            name += "§ETotal";
        }
        return name;
    }
    
    private void setSliderValue(final int slider, final int value) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", 2);
        tag.func_74768_a("slider", slider);
        tag.func_74768_a("value", value);
        NetworkHelper.updateSeverTileEntity(((TileEntitySeedLibrary)this.container.te).func_174877_v(), tag);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        if (this.rightSelect != null && state == 1) {
            this.rightSelect.func_146118_a(mouseX, mouseY);
            this.rightSelect = null;
        }
        if (!((TileEntitySeedLibrary)this.container.te).getActive()) {
            this.current_slider = -1;
            return;
        }
        if (state == 0 && this.current_slider != -1) {
            this.current_slider = -1;
        }
    }
    
    private void onMouseMoved(final int newX, final int newY) {
        this.tooltip = this.getTooltip(newX, newY);
        if (this.current_slider == -1) {
            return;
        }
        int value = this.drag_start_value + (newX - this.drag_start_x) / 2;
        if (value < 0) {
            value = 0;
        }
        if (value > 31) {
            value = 31;
        }
        final int bar = this.current_slider / 2;
        final int min = ((TileEntitySeedLibrary)this.container.te).getSliderValue(bar * 2);
        final int max = ((TileEntitySeedLibrary)this.container.te).getSliderValue(bar * 2 + 1);
        final boolean is_max = this.current_slider % 2 == 1;
        if (is_max && min > value) {
            value = min;
        }
        else if (!is_max && max < value) {
            value = max;
        }
        if (((TileEntitySeedLibrary)this.container.te).getSliderValue(this.current_slider) != value) {
            this.setSliderValue(this.current_slider, value);
        }
    }
    
    private String getTooltip(final int x, final int y) {
        int slider = this.current_slider;
        if (slider == -1) {
            slider = this.getSliderAt(x, y);
        }
        if (slider != -1) {
            int value = ((TileEntitySeedLibrary)this.container.te).getSliderValue(slider);
            if (slider > 5) {
                value *= 3;
            }
            return this.getSliderName(slider) + "§F" + ": " + value;
        }
        for (final Object control : this.field_146292_n) {
            if (control instanceof GuiButtonGeneral) {
                final String tooltip = ((GuiButtonGeneral)control).getActiveTooltip(x, y);
                if (tooltip != null) {
                    return tooltip;
                }
                continue;
            }
        }
        return null;
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_seed_library.png");
    }
}
