// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.gui.container;

import net.minecraft.inventory.IContainerListener;
import java.util.List;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import cofh.thermaldynamics.duct.Attachment;

public class ContainerAttachmentBase extends ContainerTDBase
{
    Attachment baseTile;
    
    public ContainerAttachmentBase() {
    }
    
    public ContainerAttachmentBase(final Attachment tile) {
        this.baseTile = tile;
    }
    
    public ContainerAttachmentBase(final InventoryPlayer inventory, final Attachment tile) {
        this.baseTile = tile;
        this.addPlayerInventory(inventory);
    }
    
    public boolean func_75145_c(final EntityPlayer player) {
        return this.baseTile == null || this.baseTile.isUseable(player);
    }
    
    public void func_75142_b() {
        super.func_75142_b();
        if (this.baseTile == null) {
            return;
        }
        this.baseTile.sendGuiNetworkData(this, this.field_75149_d, false);
    }
    
    public void func_75132_a(final IContainerListener listener) {
        super.func_75132_a(listener);
        this.baseTile.sendGuiNetworkData(this, this.field_75149_d, true);
    }
    
    public void func_75137_b(final int i, final int j) {
        if (this.baseTile == null) {
            return;
        }
        this.baseTile.receiveGuiNetworkData(i, j);
    }
    
    public int numTileSlots() {
        return (this.baseTile == null) ? 0 : this.baseTile.getInvSlotCount();
    }
}
