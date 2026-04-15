// 
// Decompiled by Procyon v0.6.0
// 

package appeng.items.storage;

import net.minecraft.entity.player.EntityPlayer;
import appeng.util.InventoryAdaptor;
import appeng.api.storage.channels.IItemStorageChannel;
import appeng.api.AEApi;
import appeng.api.storage.IStorageChannel;
import net.minecraft.item.ItemStack;
import appeng.items.materials.MaterialType;
import appeng.api.storage.data.IAEItemStack;

public final class BasicItemStorageCell extends AbstractStorageCell<IAEItemStack>
{
    protected final int perType;
    protected final double idleDrain;
    
    public BasicItemStorageCell(final MaterialType whichCell, final int kilobytes) {
        super(whichCell, kilobytes);
        switch (whichCell) {
            case CELL1K_PART: {
                this.idleDrain = 0.5;
                this.perType = 8;
                break;
            }
            case CELL4K_PART: {
                this.idleDrain = 1.0;
                this.perType = 32;
                break;
            }
            case CELL16K_PART: {
                this.idleDrain = 1.5;
                this.perType = 128;
                break;
            }
            case CELL64K_PART: {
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
    public IStorageChannel<IAEItemStack> getChannel() {
        return AEApi.instance().storage().getStorageChannel(IItemStorageChannel.class);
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
