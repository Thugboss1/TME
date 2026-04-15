// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.gui;

import forestry.farming.multiblock.MultiblockLogicFarm;
import net.minecraftforge.fluids.IFluidTank;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.packets.PacketGuiUpdate;
import forestry.core.network.IStreamableGui;
import forestry.core.gui.slots.SlotLiquidIn;
import net.minecraft.inventory.IInventory;
import forestry.core.gui.slots.SlotOutput;
import net.minecraft.inventory.Slot;
import forestry.core.gui.slots.SlotFiltered;
import net.minecraft.entity.player.InventoryPlayer;
import forestry.farming.tiles.TileFarm;
import forestry.core.gui.ContainerSocketed;

public class ContainerFarm extends ContainerSocketed<TileFarm>
{
    public ContainerFarm(final InventoryPlayer playerInventory, final TileFarm tile) {
        super(tile, playerInventory, 28, 138);
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotFiltered((T)tile, 0 + j + i * 2, 123 + j * 18, 22 + i * 18));
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotFiltered((T)tile, 6 + j + i * 2, 164 + j * 18, 22 + i * 18));
            }
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotOutput((IInventory)tile, 12 + j + i * 2, 123 + j * 18, 86 + i * 18));
            }
        }
        for (int i = 0; i < 2; ++i) {
            for (int j = 0; j < 2; ++j) {
                this.func_75146_a(new SlotOutput((IInventory)tile, 16 + j + i * 2, 164 + j * 18, 86 + i * 18));
            }
        }
        this.func_75146_a(new SlotFiltered((T)tile, 20, 63, 95));
        this.func_75146_a(new SlotLiquidIn((T)tile, 21, 15, 95));
    }
    
    @Override
    public void func_75142_b() {
        super.func_75142_b();
        final PacketGuiUpdate packet = new PacketGuiUpdate((T)this.tile);
        this.sendPacketToListeners(packet);
    }
    
    public IFluidTank getTank(final int slot) {
        return ((TileFarm)this.tile).getMultiblockLogic().getController().getTankManager().getTank(slot);
    }
}
