// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.gui;

import net.minecraft.entity.EntityLiving;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.inventory.Container;
import slimeknights.mantle.client.gui.GuiMultiModule;
import c4.conarm.common.inventory.ContainerArmorStation;
import slimeknights.tconstruct.tools.common.client.module.GuiInfoPanel;

public class GuiPreviewPanel extends GuiInfoPanel
{
    ContainerArmorStation container;
    float oldMouseX;
    float oldMouseY;
    PreviewPlayer previewPlayer;
    
    public GuiPreviewPanel(final GuiMultiModule parent, final Container container, final int xSize, final int ySize, final PreviewPlayer previewPlayer) {
        super(parent, container);
        this.container = (ContainerArmorStation)container;
        this.field_146999_f = xSize;
        this.field_147000_g = ySize;
        this.previewPlayer = previewPlayer;
        this.previewPlayer.field_71094_bP = this.previewPlayer.field_70165_t;
        this.previewPlayer.field_71095_bQ = this.previewPlayer.field_70163_u;
        this.previewPlayer.field_71085_bR = this.previewPlayer.field_70161_v;
    }
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        final int i = this.field_147003_i;
        final int j = this.field_147009_r;
        this.previewPlayer.func_70071_h_();
        GuiInventory.func_147046_a(i + 53, j + 135, 60, i + 50 - this.oldMouseX, j + 30 - this.oldMouseY, (EntityLivingBase)this.previewPlayer);
        super.func_146976_a(partialTicks, mouseX, mouseY);
    }
    
    protected void givePreviewStack(final ItemStack stack) {
        this.previewPlayer.func_184201_a(EntityLiving.func_184640_d(stack), stack.func_77946_l());
    }
    
    protected void resetPreview() {
        this.previewPlayer.field_71071_by.func_174888_l();
    }
}
