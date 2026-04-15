// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.container.slot;

import thaumicenergistics.container.ICraftingContainer;

public class SlotArcaneMatrix extends ThESlot
{
    private ICraftingContainer container;
    
    public SlotArcaneMatrix(final ICraftingContainer container, final int index, final int xPosition, final int yPosition) {
        super(container.getInventory("crafting"), index, xPosition, yPosition);
        this.container = container;
    }
    
    public void func_75218_e() {
        this.container.onMatrixChanged();
        super.func_75218_e();
    }
}
