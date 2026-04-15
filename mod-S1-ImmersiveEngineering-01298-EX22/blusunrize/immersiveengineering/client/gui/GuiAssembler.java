// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.IFluidTank;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.EnumFacing;
import java.util.ArrayList;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.client.gui.GuiButton;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonState;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonIE;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerAssembler;
import net.minecraft.entity.player.InventoryPlayer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;

public class GuiAssembler extends GuiIEContainerBase
{
    static final String texture = "immersiveengineering:textures/gui/assembler.png";
    public TileEntityAssembler tile;
    
    public GuiAssembler(final InventoryPlayer inventoryPlayer, final TileEntityAssembler tile) {
        super(new ContainerAssembler(inventoryPlayer, tile));
        this.tile = tile;
        this.field_146999_f = 230;
        this.field_147000_g = 218;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        this.field_146292_n.add(new GuiButtonIE(0, this.field_147003_i + 11, this.field_147009_r + 67, 10, 10, null, "immersiveengineering:textures/gui/assembler.png", 230, 50).setHoverOffset(0, 10));
        this.field_146292_n.add(new GuiButtonIE(1, this.field_147003_i + 69, this.field_147009_r + 67, 10, 10, null, "immersiveengineering:textures/gui/assembler.png", 230, 50).setHoverOffset(0, 10));
        this.field_146292_n.add(new GuiButtonIE(2, this.field_147003_i + 127, this.field_147009_r + 67, 10, 10, null, "immersiveengineering:textures/gui/assembler.png", 230, 50).setHoverOffset(0, 10));
        this.field_146292_n.add(new GuiButtonState(3, this.field_147003_i + 162, this.field_147009_r + 69, 16, 16, null, this.tile.recursiveIngredients, "immersiveengineering:textures/gui/assembler.png", 240, 66, 3));
    }
    
    protected void func_146284_a(final GuiButton button) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("buttonID", button.field_146127_k);
        ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.tile, tag));
        if (button.field_146127_k == 3) {
            this.tile.recursiveIngredients = !this.tile.recursiveIngredients;
            this.func_73866_w_();
        }
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        if (mx >= this.field_147003_i + 187 && mx < this.field_147003_i + 194 && my >= this.field_147009_r + 12 && my < this.field_147009_r + 59) {
            tooltip.add(this.tile.getEnergyStored(null) + "/" + this.tile.getMaxEnergyStored(null) + " IF");
        }
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[0], this.field_147003_i + 204, this.field_147009_r + 13, 16, 46, 250, 0, 20, 50, mx, my, "immersiveengineering:textures/gui/assembler.png", tooltip);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[1], this.field_147003_i + 182, this.field_147009_r + 70, 16, 46, 250, 0, 20, 50, mx, my, "immersiveengineering:textures/gui/assembler.png", tooltip);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[2], this.field_147003_i + 204, this.field_147009_r + 70, 16, 46, 250, 0, 20, 50, mx, my, "immersiveengineering:textures/gui/assembler.png", tooltip);
        for (int i = 0; i < this.tile.patterns.length; ++i) {
            if (((ItemStack)this.tile.inventory.get(18 + i)).func_190926_b() && !((ItemStack)this.tile.patterns[i].inv.get(9)).func_190926_b() && mx >= this.field_147003_i + 27 + i * 58 && mx < this.field_147003_i + 43 + i * 58 && my >= this.field_147009_r + 64 && my < this.field_147009_r + 80) {
                tooltip.add(((ItemStack)this.tile.patterns[i].inv.get(9)).func_82833_r());
                ((ItemStack)this.tile.patterns[i].inv.get(9)).func_77973_b().func_77624_a((ItemStack)this.tile.patterns[i].inv.get(9), (World)ClientUtils.mc().field_71441_e, (List)tooltip, (ITooltipFlag)ITooltipFlag.TooltipFlags.NORMAL);
                for (int j = 0; j < tooltip.size(); ++j) {
                    tooltip.set(j, ((j == 0) ? ((ItemStack)this.tile.patterns[i].inv.get(9)).func_77953_t().field_77937_e : TextFormatting.GRAY) + tooltip.get(j));
                }
            }
        }
        if (((mx >= this.field_147003_i + 11 && mx < this.field_147003_i + 21) || (mx >= this.field_147003_i + 69 && mx < this.field_147003_i + 79) || (mx >= this.field_147003_i + 127 && mx < this.field_147003_i + 137)) && my > this.field_147009_r + 67 && my < this.field_147009_r + 77) {
            tooltip.add(I18n.func_135052_a("gui.immersiveengineering.config.assembler.clearRecipe", new Object[0]));
        }
        if (mx >= this.field_147003_i + 162 && mx < this.field_147003_i + 178 && my > this.field_147009_r + 69 && my < this.field_147009_r + 85) {
            tooltip.add(I18n.func_135052_a("gui.immersiveengineering.config.assembler." + (this.tile.recursiveIngredients ? "recursiveIngredients" : "nonRecursiveIngredients"), new Object[0]));
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/assembler.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        final int stored = (int)(46.0f * (this.tile.getEnergyStored(null) / (float)this.tile.getMaxEnergyStored(null)));
        ClientUtils.drawGradientRect(this.field_147003_i + 187, this.field_147009_r + 13 + (46 - stored), this.field_147003_i + 194, this.field_147009_r + 59, -4909824, -10482944);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[0], this.field_147003_i + 204, this.field_147009_r + 13, 16, 46, 230, 0, 20, 50, mx, my, "immersiveengineering:textures/gui/assembler.png", null);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[1], this.field_147003_i + 182, this.field_147009_r + 70, 16, 46, 230, 0, 20, 50, mx, my, "immersiveengineering:textures/gui/assembler.png", null);
        ClientUtils.handleGuiTank((IFluidTank)this.tile.tanks[2], this.field_147003_i + 204, this.field_147009_r + 70, 16, 46, 230, 0, 20, 50, mx, my, "immersiveengineering:textures/gui/assembler.png", null);
        for (int i = 0; i < this.tile.patterns.length; ++i) {
            if (((ItemStack)this.tile.inventory.get(18 + i)).func_190926_b() && !((ItemStack)this.tile.patterns[i].inv.get(9)).func_190926_b()) {
                final ItemStack stack = (ItemStack)this.tile.patterns[i].inv.get(9);
                GlStateManager.func_179094_E();
                GlStateManager.func_179109_b(0.0f, 0.0f, 32.0f);
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                RenderHelper.func_74518_a();
                this.field_73735_i = 200.0f;
                this.field_146296_j.field_77023_b = 200.0f;
                FontRenderer font = null;
                if (!stack.func_190926_b()) {
                    font = stack.func_77973_b().getFontRenderer(stack);
                }
                if (font == null) {
                    font = this.field_146289_q;
                }
                this.field_146296_j.func_180450_b(stack, this.field_147003_i + 27 + i * 58, this.field_147009_r + 64);
                this.field_146296_j.func_180453_a(font, stack, this.field_147003_i + 27 + i * 58, this.field_147009_r + 64, TextFormatting.GRAY.toString() + stack.func_190916_E());
                this.field_73735_i = 0.0f;
                this.field_146296_j.field_77023_b = 0.0f;
                GlStateManager.func_179140_f();
                GlStateManager.func_179097_i();
                ClientUtils.drawColouredRect(this.field_147003_i + 27 + i * 58, this.field_147009_r + 64, 16, 16, 2000962628);
                GlStateManager.func_179145_e();
                GlStateManager.func_179126_j();
                GlStateManager.func_179121_F();
            }
        }
    }
}
