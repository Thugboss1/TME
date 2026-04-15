// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import com.zuxelus.energycontrol.network.NetworkHelper;
import java.util.List;
import java.util.Arrays;
import com.zuxelus.energycontrol.tileentities.TileEntityAFSU;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiButtonImage;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerAFSU;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiContainerBase;

@SideOnly(Side.CLIENT)
public class GuiAFSU extends GuiContainerBase
{
    private static final ResourceLocation TEXTURE;
    private ContainerAFSU container;
    
    public GuiAFSU(final ContainerAFSU container) {
        super(container, "tile.afsu.name", GuiAFSU.TEXTURE);
        this.container = container;
        this.field_147000_g = 196;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.func_189646_b((GuiButton)new GuiButtonImage(1, this.field_147003_i + 152, this.field_147009_r + 4, 20, 20, 176, 32, 20, GuiAFSU.TEXTURE));
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
        if (this.field_146292_n.get(0).func_146115_a()) {
            this.func_146283_a((List)Arrays.asList(I18n.func_135052_a("info.redstoneMode", new Object[0]), I18n.func_135052_a("info.redstoneMode" + ((TileEntityAFSU)this.container.te).getRedstoneMode(), new Object[0])), mouseX, mouseY);
        }
        if (mouseX >= this.field_147003_i + 51 && mouseY >= this.field_147009_r + 34 && mouseX < this.field_147003_i + 84 && mouseY < this.field_147009_r + 51) {
            this.func_146279_a(String.format("%.2f M/%d M EU", ((TileEntityAFSU)this.container.te).getEnergy() / 1000000.0, ((TileEntityAFSU)this.container.te).getCapacity() / 1000000), mouseX, mouseY);
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawCenteredText(this.name, this.field_146999_f, 6);
        this.drawLeftAlignedText(I18n.func_135052_a("ic2.EUStorage.gui.info.armor", new Object[0]), 8, this.field_147000_g - 126 + 3);
        this.drawLeftAlignedText(I18n.func_135052_a("ic2.EUStorage.gui.info.level", new Object[0]), 51, 20);
        final int e = (int)Math.min(((TileEntityAFSU)this.container.te).getEnergy(), ((TileEntityAFSU)this.container.te).getCapacity());
        this.drawLeftAlignedText(" " + e, 92, 35);
        this.drawLeftAlignedText("/" + ((TileEntityAFSU)this.container.te).getCapacity(), 90, 45);
        final String output = I18n.func_135052_a("ic2.EUStorage.gui.info.output", new Object[] { ((TileEntityAFSU)this.container.te).getOutput() });
        this.drawLeftAlignedText(output, 51, 60);
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        final int energyWidth = (int)(25.0 * ((TileEntityAFSU)this.container.te).getEnergy() / ((TileEntityAFSU)this.container.te).getCapacity());
        if (energyWidth > 0) {
            this.func_73729_b(this.field_147003_i + 55, this.field_147009_r + 34, 176, 14, energyWidth, 14);
        }
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 1) {
            byte mode = ((TileEntityAFSU)this.container.te).getRedstoneMode();
            ++mode;
            if (mode > 6) {
                mode = 0;
            }
            NetworkHelper.updateSeverTileEntity(((TileEntityAFSU)this.container.te).func_174877_v(), 1, mode);
            ((TileEntityAFSU)this.container.te).setRedstoneMode(mode);
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/gui/gui_afsu.png");
    }
}
