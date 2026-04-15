// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.inventory.Container;
import net.minecraft.client.gui.inventory.GuiContainer;
import hellfirepvp.modularmachinery.common.container.ContainerBase;

public abstract class GuiContainerBase<T extends ContainerBase> extends GuiContainer
{
    protected final T container;
    
    public GuiContainerBase(final T container) {
        super((Container)container);
        this.container = container;
    }
    
    public T getContainer() {
        return this.container;
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        this.func_191948_b(mouseX, mouseY);
    }
    
    public void func_73866_w_() {
        this.setWidthHeight();
        super.func_73866_w_();
    }
    
    public void func_73876_c() {
        super.func_73876_c();
        if (!this.container.isValid()) {
            Minecraft.func_71410_x().field_71439_g.func_71053_j();
        }
    }
    
    protected abstract void setWidthHeight();
}
