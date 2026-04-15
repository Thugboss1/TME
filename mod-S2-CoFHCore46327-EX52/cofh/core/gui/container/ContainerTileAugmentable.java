// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.container;

import cofh.core.network.PacketCore;
import cofh.core.util.helpers.ServerHelper;
import cofh.core.util.helpers.AugmentHelper;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.IContainerListener;
import net.minecraft.entity.player.EntityPlayer;
import cofh.core.gui.slot.SlotAugment;
import cofh.api.core.IAugmentable;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.inventory.Slot;
import cofh.core.block.TileCore;

public class ContainerTileAugmentable extends ContainerCore implements IAugmentableContainer
{
    protected final TileCore baseTile;
    protected Slot[] augmentSlots;
    protected boolean augmentLock;
    protected boolean hasAugSlots;
    protected boolean hasPlayerInvSlots;
    
    public ContainerTileAugmentable() {
        this.augmentSlots = new Slot[0];
        this.augmentLock = true;
        this.hasAugSlots = true;
        this.hasPlayerInvSlots = true;
        this.baseTile = null;
    }
    
    public ContainerTileAugmentable(final TileEntity tile) {
        this.augmentSlots = new Slot[0];
        this.augmentLock = true;
        this.hasAugSlots = true;
        this.hasPlayerInvSlots = true;
        this.baseTile = (TileCore)tile;
    }
    
    public ContainerTileAugmentable(final InventoryPlayer inventory, final TileEntity tile) {
        this(inventory, tile, true, true);
    }
    
    public ContainerTileAugmentable(final InventoryPlayer inventory, final TileEntity tile, final boolean augSlots, final boolean playerInvSlots) {
        this.augmentSlots = new Slot[0];
        this.augmentLock = true;
        this.hasAugSlots = true;
        this.hasPlayerInvSlots = true;
        if (tile instanceof TileCore) {
            this.baseTile = (TileCore)tile;
        }
        else {
            this.baseTile = null;
        }
        this.hasAugSlots = augSlots;
        this.hasPlayerInvSlots = playerInvSlots;
        if (this.hasAugSlots) {
            this.addAugmentSlots();
        }
        if (this.hasPlayerInvSlots) {
            this.bindPlayerInventory(inventory);
        }
    }
    
    @Override
    protected int getPlayerInventoryVerticalOffset() {
        return 84;
    }
    
    @Override
    protected int getSizeInventory() {
        if (this.baseTile instanceof IInventory) {
            return ((IInventory)this.baseTile).func_70302_i_();
        }
        return 0;
    }
    
    protected void addAugmentSlots() {
        if (this.baseTile instanceof IAugmentable) {
            this.augmentSlots = new Slot[((IAugmentable)this.baseTile).getAugmentSlots().length];
            for (int i = 0; i < this.augmentSlots.length; ++i) {
                this.augmentSlots[i] = this.func_75146_a((Slot)new SlotAugment((IAugmentable)this.baseTile, null, i, 0, 0));
            }
        }
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.baseTile == null || this.baseTile.isUsable(player);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.baseTile == null) {
            return;
        }
        for (final IContainerListener listener : this.field_75149_d) {
            this.baseTile.sendGuiNetworkData(this, listener);
        }
    }
    
    public void func_75137_b(final int i, final int j) {
        if (this.baseTile == null) {
            return;
        }
        this.baseTile.receiveGuiNetworkData(i, j);
    }
    
    @Override
    protected boolean performMerge(final int slotIndex, final ItemStack stack) {
        final int invAugment = this.augmentSlots.length;
        final int invPlayer = invAugment + 27;
        final int invFull = invPlayer + 9;
        final int invTile = invFull + ((this.baseTile == null) ? 0 : this.baseTile.getInvSlotCount());
        if (slotIndex < invAugment) {
            return this.func_75135_a(stack, invAugment, invFull, true);
        }
        if (slotIndex >= invFull) {
            return this.func_75135_a(stack, invAugment, invFull, true);
        }
        if (!this.augmentLock && invAugment > 0 && AugmentHelper.isAugmentItem(stack)) {
            return this.func_75135_a(stack, 0, invAugment, false);
        }
        return this.func_75135_a(stack, invFull, invTile, false);
    }
    
    @Override
    public void setAugmentLock(final boolean lock) {
        this.augmentLock = lock;
        if (ServerHelper.isClientWorld(this.baseTile.func_145831_w())) {
            PacketCore.sendTabAugmentPacketToServer(lock);
        }
    }
    
    @Override
    public Slot[] getAugmentSlots() {
        return this.augmentSlots;
    }
}
