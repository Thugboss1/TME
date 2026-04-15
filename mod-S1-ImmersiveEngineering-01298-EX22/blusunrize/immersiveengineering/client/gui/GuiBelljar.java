// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.Config;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.client.ClientUtils;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerBelljar;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBelljar;

public class GuiBelljar extends GuiIEContainerBase
{
    TileEntityBelljar tile;
    
    public GuiBelljar(final InventoryPlayer inventoryPlayer, final TileEntityBelljar tile) {
        super(new ContainerBelljar(inventoryPlayer, tile));
        this.tile = tile;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tank, this.field_147003_i + 8, this.field_147009_r + 8, 16, 47, 176, 30, 20, 51, mx, my, "immersiveengineering:textures/gui/belljar.png", tooltip);
        if (mx > this.field_147003_i + 30 && mx < this.field_147003_i + 37 && my > this.field_147009_r + 22 && my < this.field_147009_r + 68) {
            tooltip.add(I18n.func_135052_a("desc.immersiveengineering.info.fertFill", new Object[] { Utils.formatDouble(this.tile.fertilizerAmount / (float)Config.IEConfig.Machines.belljar_fertilizer, "0.00") }));
            tooltip.add(I18n.func_135052_a("desc.immersiveengineering.info.fertMod", new Object[] { Utils.formatDouble(this.tile.fertilizerMod, "0.00") }));
        }
        if (mx > this.field_147003_i + 158 && mx < this.field_147003_i + 165 && my > this.field_147009_r + 22 && my < this.field_147009_r + 68) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179147_l();
        ClientUtils.bindTexture("immersiveengineering:textures/gui/belljar.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        GlStateManager.func_179084_k();
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tank, this.field_147003_i + 8, this.field_147009_r + 8, 16, 47, 176, 30, 20, 51, mx, my, "immersiveengineering:textures/gui/belljar.png", null);
        int stored = (int)(46.0f * (this.tile.fertilizerAmount / (float)Config.IEConfig.Machines.belljar_fertilizer));
        ClientUtils.drawGradientRect(this.field_147003_i + 30, this.field_147009_r + 22 + (46 - stored), this.field_147003_i + 37, this.field_147009_r + 68, -6951680, -7710208);
        stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 158, this.field_147009_r + 22 + (46 - stored), this.field_147003_i + 165, this.field_147009_r + 68, -4909824, -10482944);
    }
}
