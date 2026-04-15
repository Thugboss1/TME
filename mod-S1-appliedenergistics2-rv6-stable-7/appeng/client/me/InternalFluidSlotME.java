// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import appeng.api.storage.data.IAEFluidStack;

public class InternalFluidSlotME
{
    private final int offset;
    private final int xPos;
    private final int yPos;
    private final FluidRepo repo;
    
    public InternalFluidSlotME(final FluidRepo def, final int offset, final int displayX, final int displayY) {
        this.repo = def;
        this.offset = offset;
        this.xPos = displayX;
        this.yPos = displayY;
    }
    
    IAEFluidStack getAEStack() {
        return this.repo.getReferenceFluid(this.offset);
    }
    
    boolean hasPower() {
        return this.repo.hasPower();
    }
    
    int getxPosition() {
        return this.xPos;
    }
    
    int getyPosition() {
        return this.yPos;
    }
}
