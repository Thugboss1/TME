// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.gui;

import java.util.Iterator;
import java.util.List;
import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.PanelString;
import com.zuxelus.energycontrol.api.ICardReader;
import com.zuxelus.energycontrol.api.IItemCard;
import com.zuxelus.energycontrol.api.CardState;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.Container;
import com.zuxelus.energycontrol.containers.ContainerPortablePanel;
import com.zuxelus.energycontrol.items.InventoryPortablePanel;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.inventory.GuiContainer;

@SideOnly(Side.CLIENT)
public class GuiPortablePanel extends GuiContainer
{
    private static final ResourceLocation TEXTURE;
    private InventoryPortablePanel te;
    
    public GuiPortablePanel(final ContainerPortablePanel container) {
        super((Container)container);
        this.te = (InventoryPortablePanel)container.te;
        this.field_146999_f = 226;
        this.field_147000_g = 226;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(GuiPortablePanel.TEXTURE);
        final int left = (this.field_146294_l - this.field_146999_f) / 2;
        final int top = (this.field_146295_m - this.field_147000_g) / 2;
        this.func_73729_b(left, top, 0, 0, this.field_146999_f, this.field_147000_g);
    }
    
    protected void func_146979_b(final int mouseX, final int mouseY) {
        final ItemStack stack = this.te.func_70301_a(0);
        if (ItemCardMain.isCard(stack)) {
            final ItemCardReader reader = new ItemCardReader(stack);
            final CardState state = reader.getState();
            List<PanelString> joinedData;
            if (state != CardState.OK && state != CardState.CUSTOM_ERROR) {
                joinedData = ItemCardReader.getStateMessage(state);
            }
            else {
                joinedData = ((IItemCard)stack.func_77973_b()).getStringData(Integer.MAX_VALUE, reader, false, true);
            }
            int row = 0;
            for (final PanelString panelString : joinedData) {
                if (row < 14) {
                    if (panelString.textLeft != null) {
                        this.field_146289_q.func_78276_b(panelString.textLeft, 9, row * 10 + 10, 437988);
                    }
                    if (panelString.textCenter != null) {
                        this.field_146289_q.func_78276_b(panelString.textCenter, (168 - this.field_146289_q.func_78256_a(panelString.textCenter)) / 2, row * 10 + 10, 437988);
                    }
                    if (panelString.textRight != null) {
                        this.field_146289_q.func_78276_b(panelString.textRight, 168 - this.field_146289_q.func_78256_a(panelString.textRight), row * 10 + 10, 437988);
                    }
                }
                else if (row == 14) {
                    this.field_146289_q.func_78276_b("...", 9, row * 10 + 10, 437988);
                }
                ++row;
            }
        }
    }
    
    static {
        TEXTURE = new ResourceLocation("energycontrol:textures/gui/gui_portable_panel.png");
    }
}
