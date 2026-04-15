// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.client.gui;

import net.minecraft.client.gui.GuiScreen;
import thelm.packagedauto.slot.SlotFalseCopy;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.Slot;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.inventory.GuiContainer;
import thelm.packagedauto.container.ContainerTileBase;

public abstract class GuiContainerTileBase<CONTAINER extends ContainerTileBase<?>> extends GuiContainer
{
    public final CONTAINER container;
    
    public GuiContainerTileBase(final CONTAINER container) {
        super((Container)container);
        this.container = container;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    protected abstract ResourceLocation getBackgroundTexture();
    
    protected void func_146976_a(final float partialTicks, final int mouseX, final int mouseY) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.func_110434_K().func_110577_a(this.getBackgroundTexture());
        if (this.field_146999_f > 256 || this.field_147000_g > 256) {
            func_146110_a(this.field_147003_i, this.field_147009_r, 0.0f, 0.0f, this.field_146999_f, this.field_147000_g, 512.0f, 512.0f);
        }
        else {
            this.func_73729_b(this.field_147003_i, this.field_147009_r, 0, 0, this.field_146999_f, this.field_147000_g);
        }
    }
    
    protected void func_184098_a(final Slot slot, final int slotId, final int mouseButton, final ClickType type) {
        final boolean valid = type != ClickType.QUICK_MOVE && this.field_146297_k.field_71439_g.field_71071_by.func_70445_o().func_190926_b();
        if (valid && slot instanceof SlotFalseCopy && slot.func_111238_b()) {
            if (!slot.func_75211_c().func_190926_b()) {
                this.field_146297_k.func_147108_a((GuiScreen)new GuiAmountSpecifying(this, this.field_146297_k.field_71439_g.field_71071_by, slot.field_75222_d, slot.func_75211_c(), Math.min(slot.func_75219_a(), slot.func_75211_c().func_77976_d())));
            }
        }
        else {
            super.func_184098_a(slot, slotId, mouseButton, type);
        }
    }
}
