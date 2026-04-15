// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.inventory.ClickType;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerArcFurnace;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonIE;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;

public class GuiArcFurnace extends GuiIEContainerBase
{
    static final String texture = "immersiveengineering:textures/gui/arc_furnace.png";
    TileEntityArcFurnace tile;
    private GuiButtonIE distributeButton;
    
    public GuiArcFurnace(final InventoryPlayer inventoryPlayer, final TileEntityArcFurnace tile) {
        super(new ContainerArcFurnace(inventoryPlayer, tile));
        this.field_147000_g = 207;
        this.tile = tile;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        if (mx > this.field_147003_i + 157 && mx < this.field_147003_i + 164 && my > this.field_147009_r + 22 && my < this.field_147009_r + 68) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        if (this.distributeButton.canClick(this.field_146297_k, mx, my)) {
            tooltip.add(I18n.func_135052_a("gui.immersiveengineering.config.arcfurnace.distribute", new Object[0]));
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/arc_furnace.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (final TileEntityMultiblockMetal.MultiblockProcess process : this.tile.processQueue) {
            if (process instanceof TileEntityMultiblockMetal.MultiblockProcessInMachine) {
                final float mod = process.processTick / (float)process.maxTicks;
                final int slot = ((TileEntityMultiblockMetal.MultiblockProcessInMachine)process).getInputSlots()[0];
                final int h = (int)Math.max(1.0f, mod * 16.0f);
                this.func_73729_b(this.field_147003_i + 27 + slot % 3 * 21, this.field_147009_r + 34 + slot / 3 * 18 + (16 - h), 176, 16 - h, 2, h);
            }
        }
        final int stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 157, this.field_147009_r + 22 + (46 - stored), this.field_147003_i + 164, this.field_147009_r + 68, -4909824, -10482944);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.distributeButton = new GuiButtonIE(0, this.field_147003_i + 10, this.field_147009_r + 10, 16, 16, null, "immersiveengineering:textures/gui/arc_furnace.png", 179, 0) {
            @Override
            public boolean canClick(final Minecraft mc, final int mouseX, final int mouseY) {
                return super.canClick(mc, mouseX, mouseY) && mc.field_71439_g != null && mc.field_71439_g.field_71071_by.func_70445_o().func_190926_b();
            }
        }.setHoverOffset(0, 16);
        this.field_146292_n.add(this.distributeButton);
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0 && this.field_146297_k.field_71439_g != null && this.field_146297_k.field_71439_g.field_71071_by.func_70445_o().func_190926_b()) {
            this.autoSplitStacks();
        }
    }
    
    private void autoSplitStacks() {
        for (int j = 0; j < 12; ++j) {
            int emptySlot = -1;
            int largestSlot = -1;
            int largestCount = -1;
            for (int i = 0; i < 12; ++i) {
                if (this.field_147002_h.func_75139_a(i).func_75216_d()) {
                    final int count = this.field_147002_h.func_75139_a(i).func_75211_c().func_190916_E();
                    if (count > 1 && count > largestCount) {
                        largestSlot = i;
                        largestCount = count;
                    }
                }
                else if (emptySlot < 0) {
                    emptySlot = i;
                }
            }
            if (emptySlot < 0 || largestSlot < 0) {
                break;
            }
            this.func_184098_a(this.field_147002_h.func_75139_a(largestSlot), largestSlot, 1, ClickType.PICKUP);
            this.func_184098_a(this.field_147002_h.func_75139_a(emptySlot), emptySlot, 0, ClickType.PICKUP);
        }
    }
}
