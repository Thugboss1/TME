// 
// Decompiled by Procyon v0.6.0
// 

package appeng.fluids.items;

import net.minecraft.entity.player.EntityPlayer;
import appeng.util.InventoryAdaptor;
import appeng.fluids.helper.FluidCellConfig;
import net.minecraftforge.items.IItemHandler;
import appeng.api.storage.channels.IFluidStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import net.minecraft.item.ItemStack;
import appeng.items.materials.MaterialType;
import appeng.api.storage.data.IAEFluidStack;
import appeng.items.storage.AbstractStorageCell;

public final class BasicFluidStorageCell extends AbstractStorageCell<IAEFluidStack>
{
    private final int perType;
    private final double idleDrain;
    
    public BasicFluidStorageCell(final MaterialType whichCell, final int kilobytes) {
        super(whichCell, kilobytes);
        switch (whichCell) {
            case FLUID_CELL1K_PART: {
                this.idleDrain = 0.5;
                this.perType = 8;
                break;
            }
            case FLUID_CELL4K_PART: {
                this.idleDrain = 1.0;
                this.perType = 32;
                break;
            }
            case FLUID_CELL16K_PART: {
                this.idleDrain = 1.5;
                this.perType = 128;
                break;
            }
            case FLUID_CELL64K_PART: {
                this.idleDrain = 2.0;
                this.perType = 512;
                break;
            }
            default: {
                this.idleDrain = 0.0;
                this.perType = 8;
                break;
            }
        }
    }
    
    @Override
    public int getBytesPerType(final ItemStack cellItem) {
        return this.perType;
    }
    
    @Override
    public double getIdleDrain() {
        return this.idleDrain;
    }
    
    @Override
    public IStorageChannel<IAEFluidStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IFluidStorageChannel.class);
    }
    
    @Override
    public int getTotalTypes(final ItemStack cellItem) {
        return 5;
    }
    
    @Override
    public IItemHandler getConfigInventory(final ItemStack is) {
        return (IItemHandler)new FluidCellConfig(is);
    }
    
    @Override
    protected void dropEmptyStorageCellCase(final InventoryAdaptor ia, final EntityPlayer player) {
        AEApi.instance().definitions().materials().emptyStorageCell().maybeStack(1).ifPresent(is -> {
            final ItemStack extraA = ia.addItems(is);
            if (!extraA.func_190926_b()) {
                player.func_71019_a(extraA, false);
            }
        });
    }
}
