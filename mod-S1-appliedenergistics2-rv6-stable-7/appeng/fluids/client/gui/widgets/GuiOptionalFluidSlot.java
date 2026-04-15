// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.client.gui.widgets;

import net.minecraft.client.renderer.GlStateManager;
import appeng.api.storage.data.IAEFluidStack;
import appeng.fluids.util.IAEFluidTank;
import appeng.container.slot.IOptionalSlotHost;

public class GuiOptionalFluidSlot extends GuiFluidSlot
{
    private final IOptionalSlotHost containerBus;
    private final int groupNum;
    private final int srcX;
    private final int srcY;
    
    public GuiOptionalFluidSlot(final IAEFluidTank fluids, final IOptionalSlotHost containerBus, final int slot, final int id, final int groupNum, final int x, final int y, final int xoffs, final int yoffs) {
        super(fluids, slot, id, x + xoffs * 18, y + yoffs * 18);
        this.containerBus = containerBus;
        this.groupNum = groupNum;
        this.srcX = x;
        this.srcY = y;
    }
    
    @Override
    public boolean isSlotEnabled() {
        return this.containerBus != null && this.containerBus.isSlotEnabled(this.groupNum);
    }
    
    @Override
    public IAEFluidStack getFluidStack() {
        if (!this.isSlotEnabled() && super.getFluidStack() != null) {
            this.setFluidStack(null);
        }
        return super.getFluidStack();
    }
    
    @Override
    public void drawBackground(final int guileft, final int guitop) {
        GlStateManager.func_179147_l();
        if (this.isSlotEnabled()) {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        }
        else {
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.4f);
        }
        this.func_73729_b(guileft + this.xPos() - 1, guitop + this.yPos() - 1, this.srcX - 1, this.srcY - 1, this.getWidth() + 2, this.getHeight() + 2);
    }
}
