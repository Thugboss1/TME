// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.client.gui;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import flaxbeard.immersivepetroleum.common.gui.ContainerDistillationTower;
import net.minecraft.entity.player.InventoryPlayer;
import flaxbeard.immersivepetroleum.common.blocks.metal.TileEntityDistillationTower;
import net.minecraft.client.gui.inventory.GuiContainer;

public class GuiDistillationTower extends GuiContainer
{
    TileEntityDistillationTower tile;
    
    public GuiDistillationTower(final InventoryPlayer inventoryPlayer, final TileEntityDistillationTower tile) {
        super((Container)new ContainerDistillationTower(inventoryPlayer, tile));
        this.tile = tile;
    }
    
    public void func_73863_a(final int mx, final int my, final float partial) {
        this.func_146276_q_();
        super.func_73863_a(mx, my, partial);
        this.func_191948_b(mx, my);
        final ArrayList<String> tooltip = new ArrayList<String>();
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[0], this.field_147003_i + 62, this.field_147009_r + 21, 16, 47, 177, 31, 20, 51, mx, my, "immersivepetroleum:textures/gui/distillation.png", (ArrayList)tooltip);
        if (mx >= this.field_147003_i + 112 && mx <= this.field_147003_i + 112 + 16 && my >= this.field_147009_r + 21 && my <= this.field_147009_r + 21 + 47) {
            final float capacity = (float)this.tile.tanks[1].getCapacity();
            int yy = this.field_147009_r + 21 + 47;
            if (this.tile.tanks[1].getFluidTypes() == 0) {
                tooltip.add(I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]));
            }
            else {
                for (int i = this.tile.tanks[1].getFluidTypes() - 1; i >= 0; --i) {
                    final FluidStack fs = this.tile.tanks[1].fluids.get(i);
                    if (fs != null && fs.getFluid() != null) {
                        final int fluidHeight = (int)(47.0f * (fs.amount / capacity));
                        yy -= fluidHeight;
                        if (my >= yy && my < yy + fluidHeight) {
                            ClientUtils.addFluidTooltip(fs, (List)tooltip, (int)capacity);
                        }
                    }
                }
            }
        }
        if (mx > this.field_147003_i + 157 && mx < this.field_147003_i + 164 && my > this.field_147009_r + 21 && my < this.field_147009_r + 67) {
            tooltip.add(this.tile.getEnergyStored((EnumFacing)null) + "/" + this.tile.getMaxEnergyStored((EnumFacing)null) + " RF");
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText((List)tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersivepetroleum:textures/gui/distillation.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final int stored = (int)(46.0f * (this.tile.getEnergyStored((EnumFacing)null) / (float)this.tile.getMaxEnergyStored((EnumFacing)null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 158, this.field_147009_r + 22 + (46 - stored), this.field_147003_i + 165, this.field_147009_r + 68, -4909824, -10482944);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[0], this.field_147003_i + 62, this.field_147009_r + 21, 16, 47, 177, 31, 20, 51, mx, my, "immersivepetroleum:textures/gui/distillation.png", (ArrayList)null);
        final float capacity = (float)this.tile.tanks[1].getCapacity();
        int yy = this.field_147009_r + 21 + 47;
        for (int i = this.tile.tanks[1].getFluidTypes() - 1; i >= 0; --i) {
            final FluidStack fs = this.tile.tanks[1].fluids.get(i);
            if (fs != null && fs.getFluid() != null) {
                final int fluidHeight = (int)(47.0f * (fs.amount / capacity));
                yy -= fluidHeight;
                ClientUtils.drawRepeatedFluidSprite(fs, (float)(this.field_147003_i + 112), (float)yy, 16.0f, (float)fluidHeight);
            }
        }
    }
}
