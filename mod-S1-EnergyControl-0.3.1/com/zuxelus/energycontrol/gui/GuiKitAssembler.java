// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import java.util.Iterator;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.util.text.TextFormatting;
import com.zuxelus.energycontrol.api.PanelString;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.google.common.collect.Lists;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraftforge.fml.client.config.GuiUtils;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.tileentities.TileEntityKitAssembler;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerKitAssembler;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zuxelus.zlib.gui.GuiContainerBase;

@SideOnly(Side.CLIENT)
public class GuiKitAssembler extends GuiContainerBase
{
    private static final ResourceLocation TEXTURE;
    private ContainerKitAssembler container;
    
    public GuiKitAssembler(final ContainerKitAssembler container) {
        super(container, "tile.kit_assembler.name", GuiKitAssembler.TEXTURE);
        this.container = container;
        this.field_147000_g = 182;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        final Slot slot = this.container.func_75139_a(0);
        if (this.func_146978_c(slot.field_75223_e, slot.field_75221_f, 16, 16, mouseX, mouseY) && slot.func_111238_b()) {
            this.renderInfoToolTip(slot, mouseX, mouseY);
        }
        else {
            this.func_191948_b(mouseX, mouseY);
        }
        if (this.func_146978_c(165, 16, 4, 52, mouseX, mouseY)) {
            this.func_146279_a(String.format("%d EU/%d EU", (int)((TileEntityKitAssembler)this.container.te).getEnergy(), 5000), mouseX, mouseY);
        }
    }
    
    private void renderInfoToolTip(final Slot slot, final int x, final int y) {
        final ItemStack stack = slot.func_75211_c();
        if (!ItemCardMain.isCard(stack)) {
            return;
        }
        final FontRenderer font = stack.func_77973_b().getFontRenderer(stack);
        GuiUtils.preItemToolTip(stack);
        final List<String> stackList = stack.func_82840_a((EntityPlayer)this.field_146297_k.field_71439_g, (ITooltipFlag)(this.field_146297_k.field_71474_y.field_82882_x ? ITooltipFlag.TooltipFlags.ADVANCED : ITooltipFlag.TooltipFlags.NORMAL));
        final List<String> list = Lists.newArrayList();
        if (stackList.size() > 0) {
            list.add(stackList.get(0));
        }
        final List<PanelString> data = new ItemCardReader(stack).getAllData();
        if (data != null) {
            for (final PanelString panelString : data) {
                if (panelString.textLeft != null) {
                    list.add(TextFormatting.GRAY + panelString.textLeft);
                }
            }
        }
        this.drawHoveringText((List)list, x, y, (font == null) ? this.field_146289_q : font);
        GuiUtils.postItemToolTip();
    }
    
    @Override
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        super.func_146976_a(partialTicks, mouseX, mouseY);
        final int energyHeight = ((TileEntityKitAssembler)this.container.te).getEnergyFactor();
        if (energyHeight > 0) {
            this.func_73729_b(this.field_147003_i + 165, this.field_147009_r + 16 + (52 - energyHeight), 176, 69 - energyHeight, 4, energyHeight);
        }
        final int productionWidth = ((TileEntityKitAssembler)this.container.te).getProductionFactor();
        if (productionWidth > 0) {
            this.func_73729_b(this.field_147003_i + 86, this.field_147009_r + 35, 176, 0, productionWidth, 17);
        }
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        this.drawCenteredText(this.name, this.field_146999_f, 6);
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol", "textures/gui/gui_kit_assembler.png");
    }
}
