// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile.container;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Container;

public class ContainerMasterRoutingNode extends Container
{
    private final IInventory tileMasterRoutingNode;
    
    public ContainerMasterRoutingNode(final InventoryPlayer inventoryPlayer, final IInventory tileMasterRoutingNode) {
        this.tileMasterRoutingNode = tileMasterRoutingNode;
    }
    
    public boolean func_75145_c(final EntityPlayer playerIn) {
        return this.tileMasterRoutingNode.func_70300_a(playerIn);
    }
}
