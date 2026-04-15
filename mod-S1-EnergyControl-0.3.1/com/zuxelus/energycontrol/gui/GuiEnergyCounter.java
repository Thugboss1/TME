// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import com.zuxelus.energycontrol.network.NetworkHelper;
import com.zuxelus.energycontrol.tileentities.TileEntityEnergyCounter;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerEnergyCounter;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiContainerBase;

@SideOnly(Side.CLIENT)
public class GuiEnergyCounter extends GuiContainerBase
{
    private static final ResourceLocation TEXTURE;
    private ContainerEnergyCounter container;
    
    public GuiEnergyCounter(final ContainerEnergyCounter container) {
        super(container, "tile.energy_counter.name", GuiEnergyCounter.TEXTURE);
        this.container = container;
    }
    
    private void initControls() {
        this.field_146292_n.clear();
        this.func_189646_b(new GuiButton(0, this.field_147003_i + 35, this.field_147009_r + 42, 127, 20, I18n.func_135052_a("msg.ec.Reset", new Object[0])));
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
        this.drawCenteredText(I18n.func_135052_a("%s", new Object[] { ((TileEntityEnergyCounter)this.container.te).counter }), this.field_146999_f, 22);
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        this.initControls();
    }
    
    protected void func_146284_a(final GuiButton guiButton) {
        if (guiButton.field_146127_k == 0) {
            NetworkHelper.updateSeverTileEntity(((TileEntityEnergyCounter)this.container.te).func_174877_v(), 1, 0);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_energy_counter.png");
    }
}
