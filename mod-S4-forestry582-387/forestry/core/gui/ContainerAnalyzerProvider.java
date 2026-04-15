// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.gui;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotLockable;
import javax.annotation.Nullable;
import net.minecraft.inventory.Slot;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;

public class ContainerAnalyzerProvider<T extends TileEntity> extends ContainerTile<T> implements IContainerAnalyzerProvider
{
    private final ContainerAnalyzerProviderHelper providerHelper;
    
    public ContainerAnalyzerProvider(final T tileForestry, final InventoryPlayer playerInventory, final int xInv, final int yInv) {
        super(tileForestry, playerInventory, xInv, yInv);
        this.providerHelper = new ContainerAnalyzerProviderHelper(this, playerInventory);
    }
    
    @Nullable
    @Override
    public Slot getAnalyzerSlot() {
        return this.providerHelper.getAnalyzerSlot();
    }
    
    @Override
    protected void addSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        this.func_75146_a(new SlotLockable((IInventory)playerInventory, slot, x, y));
    }
    
    @Override
    protected void addHotbarSlot(final InventoryPlayer playerInventory, final int slot, final int x, final int y) {
        this.func_75146_a(new SlotLockable((IInventory)playerInventory, slot, x, y));
    }
    
    @Override
    public void handleSelectionRequest(final EntityPlayerMP player, final int primary, final int secondary) {
        this.providerHelper.analyzeSpecimen(secondary);
    }
}
