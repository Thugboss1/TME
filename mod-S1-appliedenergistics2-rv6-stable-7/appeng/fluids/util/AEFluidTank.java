// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.util;

import appeng.api.storage.data.IAEFluidStack;
import appeng.util.Platform;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.FluidTank;

public class AEFluidTank extends FluidTank implements IAEFluidTank
{
    private final IAEFluidInventory host;
    
    public AEFluidTank(final IAEFluidInventory host, final int capacity) {
        super(capacity);
        this.host = host;
        if (host instanceof TileEntity) {
            this.setTileEntity((TileEntity)host);
        }
    }
    
    protected void onContentsChanged() {
        if (this.host != null && Platform.isServer()) {
            this.host.onFluidInventoryChanged(this, 0);
        }
        super.onContentsChanged();
    }
    
    public void setFluidInSlot(final int slot, final IAEFluidStack fluid) {
        if (slot == 0) {
            this.setFluid((fluid == null) ? null : fluid.getFluidStack());
            this.onContentsChanged();
        }
    }
    
    public IAEFluidStack getFluidInSlot(final int slot) {
        if (slot == 0) {
            return AEFluidStack.fromFluidStack(this.getFluid());
        }
        return null;
    }
    
    public int getSlots() {
        return 1;
    }
}
