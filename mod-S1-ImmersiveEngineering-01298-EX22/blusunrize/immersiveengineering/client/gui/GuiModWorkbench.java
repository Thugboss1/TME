// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.GlStateManager;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.util.text.TextFormatting;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.ArrayList;
import blusunrize.immersiveengineering.common.gui.IESlot;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;
import blusunrize.immersiveengineering.common.util.network.MessageTileSync;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import blusunrize.immersiveengineering.client.gui.elements.GuiSliderIE;
import blusunrize.immersiveengineering.client.gui.elements.GuiButtonCheckbox;
import blusunrize.immersiveengineering.api.tool.IConfigurableTool;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerModWorkbench;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityModWorkbench;

public class GuiModWorkbench extends GuiIEContainerBase
{
    TileEntityModWorkbench workbench;
    NBTTagCompound lastMessage;
    
    public GuiModWorkbench(final InventoryPlayer inventoryPlayer, final World world, final TileEntityModWorkbench tile) {
        super(new ContainerModWorkbench(inventoryPlayer, world, tile));
        this.workbench = tile;
        this.field_147000_g = 168;
    }
    
    public void func_73866_w_() {
        this.field_146292_n.clear();
        super.func_73866_w_();
        final Slot s = this.field_147002_h.func_75139_a(0);
        if (s != null && s.func_75216_d() && s.func_75211_c().func_77973_b() instanceof IConfigurableTool) {
            final ItemStack stack = s.func_75211_c();
            final IConfigurableTool tool = (IConfigurableTool)stack.func_77973_b();
            int buttonid = 0;
            final IConfigurableTool.ToolConfig.ToolConfigBoolean[] boolArray = tool.getBooleanOptions(stack);
            if (boolArray != null) {
                for (final IConfigurableTool.ToolConfig.ToolConfigBoolean b : boolArray) {
                    this.field_146292_n.add(new GuiButtonCheckbox(buttonid++, this.field_147003_i + b.x, this.field_147009_r + b.y, tool.fomatConfigName(stack, b), b.value));
                }
            }
            final IConfigurableTool.ToolConfig.ToolConfigFloat[] floatArray = tool.getFloatOptions(stack);
            if (floatArray != null) {
                for (final IConfigurableTool.ToolConfig.ToolConfigFloat f : floatArray) {
                    this.field_146292_n.add(new GuiSliderIE(buttonid++, this.field_147003_i + f.x, this.field_147009_r + f.y, 80, tool.fomatConfigName(stack, f), f.value));
                }
            }
        }
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        final Slot s = this.field_147002_h.func_75139_a(0);
        if (s != null && s.func_75216_d() && s.func_75211_c().func_77973_b() instanceof IConfigurableTool) {
            final ItemStack stack = s.func_75211_c();
            final IConfigurableTool tool = (IConfigurableTool)stack.func_77973_b();
            final NBTTagCompound message = new NBTTagCompound();
            final IConfigurableTool.ToolConfig.ToolConfigBoolean[] boolArray = tool.getBooleanOptions(stack);
            int iBool = 0;
            final IConfigurableTool.ToolConfig.ToolConfigFloat[] floatArray = tool.getFloatOptions(stack);
            int iFloat = 0;
            for (final GuiButton button : this.field_146292_n) {
                if (button instanceof GuiButtonCheckbox && boolArray != null) {
                    message.func_74757_a("b_" + boolArray[iBool++].name, ((GuiButtonCheckbox)button).state);
                }
                if (button instanceof GuiSliderIE && floatArray != null) {
                    message.func_74776_a("f_" + floatArray[iFloat++].name, (float)((GuiSliderIE)button).sliderValue);
                }
            }
            if (!message.equals((Object)this.lastMessage)) {
                ImmersiveEngineering.packetHandler.sendToServer((IMessage)new MessageTileSync(this.workbench, message));
            }
            this.lastMessage = message;
        }
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        for (int i = 0; i < ((ContainerModWorkbench)this.field_147002_h).slotCount; ++i) {
            final Slot s = this.field_147002_h.func_75139_a(i);
            if (s instanceof IESlot.BlueprintOutput && !s.func_75216_d()) {
                final BlueprintCraftingRecipe recipe = ((IESlot.BlueprintOutput)s).recipe;
                if (recipe != null && !recipe.output.func_190926_b() && this.func_146978_c(s.field_75223_e, s.field_75221_f, 16, 16, mx, my)) {
                    final ArrayList<String> tooltip = new ArrayList<String>();
                    tooltip.add(recipe.output.func_77953_t().field_77937_e + recipe.output.func_82833_r());
                    final ArrayList<ItemStack> inputs = new ArrayList<ItemStack>();
                    for (final IngredientStack stack : recipe.inputs) {
                        final ItemStack toAdd = Utils.copyStackWithAmount(stack.getRandomizedExampleStack(this.field_146297_k.field_71439_g.field_70173_aa), stack.inputSize);
                        if (!toAdd.func_190926_b()) {
                            boolean isNew = true;
                            for (final ItemStack ss : inputs) {
                                if (OreDictionary.itemMatches(ss, toAdd, true)) {
                                    ss.func_190917_f(toAdd.func_190916_E());
                                    isNew = false;
                                    break;
                                }
                            }
                            if (isNew) {
                                inputs.add(toAdd.func_77946_l());
                            }
                        }
                    }
                    for (final ItemStack ss2 : inputs) {
                        tooltip.add(TextFormatting.GRAY.toString() + ss2.func_190916_E() + "x " + ss2.func_82833_r());
                    }
                    ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q);
                    RenderHelper.func_74520_c();
                }
            }
        }
    }
    
    protected void func_146976_a(final float f, final int mx, final int my) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/workbench.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        for (int i = 0; i < ((ContainerModWorkbench)this.field_147002_h).slotCount; ++i) {
            final Slot s = this.field_147002_h.func_75139_a(i);
            ClientUtils.drawColouredRect(this.field_147003_i + s.field_75223_e - 1, this.field_147009_r + s.field_75221_f - 1, 17, 1, 1998725666);
            ClientUtils.drawColouredRect(this.field_147003_i + s.field_75223_e - 1, this.field_147009_r + s.field_75221_f + 0, 1, 16, 1998725666);
            ClientUtils.drawColouredRect(this.field_147003_i + s.field_75223_e + 16, this.field_147009_r + s.field_75221_f + 0, 1, 17, 2006555033);
            ClientUtils.drawColouredRect(this.field_147003_i + s.field_75223_e + 0, this.field_147009_r + s.field_75221_f + 16, 16, 1, 2006555033);
            ClientUtils.drawColouredRect(this.field_147003_i + s.field_75223_e + 0, this.field_147009_r + s.field_75221_f + 0, 16, 16, 2000962628);
        }
        for (int i = 0; i < ((ContainerModWorkbench)this.field_147002_h).slotCount; ++i) {
            final Slot s = this.field_147002_h.func_75139_a(i);
            if (s instanceof IESlot.BlueprintOutput && !s.func_75216_d()) {
                final ItemStack ghostStack = ((IESlot.BlueprintOutput)s).recipe.output;
                if (!ghostStack.func_190926_b()) {
                    this.field_73735_i = 200.0f;
                    this.field_146296_j.field_77023_b = 200.0f;
                    FontRenderer font = ghostStack.func_77973_b().getFontRenderer(ghostStack);
                    if (font == null) {
                        font = this.field_146289_q;
                    }
                    this.field_146296_j.func_180450_b(ghostStack, this.field_147003_i + s.field_75223_e, this.field_147009_r + s.field_75221_f);
                    this.field_73735_i = 0.0f;
                    this.field_146296_j.field_77023_b = 0.0f;
                    GlStateManager.func_179143_c(516);
                    ClientUtils.drawColouredRect(this.field_147003_i + s.field_75223_e + 0, this.field_147009_r + s.field_75221_f + 0, 16, 16, -1154272461);
                    GlStateManager.func_179143_c(515);
                }
            }
        }
    }
}
