// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import com.zuxelus.energycontrol.network.NetworkHelper;
import com.zuxelus.energycontrol.tileentities.TileEntityAverageCounter;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerAverageCounter;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiContainerBase;

@SideOnly(Side.CLIENT)
public class GuiAverageCounter extends GuiContainerBase
{
    private static final ResourceLocation TEXTURE;
    private ContainerAverageCounter container;
    
    public GuiAverageCounter(final ContainerAverageCounter container) {
        super(container, "tile.average_counter.name", GuiAverageCounter.TEXTURE);
        this.container = container;
    }
    
    private void initControls() {
        this.field_146292_n.clear();
        this.func_189646_b(new GuiButton(1, this.field_147003_i + 35, this.field_147009_r + 42, 30, 20, "1"));
        this.func_189646_b(new GuiButton(2, this.field_147003_i + 35 + 30, this.field_147009_r + 42, 30, 20, "3"));
        this.func_189646_b(new GuiButton(3, this.field_147003_i + 35 + 60, this.field_147009_r + 42, 30, 20, "5"));
        this.func_189646_b(new GuiButton(4, this.field_147003_i + 35 + 90, this.field_147009_r + 42, 30, 20, "10"));
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.initControls();
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawCenteredText(this.name, this.field_146999_f, 6);
        this.drawLeftAlignedText(I18n.func_135052_a("container.inventory", new Object[0]), 8, this.field_147000_g - 96 + 2);
        this.drawCenteredText(I18n.func_135052_a("msg.ec.InfoPanelOutput", new Object[] { ((TileEntityAverageCounter)this.container.te).getClientAverage() }), this.field_146999_f, 22);
        this.drawCenteredText(I18n.func_135052_a("msg.ec.AverageCounterPeriod", new Object[] { ((TileEntityAverageCounter)this.container.te).period }), this.field_146999_f, 32);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.initControls();
    }
    
    protected void func_146284_a(final GuiButton guiButton) {
        int event = 0;
        switch (guiButton.field_146127_k) {
            case 1: {
                event = 1;
                break;
            }
            case 2: {
                event = 3;
                break;
            }
            case 3: {
                event = 5;
                break;
            }
            case 4: {
                event = 10;
                break;
            }
        }
        NetworkHelper.updateSeverTileEntity(((TileEntityAverageCounter)this.container.te).func_174877_v(), 1, event);
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_energy_counter.png");
    }
}
