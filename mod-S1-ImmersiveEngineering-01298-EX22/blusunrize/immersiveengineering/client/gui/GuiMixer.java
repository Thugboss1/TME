// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import java.util.Iterator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMultiblockMetal;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.EnumFacing;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.client.resources.I18n;
import java.util.ArrayList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiButton;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonState;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerMixer;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;

public class GuiMixer extends GuiIEContainerBase
{
    TileEntityMixer tile;
    
    public GuiMixer(final InventoryPlayer inventoryPlayer, final TileEntityMixer tile) {
        super(new ContainerMixer(inventoryPlayer, tile));
        this.tile = tile;
        this.field_147000_g = 167;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiButtonState(0, this.field_147003_i + 106, this.field_147009_r + 61, 30, 16, null, this.tile.outputAll, "immersiveengineering:textures/gui/mixer.png", 176, 82, 1));
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74757_a("outputAll", this.tile.outputAll = ((GuiButtonState)button).state);
            ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
            this.func_73866_w_();
        }
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        if (mx >= this.field_147003_i + 76 && mx <= this.field_147003_i + 134 && my >= this.field_147009_r + 11 && my <= this.field_147009_r + 58) {
            final float capacity = (float)this.tile.tank.getCapacity();
            if (this.tile.tank.getFluidTypes() == 0) {
                tooltip.add(I18n.func_135052_a("gui.immersiveengineering.empty", new Object[0]));
            }
            else {
                int fluidUpToNow = 0;
                int lastY = 0;
                final int myRelative = this.field_147009_r + 58 - my;
                for (int i = this.tile.tank.getFluidTypes() - 1; i >= 0; --i) {
                    final FluidStack fs = this.tile.tank.fluids.get(i);
                    if (fs != null && fs.getFluid() != null) {
                        fluidUpToNow += fs.amount;
                        final int newY = (int)(47.0f * (fluidUpToNow / capacity));
                        if (myRelative >= lastY && myRelative < newY) {
                            ClientUtils.addFluidTooltip(fs, tooltip, (int)capacity);
                            break;
                        }
                        lastY = newY;
                    }
                }
            }
        }
        if (mx >= this.field_147003_i + 158 && mx < this.field_147003_i + 165 && my > this.field_147009_r + 22 && my < this.field_147009_r + 68) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        if (mx >= this.field_147003_i + 106 && mx <= this.field_147003_i + 136 && my >= this.field_147009_r + 61 && my <= this.field_147009_r + 77) {
            tooltip.add(I18n.func_135052_a("gui.immersiveengineering.config.mixer.output" + (this.tile.outputAll ? "All" : "Single"), new Object[0]));
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/mixer.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (final TileEntityMultiblockMetal.MultiblockProcess process : this.tile.processQueue) {
            if (process instanceof TileEntityMultiblockMetal.MultiblockProcessInMachine) {
                final float mod = 1.0f - process.processTick / (float)process.maxTicks;
                for (final int slot : ((TileEntityMultiblockMetal.MultiblockProcessInMachine)process).getInputSlots()) {
                    final int h = (int)Math.max(1.0f, mod * 16.0f);
                    this.func_73729_b(this.field_147003_i + 24 + slot % 2 * 21, this.field_147009_r + 7 + slot / 2 * 18 + (16 - h), 176, 16 - h, 2, h);
                }
            }
        }
        final int stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 158, this.field_147009_r + 22 + (46 - stored), this.field_147003_i + 165, this.field_147009_r + 68, -4909824, -10482944);
        final float capacity = (float)this.tile.tank.getCapacity();
        int fluidUpToNow = 0;
        int lastY = 0;
        for (int i = this.tile.tank.getFluidTypes() - 1; i >= 0; --i) {
            final FluidStack fs = this.tile.tank.fluids.get(i);
            if (fs != null && fs.getFluid() != null) {
                fluidUpToNow += fs.amount;
                final int newY = (int)(47.0f * (fluidUpToNow / capacity));
                ClientUtils.drawRepeatedFluidSprite(fs, (float)(this.field_147003_i + 76), (float)(this.field_147009_r + 58 - newY), 58.0f, (float)(newY - lastY));
                lastY = newY;
            }
        }
    }
}
