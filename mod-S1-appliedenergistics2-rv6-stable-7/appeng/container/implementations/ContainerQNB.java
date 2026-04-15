// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.implementations;

import appeng.container.slot.SlotRestrictedInput;
import appeng.api.parts.IPart;
import net.minecraft.tileentity.TileEntity;
import appeng.tile.qnb.TileQuantumBridge;
import net.minecraft.entity.player.InventoryPlayer;
import appeng.container.AEBaseContainer;

public class ContainerQNB extends AEBaseContainer
{
    public ContainerQNB(final InventoryPlayer ip, final TileQuantumBridge quantumBridge) {
        super(ip, quantumBridge, null);
        this.func_75146_a(new SlotRestrictedInput(SlotRestrictedInput.PlacableItemType.QE_SINGULARITY, quantumBridge.getInternalInventory(), 0, 80, 37, this.getInventoryPlayer()).setStackLimit(1));
        this.bindPlayerInventory(ip, 0, 84);
    }
}
