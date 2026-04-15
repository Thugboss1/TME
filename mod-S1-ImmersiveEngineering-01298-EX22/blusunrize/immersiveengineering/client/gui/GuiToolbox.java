// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.gui;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import java.util.List;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.inventory.Slot;
import java.util.ArrayList;
import net.minecraft.inventory.Container;
import blusunrize.immersiveengineering.common.gui.ContainerToolbox;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.world.World;
import net.minecraft.entity.player.InventoryPlayer;

public class GuiToolbox extends GuiIEContainerBase
{
    public GuiToolbox(final InventoryPlayer inventoryPlayer, final World world, final EntityEquipmentSlot slot, final ItemStack toolbox) {
        super(new ContainerToolbox(inventoryPlayer, world, slot, toolbox));
        this.field_147000_g = 238;
    }
    
    @Override
    public void func_73863_a(final int mx, final int my, final float partial) {
        super.func_73863_a(mx, my, partial);
        final ArrayList<String> tooltip = new ArrayList<String>();
        int slot = -1;
        for (int i = 0; i < ((ContainerToolbox)this.field_147002_h).internalSlots; ++i) {
            final Slot s = this.field_147002_h.field_75151_b.get(i);
            if (!s.func_75216_d() && mx > this.field_147003_i + s.field_75223_e && mx < this.field_147003_i + s.field_75223_e + 16 && my > this.field_147009_r + s.field_75221_f && my < this.field_147009_r + s.field_75221_f + 16) {
                slot = i;
            }
        }
        String ss = null;
        if (slot >= 0) {
            ss = ((slot < 3) ? "food" : ((slot < 10) ? "tool" : ((slot < 16) ? "wire" : "any")));
        }
        if (ss != null) {
            tooltip.add(TextFormatting.GRAY + I18n.func_135052_a("desc.immersiveengineering.info.toolbox." + ss, new Object[0]));
        }
        if (!tooltip.isEmpty()) {
            ClientUtils.drawHoveringText(tooltip, mx, my, this.field_146289_q, this.field_147003_i + this.field_146999_f, -1);
            RenderHelper.func_74520_c();
        }
    }
    
    protected void func_146976_a(final float par1, final int par2, final int par3) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        ClientUtils.bindTexture("immersiveengineering:textures/gui/toolbox.png");
        this.func_73729_b(this.field_147003_i, this.field_147009_r - 17, 0, 0, 176, this.field_147000_g + 17);
    }
}
