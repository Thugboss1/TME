// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class OptionalSlotFake extends SlotFake implements IOptionalSlot
{
    private final int srcX;
    private final int srcY;
    private final int groupNum;
    private final IOptionalSlotHost host;
    private boolean renderDisabled;
    
    public OptionalSlotFake(final IItemHandler inv, final IOptionalSlotHost containerBus, final int idx, final int x, final int y, final int offX, final int offY, final int groupNum) {
        super(inv, idx, x + offX * 18, y + offY * 18);
        this.renderDisabled = true;
        this.srcX = x;
        this.srcY = y;
        this.groupNum = groupNum;
        this.host = containerBus;
    }
    
    @Nonnull
    @Override
    public ItemStack func_75211_c() {
        if (!this.isSlotEnabled() && !this.getDisplayStack().func_190926_b()) {
            this.clearStack();
        }
        return super.func_75211_c();
    }
    
    @Override
    public boolean isSlotEnabled() {
        return this.host != null && this.host.isSlotEnabled(this.groupNum);
    }
    
    @Override
    public boolean isRenderDisabled() {
        return this.renderDisabled;
    }
    
    public void setRenderDisabled(final boolean renderDisabled) {
        this.renderDisabled = renderDisabled;
    }
    
    @Override
    public int getSourceX() {
        return this.srcX;
    }
    
    @Override
    public int getSourceY() {
        return this.srcY;
    }
}
